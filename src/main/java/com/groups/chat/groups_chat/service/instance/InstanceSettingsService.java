package com.groups.chat.groups_chat.service.instance;

import com.groups.chat.groups_chat.dto.instance.InstanceSettingsPatchRequest;
import com.groups.chat.groups_chat.dto.instance.InstanceSettingsResponse;
import com.groups.chat.groups_chat.exception.ApiException;
import com.groups.chat.groups_chat.model.entity.InstanceEntity;
import com.groups.chat.groups_chat.model.entity.InstanceSettingsEntity;
import com.groups.chat.groups_chat.model.enums.InstanceStatus;
import com.groups.chat.groups_chat.model.enums.UserRole;
import com.groups.chat.groups_chat.repository.InstanceRepository;
import com.groups.chat.groups_chat.repository.InstanceSettingsRepository;
import com.groups.chat.groups_chat.security.AuthenticatedUser;
import java.util.UUID;
import lombok.RequiredArgsConstructor;
import org.springframework.dao.OptimisticLockingFailureException;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Provides ready-instance metadata and manages its administrative settings.
 *
 * <p>Settings changes require both the MASTER role and persisted ownership, validate fields before
 * mutation, and use optimistic versioning to reject stale or concurrent updates. Discovery reads
 * are separated from the MASTER-only management operations.
 */
@Service
@RequiredArgsConstructor
public class InstanceSettingsService {
  private static final int MAX_DESCRIPTION_LENGTH = 500;
  private static final int MAX_ICON_LENGTH = 255;

  private final InstanceRepository instanceRepository;
  private final InstanceSettingsRepository settingsRepository;

  /**
   * Returns settings only to the persisted MASTER owner of a ready instance.
   *
   * @param user authenticated principal requesting administrative settings
   * @return current values, optimistic version and update timestamp
   * @throws ApiException when the instance is unavailable or the caller is not its MASTER owner
   */
  @Transactional(readOnly = true)
  public InstanceSettingsResponse getSettings(AuthenticatedUser user) {
    InstanceEntity instance = readyInstance();
    requireMaster(user, instance);
    return response(loadSettings(instance.getId()));
  }

  /**
   * Validates and persists a partial settings update using optimistic concurrency.
   *
   * <p>Only fields explicitly provided by the request are changed. The submitted version must match
   * the current version, and a concurrent write is surfaced as a conflict rather than silently
   * overwriting another update.
   *
   * @param user authenticated principal requesting the change
   * @param patch expected version and explicitly supplied field values
   * @return saved settings with the incremented version
   * @throws ApiException when authorization, validation or version checks fail
   */
  @Transactional
  public InstanceSettingsResponse updateSettings(
      AuthenticatedUser user, InstanceSettingsPatchRequest patch) {
    InstanceEntity instance = readyInstance();
    requireMaster(user, instance);
    validatePatch(patch);
    InstanceSettingsEntity settings = loadSettings(instance.getId());

    if (!patch.getVersion().equals(settings.getVersion())) {
      throw new ApiException(HttpStatus.CONFLICT, "CONFLICT", "The instance settings have changed");
    }

    if (patch.isNameProvided()) {
      settings.setName(patch.getName());
    }
    if (patch.isDescriptionProvided()) {
      settings.setDescription(patch.getDescription());
    }
    if (patch.isIconProvided()) {
      settings.setIcon(patch.getIcon());
    }
    if (patch.isJoinPolicyProvided()) {
      settings.setJoinPolicy(patch.getJoinPolicy());
    }

    try {
      return response(settingsRepository.saveAndFlush(settings));
    } catch (OptimisticLockingFailureException exception) {
      throw new ApiException(HttpStatus.CONFLICT, "CONFLICT", "The instance settings have changed");
    }
  }

  /**
   * Returns the persisted instance after verifying it is ready to serve.
   *
   * @return the singleton instance in {@link InstanceStatus#READY} state
   * @throws ApiException with {@code 503 INSTANCE_UNAVAILABLE} when it is absent or not ready
   */
  @Transactional(readOnly = true)
  public InstanceEntity getReadyInstance() {
    return readyInstance();
  }

  /**
   * Loads settings used to build a public discovery response.
   *
   * @param instanceId identifier of the instance whose metadata is requested
   * @return persisted settings for discovery
   * @throws ApiException when the settings record is unavailable
   */
  @Transactional(readOnly = true)
  public InstanceSettingsEntity getInstanceSettingsForDiscovery(UUID instanceId) {
    return loadSettings(instanceId);
  }

