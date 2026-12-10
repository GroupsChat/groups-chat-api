package com.groups.chat.groups_chat.dto.auth;

import java.util.List;

/**
 * Wraps the authenticated user's session metadata in the API response shape.
 *
 * <p>Each item is safe to return to the client because it contains no reusable token material.
 *
 * @param sessions sessions owned by the current user, ordered newest first by the service
 */
public record AuthSessionsResponse(List<AuthSessionResponse> sessions) {}
