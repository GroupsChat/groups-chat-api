package com.groups.chat.groups_chat.service.bootstrap;

import com.groups.chat.groups_chat.config.bootstrap.BootstrapInput;
import com.groups.chat.groups_chat.model.valueobject.Username;
import org.springframework.stereotype.Component;

/**
 * Validates the operator-supplied values required for first-run provisioning.
 *
 * <p>Validation enforces the supported MASTER username, password length limits and display-name
 * constraints. The returned input preserves the original username spelling, password and instance
 * name exactly as supplied.
 */
@Component
public class BootstrapInputValidator {
  private static final int MIN_MASTER_PASSWORD_LENGTH = 15;
  private static final int MAX_MASTER_PASSWORD_LENGTH = 1024;
  private static final int MAX_INSTANCE_NAME_LENGTH = 100;

  /**
   * Validates values before bootstrap performs persistence.
   *
   * <p>Password length is counted in Unicode code points, and the original secret is retained
   * unchanged for password encoding. The username is accepted only when it satisfies {@link
   * Username} and is returned with its original spelling.
   *
   * @param input operator-provided bootstrap values
   * @return validated values with the original MASTER username spelling
   * @throws InvalidBootstrapInputException when any required value violates its constraints
   */
  public BootstrapInput validate(BootstrapInput input) {
    if (input == null) {
      throw new InvalidBootstrapInputException("Bootstrap input cannot be null");
    }

    String masterUsername = requireValidMasterUsername(input.masterUsername());

    if (input.masterPassword() == null) {
      throw new InvalidBootstrapInputException("Master password cannot be null");
    }
    int passwordLength = input.masterPassword().codePointCount(0, input.masterPassword().length());
    if (passwordLength < MIN_MASTER_PASSWORD_LENGTH
        || passwordLength > MAX_MASTER_PASSWORD_LENGTH) {
      throw new InvalidBootstrapInputException(
          "Master password must contain 15 to 1024 characters");
    }

    if (input.instanceName() == null || input.instanceName().isBlank()) {
      throw new InvalidBootstrapInputException("Instance name cannot be null or blank");
    }

    if (input.instanceName().codePointCount(0, input.instanceName().length())
        > MAX_INSTANCE_NAME_LENGTH) {
      throw new InvalidBootstrapInputException("Instance name cannot exceed 100 characters");
    }
    if (input.instanceName().codePoints().anyMatch(Character::isISOControl)) {
      throw new InvalidBootstrapInputException("Instance name cannot contain control characters");
    }

    return new BootstrapInput(masterUsername, input.masterPassword(), input.instanceName());
  }

  /**
   * Validates the MASTER username through the shared {@link Username} value object.
   *
   * @param masterUsername operator-provided MASTER username
   * @return the original username spelling when it is valid
   * @throws InvalidBootstrapInputException when the username is missing or malformed
   */
  private String requireValidMasterUsername(String masterUsername) {
    if (masterUsername == null) {
      throw new InvalidBootstrapInputException(
          "Master username must contain 3 to 32 ASCII letters or numbers");
    }
    try {
      return new Username(masterUsername).value();
    } catch (IllegalArgumentException exception) {
      throw new InvalidBootstrapInputException(
          "Master username must contain 3 to 32 ASCII letters or numbers");
    }
  }
}
