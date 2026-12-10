package com.groups.chat.groups_chat.dto.auth;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.groups.chat.groups_chat.model.enums.UserRole;
import com.groups.chat.groups_chat.model.enums.UserStatus;
import java.time.LocalDateTime;
import java.util.UUID;

/**
 * Public account profile returned by authentication endpoints.
 *
 * <p>The response intentionally excludes private authentication data such as the password hash and
 * canonical lookup key. Its status allows clients to distinguish active, pending and disabled
 * accounts without exposing internal persistence details.
 *
 * @param id stable account identifier
 * @param username display form of the account name
 * @param role authorization role assigned to the account
 * @param status current account lifecycle state
 * @param createdAt account creation time serialized in UTC-compatible form
 */
public record UserResponse(
    UUID id,
    String username,
    UserRole role,
    UserStatus status,
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd'T'HH:mm:ss'Z'")
        LocalDateTime createdAt) {}
