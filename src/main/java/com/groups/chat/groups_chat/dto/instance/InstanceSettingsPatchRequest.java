package com.groups.chat.groups_chat.dto.instance;

import com.fasterxml.jackson.annotation.JsonAnySetter;
import com.fasterxml.jackson.annotation.JsonSetter;
import com.groups.chat.groups_chat.model.enums.JoinPolicy;
import lombok.Getter;

/**
 * Binds a partial instance-settings update while preserving which fields the client supplied.
 *
 * <p>Presence flags distinguish an omitted property from an explicit {@code null}, which is
 * necessary for PATCH semantics. The service validates allowed values and compares {@code version}
 * with persisted state before applying changes; unknown JSON properties are rejected.
 */
@Getter
public class InstanceSettingsPatchRequest {
  private Long version;
  private String name;
  private String description;
  private String icon;
  private JoinPolicy joinPolicy;
  private boolean nameProvided;
  private boolean descriptionProvided;
  private boolean iconProvided;
  private boolean joinPolicyProvided;

  /**
   * Sets the persisted version the client expects to modify.
   *
   * @param version expected optimistic-lock version, required by the service for updates
   */
  @JsonSetter("version")
  public void setVersion(Long version) {
    this.version = version;
  }

  /**
   * Records a name update, including explicit null so validation can reject it.
   *
   * @param name requested public instance name
   */
  @JsonSetter("name")
  public void setName(String name) {
    this.name = name;
    nameProvided = true;
  }

  /**
   * Records a description update, including explicit null so validation can reject it.
   *
   * @param description requested public description
   */
  @JsonSetter("description")
  public void setDescription(String description) {
    this.description = description;
    descriptionProvided = true;
  }

  /**
   * Records an icon update; explicit null is retained to represent clearing the icon.
   *
   * @param icon requested icon metadata, or {@code null} to clear the current icon
   */
  @JsonSetter("icon")
  public void setIcon(String icon) {
    this.icon = icon;
    iconProvided = true;
  }

  /**
   * Records a registration-policy update, including explicit null for validation.
   *
   * @param joinPolicy policy to apply to future registration requests
   */
  @JsonSetter("joinPolicy")
  public void setJoinPolicy(JoinPolicy joinPolicy) {
    this.joinPolicy = joinPolicy;
    joinPolicyProvided = true;
  }

  /**
   * Rejects unrecognized JSON fields instead of silently ignoring client input.
   *
   * @param field unrecognized property name
   * @param value value supplied for the property
   * @throws IllegalArgumentException because the request contains an unsupported field
   */
  @JsonAnySetter
  public void rejectUnknownField(String field, Object value) {
    throw new IllegalArgumentException("Unknown settings field: " + field);
  }
}
