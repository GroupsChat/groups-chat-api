package com.groups.chat.groups_chat.service.auth;

import com.groups.chat.groups_chat.dto.auth.AuthSessionResponse;
import com.groups.chat.groups_chat.dto.auth.AuthSessionsResponse;
import com.groups.chat.groups_chat.dto.auth.LoginResponse;
import com.groups.chat.groups_chat.dto.auth.SessionResponse;
import com.groups.chat.groups_chat.dto.auth.UserResponse;
import com.groups.chat.groups_chat.exception.ApiException;
import com.groups.chat.groups_chat.model.entity.AuthSessionEntity;
import com.groups.chat.groups_chat.model.entity.InstanceEntity;
import com.groups.chat.groups_chat.model.entity.InstanceSettingsEntity;
import com.groups.chat.groups_chat.model.entity.UserEntity;
import com.groups.chat.groups_chat.model.enums.InstanceStatus;
import com.groups.chat.groups_chat.model.enums.JoinPolicy;
import com.groups.chat.groups_chat.model.enums.UserRole;
import com.groups.chat.groups_chat.model.enums.UserStatus;
import com.groups.chat.groups_chat.model.valueobject.Username;
import com.groups.chat.groups_chat.repository.AuthSessionRepository;
import com.groups.chat.groups_chat.repository.InstanceRepository;
import com.groups.chat.groups_chat.repository.InstanceSettingsRepository;
import com.groups.chat.groups_chat.repository.UserRepository;
import com.groups.chat.groups_chat.security.AuthenticatedUser;
import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Coordinates registration, credential verification and account-scoped session operations.
 *
 * <p>All account lookups are scoped to the ready instance. Registration follows its persisted join
 * policy, login uses a dummy hash for unknown usernames and rejects non-active accounts, and
 * session-management operations restrict results and revocations to the authenticated user.
 */
@Service
@RequiredArgsConstructor
public class AuthenticationService {
  private final InstanceRepository instanceRepository;
  private final InstanceSettingsRepository settingsRepository;
  private final UserRepository userRepository;
  private final AuthSessionRepository sessionRepository;
  private final PasswordEncoder passwordEncoder;
  private final DummyPasswordHash dummyPasswordHash;
  private final SessionService sessionService;
  private final LoginAttemptLimiter loginAttemptLimiter;

  /**
   * Registers a MEMBER using the ready instance's current join policy.
   *
   * <p>The policy row is locked while the account is created, ensuring the status decision cannot
   * race with a settings change. Passwords are encoded before storage, and a pending account is
   * returned without creating a session.
   *
   * @param username display username supplied by the client
   * @param password plaintext credential to encode for persistence
   * @param remoteAddress source address used by the registration attempt limiter
   * @return public profile and whether approval is still required
   * @throws ApiException when throttled, invalid, closed to registration or conflicting with an
   *     existing username
   */
  @Transactional
  public RegisterResult register(String username, String password, String remoteAddress) {
    if (!loginAttemptLimiter.allowRegistration(remoteAddress)) {
      throw new ApiException(
          HttpStatus.TOO_MANY_REQUESTS, "RATE_LIMITED", "Too many registration attempts");
    }
    String validatedUsername = requireValidUsername(username);
    validatePassword(password);
    InstanceEntity instance = readyInstance();
    InstanceSettingsEntity settings =
        settingsRepository.findByInstanceIdForUpdate(instance.getId()).orElseThrow();

    if (settings.getJoinPolicy() == JoinPolicy.CLOSED) {
      throw new ApiException(HttpStatus.FORBIDDEN, "REGISTRATION_CLOSED", "Registration is closed");
    }
    if (userRepository.existsByInstanceIdAndUsername(instance.getId(), validatedUsername)) {
      throw new ApiException(HttpStatus.CONFLICT, "USERNAME_TAKEN", "Username is already taken");
    }

    UserEntity user = new UserEntity();
    user.setInstanceId(instance.getId());
    user.setUsername(validatedUsername);
    user.setPasswordHash(passwordEncoder.encode(password));
    user.setRole(UserRole.MEMBER);
    user.setStatus(
        settings.getJoinPolicy() == JoinPolicy.PUBLIC ? UserStatus.ACTIVE : UserStatus.PENDING);
    user = userRepository.saveAndFlush(user);
    return new RegisterResult(userResponse(user), user.getStatus() == UserStatus.PENDING);
  }

