package com.groups.chat.groups_chat.dto.auth;

/**
 * Response body returned after successful refresh-token rotation.
 *
 * <p>The nested session contains the replacement credentials; the presented refresh token must no
 * longer be used.
 *
 * @param session updated session identifier and replacement token pair
 */
public record RefreshResponse(SessionResponse session) {}
