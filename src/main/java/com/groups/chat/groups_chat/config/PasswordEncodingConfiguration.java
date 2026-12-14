package com.groups.chat.groups_chat.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.crypto.password.Pbkdf2PasswordEncoder;

/**
 * Provides the password hashing strategy used by account authentication.
 *
 * <p>The configured encoder is shared by bootstrap, registration and login so stored passwords use
 * one compatible, salted format. Passwords must be encoded before persistence and verified with the
 * same encoder rather than compared as plain text.
 */
@Configuration
public class PasswordEncodingConfiguration {

  /** Creates the password encoder used when storing and verifying passwords. */
  @Bean
  PasswordEncoder passwordEncoder() {
    return Pbkdf2PasswordEncoder.defaultsForSpringSecurity_v5_8();
  }
}
