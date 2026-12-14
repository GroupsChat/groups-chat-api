package com.groups.chat.groups_chat.model.entity;

import com.groups.chat.groups_chat.model.BaseEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.PrePersist;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;
import java.time.LocalDateTime;
import java.time.ZoneOffset;
import java.util.UUID;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/**
 * Stores fingerprints of refresh tokens that have already been consumed.
 *
 * <p>Rotation inserts the old token hash before replacing the session's current refresh hash. A
 * later presentation of a history entry is treated as replay and can revoke the owning session; the
 * raw refresh token is never retained in this table.
 */
@Entity
@Table(
    name = "auth_refresh_history",
    uniqueConstraints =
        @UniqueConstraint(name = "auth_refresh_history_token_hash_key", columnNames = "token_hash"))
@Getter
@Setter
@NoArgsConstructor
public class RefreshTokenHistoryEntity extends BaseEntity {

  @Column(name = "session_id", nullable = false, updatable = false)
  private UUID sessionId;

  @Column(name = "token_hash", nullable = false, unique = true, length = 64)
  private String tokenHash;

  @Column(name = "used_at", nullable = false, updatable = false)
  private LocalDateTime usedAt;

  /**
   * Sets the consumption timestamp when a token fingerprint is first persisted.
   *
   * <p>A timestamp already supplied by the caller is preserved.
   */
  @PrePersist
  void setUsedAt() {
    if (usedAt == null) {
      usedAt = LocalDateTime.now(ZoneOffset.UTC);
    }
  }
}
