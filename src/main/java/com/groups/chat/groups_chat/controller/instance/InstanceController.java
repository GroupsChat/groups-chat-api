package com.groups.chat.groups_chat.controller.instance;

import com.groups.chat.groups_chat.dto.instance.InstanceInfoResponse;
import com.groups.chat.groups_chat.dto.instance.InstanceSettingsPatchRequest;
import com.groups.chat.groups_chat.dto.instance.InstanceSettingsResponse;
import com.groups.chat.groups_chat.model.entity.InstanceEntity;
import com.groups.chat.groups_chat.model.entity.InstanceSettingsEntity;
import com.groups.chat.groups_chat.security.AuthenticatedUser;
import com.groups.chat.groups_chat.service.instance.InstanceSettingsService;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * Exposes public instance discovery and MASTER-only settings endpoints.
 *
 * <p>Discovery combines persisted instance metadata with protocol, feature and endpoint information
 * for clients. Administrative settings operations delegate authorization, validation and version
 * checks to {@link InstanceSettingsService}.
 */
@RestController
@RequestMapping("/instance")
public class InstanceController {
  private static final String PROTOCOL_VERSION = "1.0";
  private static final String MIN_CLIENT_VERSION = "1.0.0";

  private final InstanceSettingsService settingsService;
  private final String configuredPublicApiUrl;

  /**
   * Creates the controller using settings services and an optional public API base URL.
   *
   * @param settingsService reads instance metadata and applies authorized settings changes
   * @param configuredPublicApiUrl externally reachable API URL, or blank to derive it per request
   */
  public InstanceController(
      InstanceSettingsService settingsService,
      @Value("${groups-chat.public-api-url:}") String configuredPublicApiUrl) {
    this.settingsService = settingsService;
    this.configuredPublicApiUrl = configuredPublicApiUrl;
  }

  /**
   * Returns the discovery document used by clients to connect to this instance.
   *
   * <p>The document is built from the ready instance's persisted settings and advertises the
   * configured or request-derived API URL alongside the corresponding realtime URL.
   *
   * @param request current HTTP request used when no public API URL is configured
   * @return public instance identity, protocol requirements, endpoints and enabled features
   */
  @GetMapping("/info")
  public InstanceInfoResponse info(HttpServletRequest request) {
    InstanceEntity instance = settingsService.getReadyInstance();
    InstanceSettingsEntity settings =
        settingsService.getInstanceSettingsForDiscovery(instance.getId());
    String apiUrl = publicApiUrl(request);
    String realtimeUrl =
        (apiUrl.startsWith("https://") ? "wss://" : "ws://")
            + apiUrl.substring(apiUrl.indexOf("://") + 3)
            + "/realtime";

    return new InstanceInfoResponse(
        new InstanceInfoResponse.InstanceInfo(
            instance.getId(),
            settings.getName(),
            settings.getDescription(),
            settings.getIcon(),
            instance.getStatus(),
            settings.getJoinPolicy()),
        new InstanceInfoResponse.ProtocolInfo(PROTOCOL_VERSION, MIN_CLIENT_VERSION),
        new InstanceInfoResponse.EndpointInfo(apiUrl, realtimeUrl),
        new InstanceInfoResponse.FeatureInfo(false, false, false));
  }

  /**
   * Returns editable settings to the authenticated MASTER owner.
   *
   * @param currentUser authenticated principal supplied by Spring Security
   * @return settings and their optimistic-lock version
   */
  @GetMapping("/settings")
  public InstanceSettingsResponse settings(@AuthenticationPrincipal AuthenticatedUser currentUser) {
    return settingsService.getSettings(currentUser);
  }

  /**
   * Applies a partial update using the version supplied by the client.
   *
   * <p>A stale version is rejected rather than silently overwriting a concurrent change.
   *
   * @param currentUser authenticated principal supplied by Spring Security
   * @param patch fields explicitly included in the client's update request
   * @return the saved settings with the new version and modification timestamp
   */
  @PatchMapping("/settings")
  public InstanceSettingsResponse updateSettings(
      @AuthenticationPrincipal AuthenticatedUser currentUser,
      @RequestBody InstanceSettingsPatchRequest patch) {
    return settingsService.updateSettings(currentUser, patch);
  }

  /** Resolves the externally advertised API URL from configuration or the current request. */
  private String publicApiUrl(HttpServletRequest request) {
    String configured = configuredPublicApiUrl.strip();
    if (!configured.isEmpty()) {
      return removeTrailingSlash(configured);
    }

    String scheme = request.getScheme();
    String host = request.getServerName();
    int port = request.getServerPort();
    boolean defaultPort =
        (scheme.equals("https") && port == 443) || (scheme.equals("http") && port == 80);
    return scheme + "://" + host + (defaultPort ? "" : ":" + port);
  }

  /** Removes one terminal slash from a configured base URL. */
  private String removeTrailingSlash(String value) {
    if (value.endsWith("/")) {
      return value.substring(0, value.length() - 1);
    }
    return value;
  }
}
