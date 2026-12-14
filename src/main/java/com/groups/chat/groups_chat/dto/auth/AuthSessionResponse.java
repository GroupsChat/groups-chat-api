package com.groups.chat.groups_chat.dto.auth;

import com.fasterxml.jackson.annotation.JsonFormat;
import java.time.LocalDateTime;
import java.util.UUID;

/**
 * Describes one authenticated user's session for the session-management API.
 *
 * <p>The response intentionally omits access and refresh credentials. Timestamps are serialized in
 * UTC-compatible ISO form, and {@code current} identifies the session associated with the request
 * so clients can present a safe session list.
 *
 * @param id persisted session identifier
 * @param deviceName optional client-provided device label
 * @param createdAt time the session was created
 * @param lastSeenAt most recent authenticated activity for the session
 * @param current whether this is the caller's current session
 */
public record AuthSessionResponse(
    UUID id,
    String deviceName,
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd'T'HH:mm:ss'Z'")
        LocalDateTime createdAt,
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd'T'HH:mm:ss'Z'")
        LocalDateTime lastSeenAt,
    boolean current) {}
