package com.groups.chat.groups_chat.model.enums;

/**
 * Lifecycle states used to gate requests against an instance's provisioning status.
 *
 * <p>An instance is not considered available until it reaches {@link #READY}; incomplete
 * initialization remains represented explicitly rather than being treated as an operational server.
 */
public enum InstanceStatus {
  /** Initial state used while the instance and its owner are being provisioned. */
  UNINITIALIZED,
  /** Bootstrap completed and the instance may serve application requests. */
  READY
}
