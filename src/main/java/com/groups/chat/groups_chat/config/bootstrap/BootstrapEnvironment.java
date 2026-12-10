package com.groups.chat.groups_chat.config.bootstrap;

/**
 * Abstraction for obtaining the values required during first-run server provisioning.
 *
 * <p>Implementations isolate configuration sources from bootstrap logic, allowing production to
 * read process environment variables and tests to provide controlled values without changing
 * provisioning behavior.
 */
public interface BootstrapEnvironment {
  /**
   * Reads the initial MASTER credentials and instance display name.
   *
   * @return the configured values; validation and password handling are performed downstream
   */
  BootstrapInput read();
}
