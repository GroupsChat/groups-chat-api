package com.groups.chat.groups_chat.model.entity;

import com.groups.chat.groups_chat.model.BaseEntity;
import com.groups.chat.groups_chat.model.enums.UserRole;
import com.groups.chat.groups_chat.model.enums.UserStatus;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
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
 * Persists an account scoped to an instance, including its authentication and authorization state.
 *
 * <p>The display username is retained separately from its canonical lowercase lookup value, which
 * is unique within the instance. Passwords are stored only as encoded hashes; role and status
 * determine permissions and whether login is permitted.
 */
@Entity
@Table(
    name = "users",
    uniqueConstraints =
        @UniqueConstraint(
            name = "users_instance_username_unique",
            columnNames = {"instance_id", "username_canonical"}))
@Getter
@Setter
@NoArgsConstructor
public class UserEntity extends BaseEntity {

  @Column(name = "instance_id", nullable = false, updatable = false)
  private UUID instanceId;

  @Column(name = "username", nullable = false, length = 32)
  private String username;

  @Column(name = "username_canonical", nullable = false, length = 32)
  private String usernameCanonical;

  @Column(name = "password_hash", nullable = false)
  private String passwordHash;

  @Enumerated(EnumType.STRING)
  @Column(name = "role", nullable = false)
  private UserRole role;

  @Enumerated(EnumType.STRING)
  @Column(name = "status", nullable = false)
  private UserStatus status;

  @Column(name = "created_at", nullable = false, updatable = false)
  private LocalDateTime createdAt;

  /**
   * Sets the account creation timestamp before the initial insert.
   *
   * <p>A caller-provided value is preserved; otherwise the current UTC time is recorded.
   */
  @PrePersist
  void setCreatedAt() {
    if (createdAt == null) {
      createdAt = LocalDateTime.now(ZoneOffset.UTC);
    }
  }
}
