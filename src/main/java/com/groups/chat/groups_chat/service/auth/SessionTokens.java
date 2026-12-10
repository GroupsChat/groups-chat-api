package com.groups.chat.groups_chat.service.auth;

import java.util.UUID;

/**
 * Carries a newly issued session's raw credentials to the caller that must deliver them to a
 * client.
 *
 * <p>Raw values are transient response data; persistence stores only token hashes. Do not log or
 * retain these values beyond the response flow.
 *
 * @param sessionId persisted identifier of the newly created or rotated session
 * @param accessToken opaque bearer credential used for authenticated requests
 * @param refreshToken opaque single-use credential used to rotate the session
 * @param accessExpiresIn access-token lifetime in seconds
 */
public record SessionTokens(
    UUID sessionId, String accessToken, String refreshToken, long accessExpiresIn) {}
