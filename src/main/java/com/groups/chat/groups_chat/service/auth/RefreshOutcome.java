package com.groups.chat.groups_chat.service.auth;

/**
 * Represents the result of a refresh-token rotation without coupling session logic to HTTP.
 *
 * <p>A successful result contains replacement credentials; a failure carries a stable code for the
 * controller to map to an API response. Exactly one of {@code tokens} and {@code failureCode} is
 * expected to be non-null.
 *
 * @param tokens replacement session credentials when rotation succeeds
 * @param failureCode stable failure code when rotation is rejected
 */
public record RefreshOutcome(SessionTokens tokens, String failureCode) {
  /**
   * Creates a successful refresh result containing replacement session tokens.
   *
   * @param tokens credentials produced by the successful token rotation
   * @return successful outcome with no failure code
   */
  public static RefreshOutcome success(SessionTokens tokens) {
    return new RefreshOutcome(tokens, null);
  }

  /**
   * Creates a failed refresh result with the API error code to report.
   *
   * @param code stable failure code describing why the token was rejected
   * @return failed outcome with no replacement credentials
   */
  public static RefreshOutcome failure(String code) {
    return new RefreshOutcome(null, code);
  }

  /**
   * Indicates whether replacement credentials were created successfully.
   *
   * @return {@code true} when this outcome contains session tokens
   */
  public boolean succeeded() {
    return tokens != null;
  }
}
