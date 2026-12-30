package com.groups.chat.groups_chat.config;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;
import org.springframework.security.crypto.password.PasswordEncoder;

class PasswordEncodingConfigurationTest {
  private final PasswordEncoder passwordEncoder =
      new PasswordEncodingConfiguration().passwordEncoder();

  @Test
  void encodesWithArgon2idPrefix() {
    assertThat(passwordEncoder.encode("correct-horse-battery-staple"))
        .startsWith("{argon2}$argon2id$");
  }

  @Test
  void matchesCorrectPasswordAndRejectsWrongPassword() {
    String hash = passwordEncoder.encode("correct-horse-battery-staple");

    assertThat(passwordEncoder.matches("correct-horse-battery-staple", hash)).isTrue();
    assertThat(passwordEncoder.matches("wrong-password-value", hash)).isFalse();
  }

  @Test
  void hashesOfTheSamePasswordDiffer() {
    String password = "correct-horse-battery-staple";

    assertThat(passwordEncoder.encode(password)).isNotEqualTo(passwordEncoder.encode(password));
  }

  @Test
  void encodedHashFitsPasswordHashColumn() {
    assertThat(passwordEncoder.encode("correct-horse-battery-staple"))
        .hasSizeLessThanOrEqualTo(255);
  }
}
