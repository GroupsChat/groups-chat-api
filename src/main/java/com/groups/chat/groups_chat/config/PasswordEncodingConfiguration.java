package com.groups.chat.groups_chat.config;

import java.util.Map;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.argon2.Argon2PasswordEncoder;
import org.springframework.security.crypto.password.DelegatingPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;

/**
 * Provides the Argon2id password hashing strategy used by account authentication.
 *
 * <p>The configured encoder is shared by bootstrap, registration and login so stored passwords use
 * one compatible, salted Argon2id format identified by the {@code {argon2}} prefix. Passwords must
 * be encoded before persistence and verified with the same encoder rather than compared as plain
 * text.
 */
@Configuration
public class PasswordEncodingConfiguration {

  /** Creates the Argon2id password encoder used when storing and verifying passwords. */
  @Bean
  PasswordEncoder passwordEncoder() {
    return new DelegatingPasswordEncoder(
        "argon2", Map.of("argon2", new Argon2PasswordEncoder(16, 32, 1, 19456, 2)));
  }
}
