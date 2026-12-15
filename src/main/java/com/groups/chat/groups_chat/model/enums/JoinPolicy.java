package com.groups.chat.groups_chat.model.enums;

/**
 * Controls how new account-registration requests are handled by an instance.
 *
 * <p>The selected policy is persisted with instance settings and evaluated by registration logic;
 * changing it affects future registrations and does not retroactively alter existing accounts.
 */
public enum JoinPolicy {
  /** New accounts become active immediately and can log in. */
  PUBLIC,
  /** New accounts are created pending approval and cannot log in until activated. */
  APPROVAL_REQUIRED,
  /** Public registration requests are rejected. */
  CLOSED
}
