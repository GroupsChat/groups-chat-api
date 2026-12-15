package com.groups.chat.groups_chat.service;

import com.groups.chat.groups_chat.exception.ApiException;
import java.util.Locale;
import java.util.regex.Pattern;
import org.springframework.stereotype.Component;

/**
 * Enforces the supported username syntax and produces its canonical lookup form.
 *
 * <p>Usernames are restricted to 3-32 ASCII letters, digits, underscores, hyphens or periods. Valid
 * values are lowercased with a locale-independent rule so account uniqueness and lookup remain
 * consistent regardless of the host's default locale.
 */
@Component
public class UsernameCanonicalizer {
  private static final Pattern USERNAME_PATTERN = Pattern.compile("[A-Za-z0-9_.-]{3,32}");

  /**
   * Validates the username format and converts it to its canonical lowercase form.
   *
   * @param username submitted username, which must not be {@code null}
   * @return the validated username normalized with {@link Locale#ROOT}
   * @throws ApiException with {@code 400 VALIDATION_ERROR} when the input is malformed
   */
  public String canonicalize(String username) {
    if (username == null || !USERNAME_PATTERN.matcher(username).matches()) {
      throw new ApiException(
          org.springframework.http.HttpStatus.BAD_REQUEST,
          "VALIDATION_ERROR",
          "Username must contain 3 to 32 ASCII letters, numbers, '_', '-' or '.'");
    }
    return username.toLowerCase(Locale.ROOT);
  }
}
