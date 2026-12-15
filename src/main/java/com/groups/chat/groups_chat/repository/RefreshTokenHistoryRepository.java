package com.groups.chat.groups_chat.repository;

import com.groups.chat.groups_chat.model.entity.RefreshTokenHistoryEntity;
import java.util.Optional;
import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 * Provides lookup of consumed refresh-token fingerprints.
 *
 * <p>The session service checks this history when a presented hash is no longer the current refresh
 * credential. A match distinguishes replay of a previously valid token from an unknown or expired
 * token and identifies the session that must be revoked.
 */
public interface RefreshTokenHistoryRepository
    extends JpaRepository<RefreshTokenHistoryEntity, UUID> {
  /**
   * Finds the consumed-token history entry matching a fingerprint.
   *
   * @param tokenHash hash of the presented raw refresh token
   * @return history entry including the affected session identifier, or empty when unknown
   */
  Optional<RefreshTokenHistoryEntity> findByTokenHash(String tokenHash);
}
