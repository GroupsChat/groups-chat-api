package com.groups.chat.groups_chat.dto.auth;

import java.util.UUID;

/**
 * Carries a session identifier and newly issued opaque credentials to the client.
 *
 * <p>The raw tokens are returned only on creation or successful rotation; persisted session records
 * retain their hashes instead. {@code accessExpiresIn} is expressed in seconds.
 *
 * @param id persisted session identifier
 * @param accessToken bearer credential for protected API requests
 * @param refreshToken single-use credential used to obtain replacement tokens
 * @param accessExpiresIn access-token lifetime in seconds
 */
public record SessionResponse(
    UUID id, String accessToken, String refreshToken, long accessExpiresIn) {}
