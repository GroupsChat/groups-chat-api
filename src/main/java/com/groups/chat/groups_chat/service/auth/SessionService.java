package com.groups.chat.groups_chat.service.auth;

import com.groups.chat.groups_chat.model.entity.AuthSessionEntity;
import com.groups.chat.groups_chat.model.entity.RefreshTokenHistoryEntity;
import com.groups.chat.groups_chat.model.entity.UserEntity;
import com.groups.chat.groups_chat.model.enums.UserStatus;
import com.groups.chat.groups_chat.repository.AuthSessionRepository;
import com.groups.chat.groups_chat.repository.RefreshTokenHistoryRepository;
import com.groups.chat.groups_chat.repository.UserRepository;
import com.groups.chat.groups_chat.security.AuthenticatedUser;
import java.time.LocalDateTime;
import java.time.ZoneOffset;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Owns the lifecycle and validation rules for persistent user sessions.
 *
 * <p>Only token hashes are persisted. Access credentials have a short lifetime, refresh credentials
 * are rotated atomically, reuse of a consumed refresh token revokes its session, and sessions
 * expire on revocation, inactivity or their absolute lifetime.
 */
@Service
@RequiredArgsConstructor
public class SessionService {
  private static final long ACCESS_TOKEN_SECONDS = 900;
  private static final int INACTIVITY_DAYS = 30;
  private static final int ABSOLUTE_SESSION_DAYS = 90;

  private final AuthSessionRepository sessionRepository;
  private final RefreshTokenHistoryRepository refreshHistoryRepository;
  private final UserRepository userRepository;
  private final TokenService tokenService;

  /**
   * Creates a session with fresh opaque credentials and persists only their hashes.
   *
   * @param user active account that owns the session
   * @param deviceName optional display label for the originating device
   * @return session identifier and raw credentials for delivery to the client
   */
  @Transactional
  public SessionTokens createSession(UserEntity user, String deviceName) {
    LocalDateTime now = nowUtc();
    SessionTokenValues values = newTokenValues();
    AuthSessionEntity session = new AuthSessionEntity();
    session.setUserId(user.getId());
    session.setDeviceName(deviceName);
    session.setCreatedAt(now);
    session.setLastSeenAt(now);
    session.setExpiresAt(now.plusDays(ABSOLUTE_SESSION_DAYS));
    session.setAccessTokenHash(tokenService.hash(values.accessToken()));
    session.setAccessExpiresAt(now.plusSeconds(ACCESS_TOKEN_SECONDS));
    session.setRefreshTokenHash(tokenService.hash(values.refreshToken()));
    session.setRefreshExpiresAt(now.plusDays(ABSOLUTE_SESSION_DAYS));
    session = sessionRepository.save(session);
    return toSessionTokens(session, values);
  }

  /**
   * Resolves an access token to a principal if its session and account are still active.
   *
   * <p>Successful authentication updates the session's last-seen timestamp, which is used by the
   * inactivity-expiration rule.
   *
   * @param rawToken bearer token presented by the request
   * @return authenticated user and session details, or empty when the token is invalid or expired
   */
  @Transactional
  public Optional<AuthenticatedUser> authenticateAccessToken(String rawToken) {
    String tokenHash = tokenService.hash(rawToken);
    Optional<AuthSessionEntity> found = sessionRepository.findByAccessTokenHash(tokenHash);
    if (found.isEmpty()) {
      return Optional.empty();
    }

    AuthSessionEntity session = found.get();
    LocalDateTime now = nowUtc();
    if (!isSessionActive(session, now) || !session.getAccessExpiresAt().isAfter(now)) {
      return Optional.empty();
    }
    Optional<UserEntity> user = userRepository.findById(session.getUserId());
    if (user.isEmpty() || user.get().getStatus() != UserStatus.ACTIVE) {
      return Optional.empty();
    }

    session.setLastSeenAt(now);
    sessionRepository.save(session);
    UserEntity authenticated = user.get();
    return Optional.of(
        new AuthenticatedUser(
            authenticated.getId(),
            authenticated.getUsername(),
            authenticated.getRole(),
            session.getId()));
  }

