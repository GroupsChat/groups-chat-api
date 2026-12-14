package com.groups.chat.groups_chat.dto.auth;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

/**
 * Request body for exchanging a refresh token for replacement session credentials.
 *
 * <p>Refresh tokens are single-use: after a successful exchange, the prior token is invalidated and
 * reuse is treated as a replay of a consumed credential.
 *
 * @param refreshToken opaque refresh credential issued by a previous login or rotation
 */
public record RefreshRequest(@NotBlank @Size(max = 256) String refreshToken) {}
