package com.groups.chat.groups_chat;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Entry point for the Groups Chat Spring Boot application.
 *
 * <p>Bootstraps the Spring application context, component scanning and auto-configuration used by
 * the server. Startup runners execute as part of this lifecycle before the application begins
 * serving requests.
 */
@SpringBootApplication
public class GroupsChatApplication {

  /** Starts the application context and its configured services. */
  public static void main(String[] args) {
    SpringApplication.run(GroupsChatApplication.class, args);
  }
}
