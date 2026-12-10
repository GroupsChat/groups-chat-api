package com.groups.chat.groups_chat.dto.instance;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.groups.chat.groups_chat.model.enums.JoinPolicy;
import java.time.LocalDateTime;

/**
 * Returns the editable instance settings and the version needed for subsequent updates.
 *
 * <p>The same settings fields are used in discovery and administrative responses. Clients should
 * submit the returned version with a PATCH request to prevent overwriting a newer concurrent
 * change; {@code updatedAt} indicates when the stored values last changed.
 *
 * @param name public display name
 * @param description public instance description
 * @param icon optional icon metadata
 * @param joinPolicy policy controlling new account registration
 * @param version optimistic-lock version expected by the next update
 * @param updatedAt timestamp of the most recent settings update
 */
public record InstanceSettingsResponse(
    String name,
    String description,
    String icon,
    JoinPolicy joinPolicy,
    Long version,
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd'T'HH:mm:ss'Z'")
        LocalDateTime updatedAt) {}
