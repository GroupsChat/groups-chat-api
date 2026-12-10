package com.groups.chat.groups_chat.repository;

import com.groups.chat.groups_chat.model.entity.AuthSessionEntity;
import jakarta.persistence.LockModeType;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Lock;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

/**
 * Provides persistence queries for user sessions and refresh-token lifecycle operations.
 *
 * <p>Locking queries serialize refresh attempts and replay handling for a session, preventing
 * concurrent requests from successfully consuming the same single-use refresh token. Methods that
 * scope by user support ownership checks before exposing or revoking session state.
 */
public interface AuthSessionRepository extends JpaRepository<AuthSessionEntity, UUID> {
  /**
   * Finds the session currently associated with an access-token hash.
   *
   * @param accessTokenHash SHA-256 fingerprint of the presented raw access token
   * @return matching session, or empty when the token is unknown
   */
  Optional<AuthSessionEntity> findByAccessTokenHash(String accessTokenHash);

  /**
   * Locks and finds the session currently owning the supplied refresh-token hash.
   *
   * @param hash fingerprint of the presented refresh token
   * @return locked current session, or empty when that token is no longer current
   */
  @Lock(LockModeType.PESSIMISTIC_WRITE)
  @Query("SELECT session FROM AuthSessionEntity session WHERE session.refreshTokenHash = :hash")
  Optional<AuthSessionEntity> findByRefreshTokenHashForUpdate(@Param("hash") String hash);

  /**
   * Locks a session row while processing a refresh-token replay.
   *
   * @param id session identifier stored with the consumed token history
   * @return locked session when it still exists
   */
  @Lock(LockModeType.PESSIMISTIC_WRITE)
  @Query("SELECT session FROM AuthSessionEntity session WHERE session.id = :id")
  Optional<AuthSessionEntity> findByIdForUpdate(@Param("id") UUID id);

  /**
   * Lists all sessions belonging to a user, newest first.
   *
   * @param userId account identifier that owns the sessions
   * @return matching sessions ordered by creation time descending
   */
  List<AuthSessionEntity> findByUserIdOrderByCreatedAtDesc(UUID userId);

  /**
   * Lists sessions for a user that have not yet been revoked.
   *
   * @param userId account identifier that owns the sessions
   * @return sessions whose revocation timestamp is unset
   */
  List<AuthSessionEntity> findByUserIdAndRevokedAtIsNull(UUID userId);

  /**
   * Finds a session only when it belongs to the specified user.
   *
   * @param id session identifier
   * @param userId expected owning account identifier
   * @return matching owned session, or empty for an absent or foreign session
   */
  Optional<AuthSessionEntity> findByIdAndUserId(UUID id, UUID userId);
}
