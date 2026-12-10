package com.groups.chat.groups_chat.controller.auth;

import com.groups.chat.groups_chat.dto.auth.AuthSessionsResponse;
import com.groups.chat.groups_chat.dto.auth.LoginRequest;
import com.groups.chat.groups_chat.dto.auth.LoginResponse;
import com.groups.chat.groups_chat.dto.auth.RefreshRequest;
import com.groups.chat.groups_chat.dto.auth.RefreshResponse;
import com.groups.chat.groups_chat.dto.auth.RegisterRequest;
import com.groups.chat.groups_chat.dto.auth.RegisterResponse;
import com.groups.chat.groups_chat.dto.auth.SessionResponse;
import com.groups.chat.groups_chat.dto.auth.UserResponse;
import com.groups.chat.groups_chat.exception.ApiException;
import com.groups.chat.groups_chat.security.AuthenticatedUser;
import com.groups.chat.groups_chat.service.auth.AuthenticationService;
import com.groups.chat.groups_chat.service.auth.RefreshOutcome;
import com.groups.chat.groups_chat.service.auth.SessionService;
import com.groups.chat.groups_chat.service.auth.SessionTokens;
import jakarta.validation.Valid;
import java.util.UUID;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * Exposes the HTTP API for account registration, authentication and session management.
 *
 * <p>The controller translates validated request DTOs into service calls and shapes their results
 * as HTTP responses. Authentication rules and persistence remain in the service layer; raw
 * credentials are returned only where the client must retain newly issued tokens.
 */
@RestController
@RequestMapping("/auth")
public class AuthController {
  private final AuthenticationService authenticationService;
  private final SessionService sessionService;

  /**
   * Creates the authentication controller with its application and session services.
   *
   * @param authenticationService handles registration, login and account-facing session queries
   * @param sessionService handles token rotation and session revocation
   */
  public AuthController(
      AuthenticationService authenticationService, SessionService sessionService) {
    this.authenticationService = authenticationService;
    this.sessionService = sessionService;
  }

  /**
   * Registers a MEMBER under the current instance registration policy.
   *
   * <p>New accounts requiring approval receive {@code 202 Accepted}; immediately active accounts
   * receive {@code 201 Created}. Registration does not create an authenticated session.
   *
   * @param request validated username and password
   * @param httpRequest servlet request used to associate rate limits with the remote address
   * @return the created user's public profile and the policy-dependent HTTP status
   */
  @PostMapping("/register")
  public ResponseEntity<RegisterResponse> register(
      @Valid @RequestBody RegisterRequest request,
      jakarta.servlet.http.HttpServletRequest httpRequest) {
    AuthenticationService.RegisterResult result =
        authenticationService.register(
            request.username(), request.password(), httpRequest.getRemoteAddr());
    return ResponseEntity.status(
            result.pendingApproval() ? HttpStatus.ACCEPTED : HttpStatus.CREATED)
        .body(new RegisterResponse(result.user()));
  }

  /**
   * Verifies account credentials and creates a device session.
   *
   * @param request validated username, password and optional device label
   * @param httpRequest servlet request used for per-address login throttling
   * @return the public user profile and newly issued access and refresh tokens
   */
  @PostMapping("/login")
  public LoginResponse login(
      @Valid @RequestBody LoginRequest request,
      jakarta.servlet.http.HttpServletRequest httpRequest) {
    return authenticationService.login(
        request.username(), request.password(), request.deviceName(), httpRequest.getRemoteAddr());
  }

  /**
   * Rotates a single-use refresh token and returns its replacement credentials.
   *
   * <p>Invalid, expired or replayed tokens are rejected with an authentication error; reuse of a
   * previously consumed token also causes the associated session to be revoked.
   *
   * @param request refresh token to rotate
   * @param httpRequest servlet request used for per-address refresh throttling
   * @return the replacement session credentials
   */
  @PostMapping("/refresh")
  public RefreshResponse refresh(
      @Valid @RequestBody RefreshRequest request,
      jakarta.servlet.http.HttpServletRequest httpRequest) {
    if (!authenticationService.allowRefresh(httpRequest.getRemoteAddr())) {
      throw new ApiException(
          HttpStatus.TOO_MANY_REQUESTS, "RATE_LIMITED", "Too many refresh attempts");
    }
    RefreshOutcome outcome = sessionService.refresh(request.refreshToken());
    if (!outcome.succeeded()) {
      String code = outcome.failureCode();
      throw new ApiException(
          HttpStatus.UNAUTHORIZED,
          code,
          code.equals("SESSION_REVOKED")
              ? "The session has been revoked"
              : "The refresh token is invalid or expired");
    }
    return new RefreshResponse(sessionResponse(outcome.tokens()));
  }

  /**
   * Revokes the session represented by the caller's access token.
   *
   * @param currentUser authenticated principal containing the current session identifier
   * @return an empty {@code 204 No Content} response
   */
  @PostMapping("/logout")
  public ResponseEntity<Void> logout(@AuthenticationPrincipal AuthenticatedUser currentUser) {
    sessionService.revoke(currentUser.sessionId());
    return ResponseEntity.noContent().build();
  }

  /**
   * Returns the current authenticated user's public profile.
   *
   * @param currentUser authenticated principal resolved by the security filter
   * @return public account fields without password or token material
   */
  @GetMapping("/me")
  public UserResponse currentUser(@AuthenticationPrincipal AuthenticatedUser currentUser) {
    return authenticationService.currentUser(currentUser);
  }

  /**
   * Lists active sessions owned by the authenticated user.
   *
   * @param currentUser authenticated principal used to scope the query and mark the current session
   * @return session metadata without access or refresh tokens
   */
  @GetMapping("/sessions")
  public AuthSessionsResponse sessions(@AuthenticationPrincipal AuthenticatedUser currentUser) {
    return authenticationService.listSessions(currentUser);
  }

  /**
   * Revokes one session after verifying it belongs to the caller.
   *
   * @param currentUser authenticated principal that owns the requested session
   * @param id identifier of the session to revoke
   * @return an empty {@code 204 No Content} response
   */
  @DeleteMapping("/sessions/{id}")
  public ResponseEntity<Void> revokeSession(
      @AuthenticationPrincipal AuthenticatedUser currentUser, @PathVariable UUID id) {
    authenticationService.revokeOwnedSession(currentUser, id);
    return ResponseEntity.noContent().build();
  }

  /**
   * Revokes every active session belonging to the caller.
   *
   * @param currentUser authenticated principal whose sessions will be revoked
   * @return an empty {@code 204 No Content} response
   */
  @PostMapping("/logout-all")
  public ResponseEntity<Void> logoutAll(@AuthenticationPrincipal AuthenticatedUser currentUser) {
    sessionService.revokeAll(currentUser.id());
    return ResponseEntity.noContent().build();
  }

  /**
   * Converts internal session credentials into the public HTTP response shape.
   *
   * @param tokens session identifier, raw token pair and access-token lifetime
   * @return response DTO containing the credentials issued to the client
   */
  private SessionResponse sessionResponse(SessionTokens tokens) {
    return new SessionResponse(
        tokens.sessionId(), tokens.accessToken(), tokens.refreshToken(), tokens.accessExpiresIn());
  }
}
