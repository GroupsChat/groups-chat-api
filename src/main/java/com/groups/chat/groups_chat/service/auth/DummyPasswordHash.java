package com.groups.chat.groups_chat.service.auth;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

/**
 * Holds a precomputed password hash for login attempts against unknown usernames.
 *
 * <p>Authentication verifies the submitted password against this hash when account lookup fails,
 * performing a password-encoder operation similar to the known-user path and reducing timing
 * differences that could reveal whether a username exists.
 */
@Component
public class DummyPasswordHash {
  private final String hash;

  /**
   * Creates one dummy hash using the same encoder as real account passwords.
   *
   * @param passwordEncoder configured password encoder shared by account authentication
   */
  public DummyPasswordHash(PasswordEncoder passwordEncoder) {
    hash = passwordEncoder.encode("not-a-real-account-password");
  }

  /**
   * Returns the precomputed hash used for nonexistent accounts.
   *
   * @return encoded dummy credential; callers should use it only for verification
   */
  public String value() {
    return hash;
  }
}
