package com.groups.chat.groups_chat.dto.instance;

import com.groups.chat.groups_chat.model.enums.InstanceStatus;
import com.groups.chat.groups_chat.model.enums.JoinPolicy;
import java.util.UUID;

/**
 * Public discovery document returned to clients before they authenticate to an instance.
 *
 * <p>The response groups server identity, protocol compatibility, reachable endpoints and feature
 * flags so clients can configure a connection without access to administrative settings.
 *
 * @param instance public identity, readiness and registration policy
 * @param protocol server protocol version and minimum supported client version
 * @param endpoints externally reachable API and realtime URLs
 * @param features feature capabilities advertised by this server build
 */
public record InstanceInfoResponse(
    InstanceInfo instance, ProtocolInfo protocol, EndpointInfo endpoints, FeatureInfo features) {
  /**
   * Describes the public identity, availability and registration policy of an instance.
   *
   * @param id stable instance identifier
   * @param name public display name
   * @param description public instance description
   * @param icon optional public icon metadata
   * @param status current lifecycle status
   * @param joinPolicy policy applied to new registration requests
   */
  public record InstanceInfo(
      UUID id,
      String name,
      String description,
      String icon,
      InstanceStatus status,
      JoinPolicy joinPolicy) {}

  /**
   * Defines protocol compatibility requirements for a connecting client.
   *
   * @param version protocol version implemented by the server
   * @param minClientVersion minimum compatible client version
   */
  public record ProtocolInfo(String version, String minClientVersion) {}

  /**
   * Lists network endpoints clients can use to communicate with the instance.
   *
   * @param api base HTTP API URL
   * @param realtime realtime transport URL
   */
  public record EndpointInfo(String api, String realtime) {}

  /**
   * Advertises feature capabilities supported by the running server.
   *
   * @param textChat whether text chat is available
   * @param voiceChat whether voice chat is available
   * @param screenShare whether screen sharing is available
   */
  public record FeatureInfo(boolean textChat, boolean voiceChat, boolean screenShare) {}
}
