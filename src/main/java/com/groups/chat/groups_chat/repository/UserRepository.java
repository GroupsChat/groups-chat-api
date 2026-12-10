package com.groups.chat.groups_chat.repository;

import com.groups.chat.groups_chat.model.entity.UserEntity;
import com.groups.chat.groups_chat.model.enums.UserRole;
import java.util.Optional;
import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 * Provides persistence queries for instance-scoped user accounts.
 *
 * <p>Authentication uses the canonical username together with the instance identifier, while
 * role-existence checks support enforcing instance-level account constraints without exposing data
 * across instances.
 */
public interface UserRepository extends JpaRepository<UserEntity, UUID> {
  /**
   * Finds a user by canonical username within one instance.
   *
   * @param instanceId instance that scopes the account lookup
   * @param usernameCanonical lowercased canonical username
   * @return matching account, or empty when the name is not registered in that instance
   */
  Optional<UserEntity> findByInstanceIdAndUsernameCanonical(
      UUID instanceId, String usernameCanonical);

  /**
   * Checks whether an instance already contains an account with the specified role.
   *
   * @param instanceId instance to inspect
   * @param role role whose presence is checked
   * @return {@code true} when at least one matching account exists
   */
  boolean existsByInstanceIdAndRole(UUID instanceId, UserRole role);
}
