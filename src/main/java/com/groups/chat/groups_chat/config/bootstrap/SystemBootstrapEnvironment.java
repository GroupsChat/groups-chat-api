package com.groups.chat.groups_chat.config.bootstrap;

import org.springframework.stereotype.Component;

/**
 * Reads first-run bootstrap values from the process environment.
 *
 * <p>The environment variable names are the deployment-facing configuration contract. This adapter
 * only retrieves their values; validation, canonicalization and password hashing are deliberately
 * delegated to the bootstrap service layer.
 */
@Component
public class SystemBootstrapEnvironment implements BootstrapEnvironment {
  private static final String MASTER_USERNAME = "BOOTSTRAP_MASTER_USERNAME";
  private static final String MASTER_PASSWORD = "BOOTSTRAP_MASTER_PASSWORD";
  private static final String INSTANCE_NAME = "BOOTSTRAP_INSTANCE_NAME";

  /**
   * Returns the configured MASTER username, password and instance name.
   *
   * @return an input value object containing the environment values, which may be absent and
   *     therefore must be validated before use
   */
  @Override
  public BootstrapInput read() {
    return new BootstrapInput(
        System.getenv(MASTER_USERNAME),
        System.getenv(MASTER_PASSWORD),
        System.getenv(INSTANCE_NAME));
  }
}