  /**
   * Consumes a refresh token and atomically replaces both session credentials.
   *
   * <p>A row lock serializes concurrent refresh attempts. A token found in consumed-token history
   * indicates replay and causes the associated session to be revoked.
   *
   * @param rawRefreshToken refresh credential presented by the client
   * @return replacement tokens on success, otherwise a stable failure code
   */
  @Transactional
  public RefreshOutcome refresh(String rawRefreshToken) {
    String presentedHash = tokenService.hash(rawRefreshToken);
    Optional<AuthSessionEntity> current =
        sessionRepository.findByRefreshTokenHashForUpdate(presentedHash);
    if (current.isEmpty()) {
      Optional<RefreshTokenHistoryEntity> used =
          refreshHistoryRepository.findByTokenHash(presentedHash);
      if (used.isEmpty()) {
        return RefreshOutcome.failure("SESSION_EXPIRED");
      }

      Optional<AuthSessionEntity> foundSession =
          sessionRepository.findByIdForUpdate(used.get().getSessionId());
      if (foundSession.isPresent()) {
        AuthSessionEntity session = foundSession.get();
        if (session.getRevokedAt() == null) {
          session.setRevokedAt(nowUtc());
          sessionRepository.save(session);
        }
      }
      return RefreshOutcome.failure("SESSION_REVOKED");
    }

    AuthSessionEntity session = current.get();
    LocalDateTime now = nowUtc();
    Optional<UserEntity> user = userRepository.findById(session.getUserId());
    if (!isSessionActive(session, now)
        || !session.getRefreshExpiresAt().isAfter(now)
        || user.isEmpty()
        || user.get().getStatus() != UserStatus.ACTIVE) {
      if (session.getRevokedAt() == null) {
        session.setRevokedAt(now);
        sessionRepository.save(session);
      }
      return RefreshOutcome.failure("SESSION_REVOKED");
    }

    RefreshTokenHistoryEntity history = new RefreshTokenHistoryEntity();
    history.setSessionId(session.getId());
    history.setTokenHash(presentedHash);
    history.setUsedAt(now);
    refreshHistoryRepository.save(history);

    SessionTokenValues values = newTokenValues();
    session.setAccessTokenHash(tokenService.hash(values.accessToken()));
    session.setAccessExpiresAt(now.plusSeconds(ACCESS_TOKEN_SECONDS));
    session.setRefreshTokenHash(tokenService.hash(values.refreshToken()));
    session.setRefreshExpiresAt(session.getExpiresAt());
    session.setLastSeenAt(now);
    sessionRepository.save(session);
    return RefreshOutcome.success(toSessionTokens(session, values));
  }

  /**
   * Marks an existing session as revoked.
   *
   * <p>Unknown session IDs and repeated revocations are harmless and do not create new state.
   *
   * @param sessionId identifier of the session to revoke
   */
  @Transactional
  public void revoke(UUID sessionId) {
    sessionRepository
        .findById(sessionId)
        .ifPresent(session -> {
          if (session.getRevokedAt() == null) {
            session.setRevokedAt(nowUtc());
            sessionRepository.save(session);
          }
        });
  }

  /**
   * Revokes every currently active session belonging to one user.
   *
   * @param userId persisted account identifier that owns the sessions
   */
  @Transactional
  public void revokeAll(UUID userId) {
    LocalDateTime now = nowUtc();
    List<AuthSessionEntity> sessions = sessionRepository.findByUserIdAndRevokedAtIsNull(userId);
    sessions.forEach(session -> session.setRevokedAt(now));
    sessionRepository.saveAll(sessions);
  }

  /**
   * Checks whether a session is neither revoked nor expired.
   *
   * <p>Activity requires the absolute expiration to be in the future and the last-seen timestamp to
   * fall within the inactivity window.
   *
   * @param session persisted session state to evaluate
   * @param now current UTC time used for all comparisons
   * @return {@code true} if the session is currently active
   */
  public boolean isSessionActive(AuthSessionEntity session, LocalDateTime now) {
    return session.getRevokedAt() == null
        && session.getExpiresAt().isAfter(now)
        && session.getLastSeenAt().isAfter(now.minusDays(INACTIVITY_DAYS));
  }

  /**
   * Returns the current time as a UTC local timestamp for database comparisons.
   *
   * @return current UTC time represented as {@link LocalDateTime}
   */
  public static LocalDateTime nowUtc() {
    return LocalDateTime.now(ZoneOffset.UTC);
  }

  /**
   * Generates independent access and refresh credentials for a new session state.
   *
   * @return raw token values held only for the current service operation
   */
  private SessionTokenValues newTokenValues() {
    return new SessionTokenValues(tokenService.generateToken(), tokenService.generateToken());
  }

  /**
   * Combines the persisted session identifier and raw credentials for the response path.
   *
   * @param session saved session containing the generated identifier
   * @param values raw credentials corresponding to the stored token hashes
   * @return response values including the configured access-token lifetime
   */
  private SessionTokens toSessionTokens(AuthSessionEntity session, SessionTokenValues values) {
    return new SessionTokens(
        session.getId(), values.accessToken(), values.refreshToken(), ACCESS_TOKEN_SECONDS);
  }

  /**
   * Holds generated raw credentials only while a session operation is in progress.
   *
   * @param accessToken opaque access credential
   * @param refreshToken opaque refresh credential
   */
  private record SessionTokenValues(String accessToken, String refreshToken) {}
}
