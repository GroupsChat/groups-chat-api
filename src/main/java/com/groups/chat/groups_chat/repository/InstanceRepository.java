package com.groups.chat.groups_chat.repository;

import com.groups.chat.groups_chat.model.entity.InstanceEntity;
import java.util.Optional;
import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

/**
 * Provides persistence and singleton-coordination queries for the server instance.
 *
 * <p>The bootstrap flow uses deterministic selection of the earliest persisted instance and a
 * dedicated database row lock to serialize concurrent startup attempts across application
 * processes.
 */
public interface InstanceRepository extends JpaRepository<InstanceEntity, UUID> {
  /**
   * Returns the earliest persisted instance used by the single-instance bootstrap flow.
   *
   * @return first instance by creation timestamp and identifier, or empty when none exists
   */
  @Query(
      value = "SELECT * FROM instances ORDER BY created_at ASC, id ASC LIMIT 1",
      nativeQuery = true)
  Optional<InstanceEntity> findBootstrapInstance();

  /**
   * Acquires the singleton database lock used to serialize instance initialization.
   *
   * <p>This query must run inside a transaction so the row lock remains held through bootstrap.
   *
   * @return lock key when the coordination row exists, or {@code null} if it is missing
   */
  @Query(
      value = "SELECT lock_key FROM bootstrap_lock WHERE lock_key = 1 FOR UPDATE",
      nativeQuery = true)
  Integer lockBootstrapRow();
}
