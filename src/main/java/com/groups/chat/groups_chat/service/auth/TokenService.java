package com.groups.chat.groups_chat.service.auth;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.util.Base64;
import org.springframework.stereotype.Component;

/**
 * Generates opaque authentication tokens and hashes them before persistence.
 *
 * <p>Raw tokens are returned only to the caller; persist the result of {@link #hash(String)}
 * instead of storing a token in cleartext.
 */
@Component
public class TokenService {
  private static final int TOKEN_BYTES = 48;
  private final SecureRandom secureRandom = new SecureRandom();

  /**
   * Generates a URL-safe, cryptographically unpredictable token.
   *
   * @return a token encoded with Base64 URL-safe characters and no padding
   */
  public String generateToken() {
    byte[] bytes = new byte[TOKEN_BYTES];
    secureRandom.nextBytes(bytes);
    return Base64.getUrlEncoder().withoutPadding().encodeToString(bytes);
  }

  /**
   * Computes a SHA-256 digest suitable for looking up a previously generated token.
   *
   * @param token raw token to hash
   * @return the URL-safe Base64 representation of the token's SHA-256 digest
   * @throws IllegalStateException if the runtime does not provide SHA-256
   */
  public String hash(String token) {
    try {
      byte[] digest =
          MessageDigest.getInstance("SHA-256").digest(token.getBytes(StandardCharsets.UTF_8));
      return Base64.getUrlEncoder().withoutPadding().encodeToString(digest);
    } catch (NoSuchAlgorithmException exception) {
      throw new IllegalStateException("SHA-256 is not available", exception);
    }
  }
}
