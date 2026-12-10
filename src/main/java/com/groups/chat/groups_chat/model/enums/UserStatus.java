package com.groups.chat.groups_chat.model.enums;

/**
 * Lifecycle states that determine whether an account may authenticate.
 *
 * <p>Registration policy can create pending accounts, while administrative actions may disable
 * existing ones. Only {@link #ACTIVE} accounts are accepted during session creation and token
 * authentication.
 */
public enum UserStatus {
  /** Account is enabled and may authenticate. */
  ACTIVE,
  /** Account awaits approval and is not allowed to authenticate. */
  PENDING,
  /** Account has been disabled and is not allowed to authenticate. */
  DISABLED
}
