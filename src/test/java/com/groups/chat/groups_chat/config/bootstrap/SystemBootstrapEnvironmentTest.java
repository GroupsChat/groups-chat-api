package com.groups.chat.groups_chat.config.bootstrap;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.ConfigDataApplicationContextInitializer;
import org.springframework.boot.test.context.runner.ApplicationContextRunner;

class SystemBootstrapEnvironmentTest {

  @Test
  void readsBootstrapPropertiesFromSpringEnvironment() {
    new ApplicationContextRunner()
        .withInitializer(new ConfigDataApplicationContextInitializer())
        .withUserConfiguration(SystemBootstrapEnvironment.class)
        .withPropertyValues(
            "BOOTSTRAP_MASTER_USERNAME=master",
            "BOOTSTRAP_MASTER_PASSWORD=test-password-with-at-least-15-characters",
            "BOOTSTRAP_INSTANCE_NAME=Test Instance")
        .run(context -> {
          assertThat(context).hasNotFailed();
          assertThat(context.getBean(SystemBootstrapEnvironment.class).read())
              .isEqualTo(
                  new BootstrapInput(
                      "master", "test-password-with-at-least-15-characters", "Test Instance"));
        });
  }
}
