package com.groups.chat.groups_chat.dto.auth;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

/**
 * Validated request body for starting an account session.
 *
 * <p>The username and password are required; device metadata is optional and is stored only as a
 * display label. Bean Validation constrains input size before the authentication service performs
 * canonicalization and credential verification.
 *
 * @param username account name submitted by the client
 * @param password plaintext credential used only for verification
 * @param deviceName optional descriptive label for the client device
 */
public record LoginRequest(
    @NotBlank @Size(min = 3, max = 32) String username,
    @NotBlank @Size(max = 1024) String password,
    @Size(max = 100) String deviceName) {}
