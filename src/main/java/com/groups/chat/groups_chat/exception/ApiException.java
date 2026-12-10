package com.groups.chat.groups_chat.exception;

import org.springframework.http.HttpStatus;

/**
 * Represents an expected API failure with an explicit HTTP status and stable application code.
 *
 * <p>The global exception handler maps these values to Problem Details, separating the public error
 * contract from controller implementation details. The message should be safe to return to the
 * client and must not contain secrets or internal diagnostic data.
 */
public class ApiException extends RuntimeException {
  private final HttpStatus status;
  private final String code;

  /**
   * Creates a client-facing API failure.
   *
   * @param status HTTP status to return
   * @param code stable application error code exposed in the response
   * @param message safe, client-facing explanation of the failure
   */
  public ApiException(HttpStatus status, String code, String message) {
    super(message);
    this.status = status;
    this.code = code;
  }

  /**
   * Returns the HTTP status associated with this failure.
   *
   * @return status used by the exception handler to build the response
   */
  public HttpStatus getStatus() {
    return status;
  }

  /**
   * Returns the stable application-level error code.
   *
   * @return machine-readable code exposed to API clients
   */
  public String getCode() {
    return code;
  }
}
