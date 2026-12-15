package com.groups.chat.groups_chat.dto.auth;

/**
 * Successful login response containing the public user profile and new session credentials.
 *
 * <p>The access and refresh tokens are returned only when a session is created; clients should
 * store them securely and must not expose them in logs or analytics.
 *
 * @param user public profile of the authenticated account
 * @param session newly issued session identifier and token pair
 */
public record LoginResponse(UserResponse user, SessionResponse session) {}
