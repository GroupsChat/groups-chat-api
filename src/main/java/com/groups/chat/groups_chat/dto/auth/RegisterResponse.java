package com.groups.chat.groups_chat.dto.auth;

/**
 * Response body describing a newly registered account.
 *
 * <p>It contains only the public account profile and deliberately excludes the supplied password
 * and any session tokens.
 *
 * @param user public profile and initial status of the created account
 */
public record RegisterResponse(UserResponse user) {}
