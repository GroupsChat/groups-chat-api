package com.groups.chat.groups_chat.dto.auth;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

/**
 * Validated request body for creating a MEMBER account in the current instance.
 *
 * <p>Whether the resulting account is active or pending approval depends on the persisted instance
 * join policy. Registration never returns session credentials; the client must log in after the
 * account becomes eligible to authenticate. The password is sensitive and must not be logged or
 * included in diagnostic output.
 *
 * @param username requested account name, subject to canonical uniqueness within the instance
 * @param password plaintext credential accepted for initial password hashing
 */
public record RegisterRequest(
    @NotBlank @Size(min = 3, max = 32) String username,
    @NotBlank @Size(min = 15, max = 1024) String password) {

  /**
   * Returns a diagnostic representation that never reveals the registration password.
   *
   * @return username with the password replaced by a redaction marker
   */
  @Override
  public String toString() {
    return "RegisterRequest[username=%s, password=[REDACTED]]".formatted(username);
  }
}
