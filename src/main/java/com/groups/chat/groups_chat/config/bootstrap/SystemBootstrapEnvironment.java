package com.groups.chat.groups_chat.config.bootstrap;

import org.springframework.core.env.Environment;
import org.springframework.stereotype.Component;

/**
 * Reads first-run bootstrap values from Spring's configuration environment.
 *
 * <p>The bootstrap properties map deployment-facing environment variables to the application
 * configuration. This adapter only retrieves their values; validation, canonicalization and
 * password hashing are deliberately delegated to the bootstrap service layer.
 */
@Component
public class SystemBootstrapEnvironment implements BootstrapEnvironment {
  private static final String MASTER_USERNAME = "groups-chat.bootstrap.master-username";
  private static final String MASTER_PASSWORD = "groups-chat.bootstrap.master-password";
  private static final String INSTANCE_NAME = "groups-chat.bootstrap.instance-name";

  private final Environment environment;

  public SystemBootstrapEnvironment(Environment environment) {
    this.environment = environment;
  }

  /**
   * Returns the configured MASTER username, password and instance name.
   *
   * @return an input value object containing the environment values, which may be absent and
   *     therefore must be validated before use
   */
  @Override
  public BootstrapInput read() {
    return new BootstrapInput(
        environment.getProperty(MASTER_USERNAME),
        environment.getProperty(MASTER_PASSWORD),
        environment.getProperty(INSTANCE_NAME));
  }
}
