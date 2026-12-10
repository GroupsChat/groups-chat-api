package com.groups.chat.groups_chat.model.entity;

import com.groups.chat.groups_chat.model.BaseEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.PrePersist;
import jakarta.persistence.Table;
import java.time.LocalDateTime;
import java.util.UUID;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/**
 * Persists the lifecycle state and credential fingerprints for one user's device session.
 *
 * <p>Access and refresh token columns contain hashes, never raw credentials. The record tracks
 * independent access expiry, refresh expiry, absolute session expiry, last activity and optional
 * revocation time so authentication can invalidate a session without deleting its audit state.
 */
@Entity
@Table(name = "auth_sessions")
@Getter
@Setter
@NoArgsConstructor
public class AuthSessionEntity extends BaseEntity {

  @Column(name = "user_id", nullable = false, updatable = false)
  private UUID userId;

  @Column(name = "device_name", length = 100)
  private String deviceName;

  @Column(name = "created_at", nullable = false, updatable = false)
  private LocalDateTime createdAt;

  @Column(name = "last_seen_at", nullable = false)
  private LocalDateTime lastSeenAt;

  @Column(name = "expires_at", nullable = false)
  private LocalDateTime expiresAt;

  @Column(name = "revoked_at")
  private LocalDateTime revokedAt;

  @Column(name = "access_token_hash", nullable = false, unique = true, length = 64)
  private String accessTokenHash;

  @Column(name = "access_expires_at", nullable = false)
  private LocalDateTime accessExpiresAt;

  @Column(name = "refresh_token_hash", nullable = false, unique = true, length = 64)
  private String refreshTokenHash;

  @Column(name = "refresh_expires_at", nullable = false)
  private LocalDateTime refreshExpiresAt;

  /**
   * Initializes creation and last-seen timestamps before the first insert.
   *
   * <p>If callers provide neither timestamp, the session begins with both values set to the
   * creation time.
   */
  @PrePersist
  void setCreatedAt() {
    if (createdAt == null) {
      createdAt = LocalDateTime.now();
    }
    if (lastSeenAt == null) {
      lastSeenAt = createdAt;
    }
  }
}
