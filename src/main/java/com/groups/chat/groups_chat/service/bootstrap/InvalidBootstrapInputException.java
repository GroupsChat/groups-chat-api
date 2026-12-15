package com.groups.chat.groups_chat.service.bootstrap;

/**
 * Signals that operator-provided first-run values failed bootstrap validation.
 *
 * <p>This exception distinguishes configuration errors from persistence or startup failures so
 * invalid values cannot be mistaken for a successfully initialized instance.
 */
public class InvalidBootstrapInputException extends IllegalArgumentException {
  /**
   * Creates a bootstrap validation failure with a diagnostic message.
   *
   * @param message validation detail that identifies the invalid input rule without exposing secret
   *     values
   */
  public InvalidBootstrapInputException(String message) {
    super(message);
  }
}