  /**
   * Verifies credentials and creates a persistent device session for an active account.
   *
   * <p>Unknown usernames still incur a password-encoder verification against a dummy hash to reduce
   * account-enumeration timing differences. Pending and disabled accounts are rejected explicitly,
   * and successful login clears that address's failed-login counter.
   *
   * @param username submitted account name
   * @param password submitted plaintext credential
   * @param deviceName optional device label to associate with the new session
   * @param remoteAddress source address used by the login attempt limiter
   * @return public profile and newly issued session credentials
   * @throws ApiException when throttled, credentials are invalid or the account cannot log in
   */
  @Transactional
  public LoginResponse login(
      String username, String password, String deviceName, String remoteAddress) {
    if (!loginAttemptLimiter.allow(remoteAddress)) {
      throw new ApiException(
          HttpStatus.TOO_MANY_REQUESTS, "RATE_LIMITED", "Too many login attempts");
    }

    String validatedUsername = requireValidUsername(username);
    UUID instanceId = readyInstance().getId();
    UserEntity user =
        userRepository.findByInstanceIdAndUsername(instanceId, validatedUsername).orElse(null);
    if (user == null) {
      passwordEncoder.matches(password, dummyPasswordHash.value());
      throw invalidCredentials();
    }
    if (!passwordEncoder.matches(password, user.getPasswordHash())) {
      throw invalidCredentials();
    }
    if (user.getStatus() == UserStatus.PENDING) {
      throw new ApiException(
          HttpStatus.FORBIDDEN, "ACCOUNT_PENDING_APPROVAL", "The account is waiting for approval");
    }
    if (user.getStatus() == UserStatus.DISABLED) {
      throw new ApiException(HttpStatus.FORBIDDEN, "ACCOUNT_DISABLED", "The account is disabled");
    }

    loginAttemptLimiter.clear(remoteAddress);
    SessionTokens tokens = sessionService.createSession(user, normalizeDeviceName(deviceName));
    return new LoginResponse(userResponse(user), sessionResponse(tokens));
  }

  /**
   * Lists active sessions owned by the authenticated user, newest first.
   *
   * <p>Expired and revoked rows are excluded, and the session represented by the principal is
   * marked as current. Token values are never included in the listing.
   *
   * @param currentUser authenticated principal whose sessions are queried
   * @return safe session metadata for the current user
   */
  @Transactional
  public AuthSessionsResponse listSessions(AuthenticatedUser currentUser) {
    LocalDateTime now = SessionService.nowUtc();
    List<AuthSessionResponse> sessions =
        sessionRepository.findByUserIdOrderByCreatedAtDesc(currentUser.id()).stream()
            .filter(session -> sessionService.isSessionActive(session, now))
            .map(session ->
                new AuthSessionResponse(
                    session.getId(),
                    session.getDeviceName(),
                    session.getCreatedAt(),
                    session.getLastSeenAt(),
                    session.getId().equals(currentUser.sessionId())))
            .toList();
    return new AuthSessionsResponse(sessions);
  }

  /**
   * Records and checks a refresh attempt for the supplied remote address.
   *
   * @param remoteAddress source address used to scope the refresh limit
   * @return whether the refresh request is within the configured attempt window
   */
  public boolean allowRefresh(String remoteAddress) {
    return loginAttemptLimiter.allowRefresh(remoteAddress);
  }

  /**
   * Loads the current user's public profile from persisted account state.
   *
   * <p>The stored status is checked again rather than relying solely on the principal snapshot, so
   * an account disabled after token authentication cannot continue using this endpoint.
   *
   * @param currentUser authenticated principal identifying the account
   * @return public fields for an active account
   * @throws ApiException with {@code 401 SESSION_REVOKED} when the account is absent or inactive
   */
  @Transactional(readOnly = true)
  public UserResponse currentUser(AuthenticatedUser currentUser) {
    UserEntity user =
        userRepository
            .findById(currentUser.id())
            .filter(entity -> entity.getStatus() == UserStatus.ACTIVE)
            .orElseThrow(() ->
                new ApiException(
                    HttpStatus.UNAUTHORIZED, "SESSION_REVOKED", "The session is no longer valid"));
    return userResponse(user);
  }

  /**
   * Revokes a session only after confirming it belongs to the authenticated user.
   *
   * @param currentUser principal whose account must own the target session
   * @param sessionId identifier of the requested session
   * @throws ApiException with {@code 404 NOT_FOUND} when the session is absent or belongs to
   *     another user
   */
  @Transactional
  public void revokeOwnedSession(AuthenticatedUser currentUser, UUID sessionId) {
    AuthSessionEntity session =
        sessionRepository
            .findByIdAndUserId(sessionId, currentUser.id())
            .orElseThrow(
                () -> new ApiException(HttpStatus.NOT_FOUND, "NOT_FOUND", "Session was not found"));
    sessionService.revoke(session.getId());
  }

