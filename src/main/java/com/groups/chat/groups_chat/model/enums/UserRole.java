package com.groups.chat.groups_chat.model.enums;

/**
 * Authorization roles assigned to accounts within an instance.
 *
 * <p>Roles are persisted as names and mapped to Spring Security authorities. The MASTER role is
 * additionally checked against the instance's recorded owner when managing settings.
 */
public enum UserRole {
  /** Unique instance owner with authority over instance-level configuration. */
  MASTER,
  /** Administrative role reserved for elevated account-management capabilities. */
  ADMIN,
  /** Standard account role for ordinary instance members. */
  MEMBER
}
