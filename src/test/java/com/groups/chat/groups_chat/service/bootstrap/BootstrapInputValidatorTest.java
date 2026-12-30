package com.groups.chat.groups_chat.service.bootstrap;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;

import com.groups.chat.groups_chat.config.bootstrap.BootstrapInput;
import org.junit.jupiter.api.Test;

/**
 * Unit tests for the bootstrap input boundary.
 *
 * <p>The cases cover username syntax and original spelling, password length and whitespace
 * preservation, instance-name constraints, and redaction of the configured password from
 * diagnostics. These tests exercise validation without starting Spring or accessing persistence.
 */
class BootstrapInputValidatorTest {
  private final BootstrapInputValidator validator = new BootstrapInputValidator();

  /**
   * Verifies valid input is preserved, including the original username spelling.
   *
   * <p>The test also confirms that the password is not trimmed and the instance name remains
   * unchanged.
   */
  @Test
  void validatesAndCanonicalizesInput() {
    String password = "p".repeat(64);
    BootstrapInput input = new BootstrapInput("Thiago", password, "Groups Chat");

    BootstrapInput validated = validator.validate(input);

    assertEquals("Thiago", validated.masterUsername());
    assertEquals(password, validated.masterPassword());
    assertEquals("Groups Chat", validated.instanceName());
  }

  /**
   * Verifies the shortest and longest supported usernames are accepted.
   *
   * <p>Both boundary values are supplied in uppercase to check that original spelling is preserved
   * at the limits.
   */
  @Test
  void acceptsUsernameBoundaryLengths() {
    assertEquals(
        "ABC",
        validator.validate(new BootstrapInput("ABC", "p".repeat(15), "Instance")).masterUsername());
    assertEquals(
        "A".repeat(32),
        validator
            .validate(new BootstrapInput("A".repeat(32), "p".repeat(15), "Instance"))
            .masterUsername());
  }

  /**
   * Verifies usernames outside the accepted alphabet or length range are rejected.
   *
   * <p>Cases include too few and too many characters, punctuation previously allowed, embedded
   * whitespace and non-ASCII text.
   */
  @Test
  void rejectsInvalidUsernames() {
    for (String username :
        new String[] {"ab", "a".repeat(33), "User.Name-1_", "user name", "éuser"}) {
      assertThrows(
          InvalidBootstrapInputException.class,
          () -> validator.validate(new BootstrapInput(username, "p".repeat(15), "Instance")));
    }
  }

  /**
   * Verifies the minimum password length and preservation of whitespace in secrets.
   *
   * <p>Null and undersized values fail validation, while a value meeting the minimum through
   * intentional spaces is accepted unchanged.
   */
  @Test
  void enforcesMinimumPasswordLengthWithoutTrimming() {
    assertThrows(
        InvalidBootstrapInputException.class,
        () -> validator.validate(new BootstrapInput("admin", "p".repeat(14), "Instance")));
    assertThrows(
        InvalidBootstrapInputException.class,
        () -> validator.validate(new BootstrapInput("admin", null, "Instance")));

    String passwordWithSpaces = " ".repeat(14) + "p";
    assertEquals(
        passwordWithSpaces,
        validator
            .validate(new BootstrapInput("admin", passwordWithSpaces, "Instance"))
            .masterPassword());
  }

  /**
   * Ensures a bootstrap input's diagnostic representation redacts its password.
   *
   * <p>This protects against accidental exposure if the input object is included in logs.
   */
  @Test
  void doesNotExposePasswordInInputString() {
    String password = "sensitive-password";

    assertFalse(new BootstrapInput("admin", password, "Instance").toString().contains(password));
  }

  /**
   * Verifies null, blank and over-limit instance names are rejected.
   *
   * <p>The validation boundary must not accept a missing display name or one exceeding the
   * documented 100-code-point limit.
   */
  @Test
  void rejectsMissingOrTooLongInstanceNames() {
    for (String instanceName : new String[] {null, "", "   ", "a".repeat(101)}) {
      assertThrows(
          InvalidBootstrapInputException.class,
          () -> validator.validate(new BootstrapInput("admin", "p".repeat(15), instanceName)));
    }
  }

  /**
   * Verifies an instance name at the maximum supported length remains valid.
   *
   * <p>This boundary case guards against accidentally treating the inclusive limit as exclusive.
   */
  @Test
  void acceptsInstanceNameAtMaximumLength() {
    String instanceName = "a".repeat(100);

    assertEquals(
        instanceName,
        validator
            .validate(new BootstrapInput("admin", "p".repeat(15), instanceName))
            .instanceName());
  }
}