  /**
   * Loads the singleton instance and verifies that it can serve application requests.
   *
   * @return persisted instance in the {@link InstanceStatus#READY} state
   * @throws ApiException with {@code 503 INSTANCE_UNAVAILABLE} when no ready instance exists
   */
  private InstanceEntity readyInstance() {
    InstanceEntity instance =
        instanceRepository
            .findBootstrapInstance()
            .orElseThrow(() ->
                new ApiException(
                    HttpStatus.SERVICE_UNAVAILABLE,
                    "INSTANCE_UNAVAILABLE",
                    "The instance is not ready"));
    if (instance.getStatus() != InstanceStatus.READY) {
      throw new ApiException(
          HttpStatus.SERVICE_UNAVAILABLE, "INSTANCE_UNAVAILABLE", "The instance is not ready");
    }
    return instance;
  }

  /**
   * Validates the submitted username through the shared {@link Username} value object.
   *
   * @param username submitted account name
   * @return the original username spelling when it is valid
   * @throws ApiException with {@code 400 VALIDATION_ERROR} when the input is malformed
   */
  private String requireValidUsername(String username) {
    if (username == null) {
      throw invalidUsername();
    }
    try {
      return new Username(username).value();
    } catch (IllegalArgumentException exception) {
      throw invalidUsername();
    }
  }

  /**
   * Creates the public validation error for a malformed username.
   *
   * @return bad-request API exception with the stable {@code VALIDATION_ERROR} code
   */
  private ApiException invalidUsername() {
    return new ApiException(
        HttpStatus.BAD_REQUEST,
        "VALIDATION_ERROR",
        "Username must contain 3 to 32 ASCII letters or numbers");
  }

  /**
   * Creates the same public error for unknown usernames and incorrect passwords.
   *
   * <p>Using one response avoids disclosing account existence through the authentication API.
   *
   * @return unauthorized API exception with the stable {@code INVALID_CREDENTIALS} code
   */
  private ApiException invalidCredentials() {
    return new ApiException(
        HttpStatus.UNAUTHORIZED, "INVALID_CREDENTIALS", "Invalid username or password");
  }

  /**
   * Enforces the supported password length without trimming or changing the secret.
   *
   * @param password submitted credential measured by Unicode code points
   * @throws ApiException with {@code 400 VALIDATION_ERROR} when its length is outside 15-1024
   */
  private void validatePassword(String password) {
    int length = password.codePointCount(0, password.length());
    if (length < 15 || length > 1024) {
      throw new ApiException(
          HttpStatus.BAD_REQUEST,
          "VALIDATION_ERROR",
          "Password must contain 15 to 1024 characters");
    }
  }

  /**
   * Normalizes optional device metadata before associating it with a session.
   *
   * <p>Blank values become absent, surrounding whitespace is removed and control characters are
   * rejected. Length constraints are enforced at the request boundary.
   *
   * @param deviceName optional label supplied by the client
   * @return stripped label, or {@code null} when no nonblank label was supplied
   * @throws ApiException when the label contains control characters
   */
  private String normalizeDeviceName(String deviceName) {
    if (deviceName == null || deviceName.isBlank()) {
      return null;
    }
    String normalized = deviceName.strip();
    if (normalized.codePoints().anyMatch(Character::isISOControl)) {
      throw new ApiException(
          HttpStatus.BAD_REQUEST, "VALIDATION_ERROR", "Device name contains invalid characters");
    }
    return normalized;
  }

  /**
   * Maps persisted account state to the public profile response.
   *
   * @param user account to expose
   * @return response containing public identity, role, status and creation time
   */
  private UserResponse userResponse(UserEntity user) {
    return new UserResponse(
        user.getId(), user.getUsername(), user.getRole(), user.getStatus(), user.getCreatedAt());
  }

  /**
   * Maps service-level session credentials to the API response DTO.
   *
   * @param tokens session identifier, raw credentials and access-token lifetime
   * @return response object used by login
   */
  private SessionResponse sessionResponse(SessionTokens tokens) {
    return new SessionResponse(
        tokens.sessionId(), tokens.accessToken(), tokens.refreshToken(), tokens.accessExpiresIn());
  }

  /**
   * Carries registration output and its policy-dependent approval state.
   *
   * @param user public profile of the newly created account
   * @param pendingApproval whether the account must be approved before login
   */
  public record RegisterResult(UserResponse user, boolean pendingApproval) {}
}
