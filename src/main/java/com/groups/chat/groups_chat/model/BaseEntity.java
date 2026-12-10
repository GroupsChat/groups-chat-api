package com.groups.chat.groups_chat.model;

import com.github.f4b6a3.uuid.UuidCreator;
import jakarta.persistence.Column;
import jakarta.persistence.Id;
import jakarta.persistence.MappedSuperclass;
import jakarta.persistence.PrePersist;
import java.util.UUID;
import lombok.Getter;
import lombok.Setter;

/**
 * Shared mapped-superclass for entities that use an immutable UUID primary key.
 *
 * <p>IDs are assigned only when persistence begins and no identifier was supplied, using a
 * time-ordered UUID to retain UUID uniqueness while improving index locality. Subclasses inherit
 * the mapping and lifecycle callback rather than duplicating identity setup.
 */
@MappedSuperclass
@Getter
@Setter
public class BaseEntity {
  @Id
  @Column(name = "id", nullable = false, updatable = false)
  protected UUID id;

  /**
   * Assigns a time-ordered UUID when an entity is first persisted without an ID.
   *
   * <p>An explicitly assigned identifier is preserved.
   */
  @PrePersist
  void prePersist() {
    if (id == null) {
      id = UuidCreator.getTimeOrderedEpoch();
    }
  }
}
