package com.groups.chat.groups_chat.config.bootstrap;

/**
 * Carries the operator-supplied values used to provision a new server instance.
 *
 * <p>The password is sensitive and must not be logged or included in diagnostic output. Its
 * validation and hashing are handled by the bootstrap service before it is persisted.
 *
 * @param masterUsername initial MASTER account username
 * @param masterPassword plaintext password supplied only for initial hashing
 * @param instanceName public name assigned to the new instance
 */
public record BootstrapInput(String masterUsername, String masterPassword, String instanceName) {

  /**
   * Returns a diagnostic representation that never reveals the bootstrap password.
   *
   * @return username and instance name with the password replaced by a redaction marker
   */
  @Override
  public String toString() {
    return "BootstrapInput[masterUsername=%s, masterPassword=[REDACTED], ".formatted(masterUsername)
        + "instanceName=%s]".formatted(instanceName);
  }
}
