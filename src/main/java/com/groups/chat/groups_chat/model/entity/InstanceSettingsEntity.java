package com.groups.chat.groups_chat.model.entity;

import com.groups.chat.groups_chat.model.BaseEntity;
import com.groups.chat.groups_chat.model.enums.JoinPolicy;
import jakarta.persistence.AttributeOverride;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.MapsId;
import jakarta.persistence.OneToOne;
import jakarta.persistence.PrePersist;
import jakarta.persistence.PreUpdate;
import jakarta.persistence.Table;
import jakarta.persistence.Version;
import java.time.LocalDateTime;
import java.time.ZoneOffset;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/**
 * Persists public instance metadata and configuration used by registration and discovery.
 *
 * <p>The settings row shares its primary key with its owning instance. Its version is managed by
 * JPA optimistic locking so concurrent administrative updates cannot silently overwrite one
 * another; the modification timestamp is refreshed on each persistence lifecycle event.
 */
@Entity
@Table(name = "instance_settings")
@AttributeOverride(
    name = "id",
    column = @Column(name = "instance_id", nullable = false, updatable = false))
@Getter
@Setter
@NoArgsConstructor
public class InstanceSettingsEntity extends BaseEntity {

  @Column(name = "name", nullable = false, length = 100)
  private String name;

  @Column(name = "description", nullable = false, length = 500)
  private String description;

  @Column(name = "icon", length = 255)
  private String icon;

  @Enumerated(EnumType.STRING)
  @Column(name = "join_policy", nullable = false)
  private JoinPolicy joinPolicy;

  @Version
  @Column(name = "version", nullable = false)
  private Long version;

  @OneToOne(fetch = FetchType.LAZY)
  @MapsId
  @JoinColumn(name = "instance_id")
  private InstanceEntity instance;

  @Column(name = "updated_at", nullable = false)
  private LocalDateTime updatedAt;

  /**
   * Initializes the version on insert and refreshes the update timestamp.
   *
   * <p>The version starts at one when it has not already been initialized. The timestamp is always
   * set to the current UTC time before persistence.
   */
  @PrePersist
  @PreUpdate
  void beforeSave() {
    if (version == null) {
      version = 1L;
    }
    updatedAt = LocalDateTime.now(ZoneOffset.UTC);
  }
}
