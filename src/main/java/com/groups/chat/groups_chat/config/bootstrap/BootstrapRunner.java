package com.groups.chat.groups_chat.config.bootstrap;

import com.groups.chat.groups_chat.service.bootstrap.BootstrapService;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.stereotype.Component;

/**
 * Connects application startup to the one-time instance provisioning workflow.
 *
 * <p>Spring invokes this runner after the application context is assembled. Initialization must
 * complete successfully before startup proceeds, preventing an unprovisioned or inconsistent
 * instance from silently serving requests.
 */
@Component
@RequiredArgsConstructor
public class BootstrapRunner implements ApplicationRunner {
  private final BootstrapService bootstrapService;

  /** Initializes the persisted instance before the application finishes startup. */
  @Override
  public void run(ApplicationArguments args) {
    bootstrapService.initialize();
  }
}