  /**
   * Loads settings or fails explicitly when the persisted record is missing.
   *
   * @param instanceId owning instance identifier
   * @return matching persisted settings
   * @throws ApiException with {@code 503 INSTANCE_UNAVAILABLE} when no settings row exists
   */
  private InstanceSettingsEntity loadSettings(UUID instanceId) {
    return settingsRepository
        .findByInstanceId(instanceId)
        .orElseThrow(() ->
            new ApiException(
                HttpStatus.SERVICE_UNAVAILABLE,
                "INSTANCE_UNAVAILABLE",
                "Instance settings are not available"));
  }

  /**
   * Finds the singleton instance and rejects requests while it is not ready.
   *
   * @return ready instance required by discovery and settings operations
   * @throws ApiException with {@code 503 INSTANCE_UNAVAILABLE} when no ready instance exists
   */
  private InstanceEntity readyInstance() {
    InstanceEntity instance =
        instanceRepository
            .findBootstrapInstance()
            .orElseThrow(() ->
                new ApiException(
                    HttpStatus.SERVICE_UNAVAILABLE,
                    "INSTANCE_UNAVAILABLE",
                    "The instance is not ready"));
    if (instance.getStatus() != InstanceStatus.READY) {
      throw new ApiException(
          HttpStatus.SERVICE_UNAVAILABLE, "INSTANCE_UNAVAILABLE", "The instance is not ready");
    }
    return instance;
  }

  /**
   * Verifies both the principal's MASTER role and persisted ownership.
   *
   * @param user authenticated principal requesting the operation
   * @param instance ready instance whose owner is authorized
   * @throws ApiException with {@code 403 FORBIDDEN} unless this user is the actual owner
   */
  private void requireMaster(AuthenticatedUser user, InstanceEntity instance) {
    if (user.role() != UserRole.MASTER || !user.id().equals(instance.getOwnerUserId())) {
      throw new ApiException(
          HttpStatus.FORBIDDEN, "FORBIDDEN", "Only the instance MASTER can manage settings");
    }
  }

  /**
   * Validates the expected version and every explicitly supplied setting field.
   *
   * <p>At least one mutable field is required. Text values are bounded by code-point length and
   * reject control characters; nullable icon values may be used to clear the icon.
   *
   * @param patch partial update request to validate
   * @throws ApiException with {@code 400 VALIDATION_ERROR} for invalid or empty updates
   */
  private void validatePatch(InstanceSettingsPatchRequest patch) {
    if (patch.getVersion() == null || patch.getVersion() < 1) {
      throw validation("A positive version is required");
    }
    if (!patch.isNameProvided()
        && !patch.isDescriptionProvided()
        && !patch.isIconProvided()
        && !patch.isJoinPolicyProvided()) {
      throw validation("At least one settings field is required");
    }
    if (patch.isNameProvided()
        && (patch.getName() == null
            || patch.getName().isBlank()
            || patch.getName().codePointCount(0, patch.getName().length()) > 100
            || patch.getName().codePoints().anyMatch(Character::isISOControl))) {
      throw validation("Name must contain 1 to 100 characters");
    }
    if (patch.isDescriptionProvided()
        && (patch.getDescription() == null
            || patch.getDescription().codePointCount(0, patch.getDescription().length())
                > MAX_DESCRIPTION_LENGTH
            || patch.getDescription().codePoints().anyMatch(Character::isISOControl))) {
      throw validation("Description contains invalid characters or exceeds 500 characters");
    }
    if (patch.isIconProvided()
        && patch.getIcon() != null
        && (patch.getIcon().codePointCount(0, patch.getIcon().length()) > MAX_ICON_LENGTH
            || patch.getIcon().codePoints().anyMatch(Character::isISOControl))) {
      throw validation("Icon contains invalid characters or exceeds 255 characters");
    }
    if (patch.isJoinPolicyProvided() && patch.getJoinPolicy() == null) {
      throw validation("Join policy cannot be null");
    }
  }

  /**
   * Creates a standard client validation error for settings input.
   *
   * @param detail safe validation explanation
   * @return API exception mapped to HTTP 400 and {@code VALIDATION_ERROR}
   */
  private ApiException validation(String detail) {
    return new ApiException(HttpStatus.BAD_REQUEST, "VALIDATION_ERROR", detail);
  }

  /**
   * Maps persisted settings to their HTTP response representation.
   *
   * @param settings persisted values to expose
   * @return response containing public settings, current version and update timestamp
   */
  private InstanceSettingsResponse response(InstanceSettingsEntity settings) {
    return new InstanceSettingsResponse(
        settings.getName(),
        settings.getDescription(),
        settings.getIcon(),
        settings.getJoinPolicy(),
        settings.getVersion(),
        settings.getUpdatedAt());
  }
}
