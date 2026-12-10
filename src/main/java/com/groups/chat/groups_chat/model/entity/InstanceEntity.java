package com.groups.chat.groups_chat.model.entity;

import com.groups.chat.groups_chat.model.BaseEntity;
import com.groups.chat.groups_chat.model.enums.InstanceStatus;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.OneToOne;
import jakarta.persistence.PrePersist;
import jakarta.persistence.Table;
import java.time.LocalDateTime;
import java.time.ZoneOffset;
import java.util.UUID;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/**
 * Persists the identity, readiness state and bootstrap owner of one Groups Chat installation.
 *
 * <p>The installation is treated as a singleton by the bootstrap workflow. Its status controls
 * whether API operations may proceed, while the owner identifier records the account with
 * instance-level MASTER authority.
 */
@Entity
@Table(name = "instances")
@Getter
@Setter
@NoArgsConstructor
public class InstanceEntity extends BaseEntity {

  @Enumerated(EnumType.STRING)
  @Column(name = "status", nullable = false)
  private InstanceStatus status;

  @Column(name = "created_at", nullable = false, updatable = false)
  private LocalDateTime createdAt;

  @Column(name = "owner_user_id")
  private UUID ownerUserId;

  @OneToOne(mappedBy = "instance", fetch = FetchType.LAZY)
  private InstanceSettingsEntity settings;

  /**
   * Sets the creation timestamp before the initial insert.
   *
   * <p>A timestamp supplied by the caller is preserved; otherwise the current UTC time is used.
   */
  @PrePersist
  void setCreatedAt() {
    if (createdAt == null) {
      createdAt = LocalDateTime.now(ZoneOffset.UTC);
    }
  }
}
