package com.groups.chat.groups_chat.repository;

import com.groups.chat.groups_chat.model.entity.InstanceSettingsEntity;
import jakarta.persistence.LockModeType;
import java.util.Optional;
import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Lock;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

/**
 * Provides access to persisted settings for an instance.
 *
 * <p>Ordinary reads support discovery and management responses. Registration obtains a pessimistic
 * write lock before evaluating the join policy so it cannot race with a concurrent policy change;
 * settings updates rely on the entity's optimistic version.
 */
public interface InstanceSettingsRepository extends JpaRepository<InstanceSettingsEntity, UUID> {
  /**
   * Finds settings associated with an instance identifier.
   *
   * @param instanceId primary key of the owning instance
   * @return persisted settings, or empty if they are missing
   */
  Optional<InstanceSettingsEntity> findByInstanceId(UUID instanceId);

  /**
   * Locks settings for registration so policy changes serialize with new account creation.
   *
   * @param instanceId primary key of the instance whose join policy is being checked
   * @return locked settings row, or empty if the instance has no settings
   */
  @Lock(LockModeType.PESSIMISTIC_WRITE)
  @Query("SELECT settings FROM InstanceSettingsEntity settings WHERE settings.id = :instanceId")
  Optional<InstanceSettingsEntity> findByInstanceIdForUpdate(@Param("instanceId") UUID instanceId);
}
