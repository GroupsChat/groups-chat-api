package com.groups.chat.groups_chat.service.bootstrap;

import com.groups.chat.groups_chat.config.bootstrap.BootstrapEnvironment;
import com.groups.chat.groups_chat.config.bootstrap.BootstrapInput;
import com.groups.chat.groups_chat.model.entity.InstanceEntity;
import com.groups.chat.groups_chat.model.entity.InstanceSettingsEntity;
import com.groups.chat.groups_chat.model.entity.UserEntity;
import com.groups.chat.groups_chat.model.enums.InstanceStatus;
import com.groups.chat.groups_chat.model.enums.JoinPolicy;
import com.groups.chat.groups_chat.model.enums.UserRole;
import com.groups.chat.groups_chat.model.enums.UserStatus;
import com.groups.chat.groups_chat.repository.InstanceRepository;
import com.groups.chat.groups_chat.repository.InstanceSettingsRepository;
import com.groups.chat.groups_chat.repository.UserRepository;
import java.util.Optional;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Performs the one-time provisioning of a server instance and its initial owner.
 *
 * <p>Initialization is serialized with a database coordination row and committed as one
 * transaction. It creates the instance, its initial settings and an active MASTER whose password is
 * encoded before storage; later startup attempts verify completed state without rereading bootstrap
 * secrets.
 */
@Service
@RequiredArgsConstructor
public class BootstrapService {
  private final InstanceRepository instanceRepository;
  private final InstanceSettingsRepository settingsRepository;
  private final UserRepository userRepository;
  private final BootstrapEnvironment bootstrapEnvironment;
  private final BootstrapInputValidator inputValidator;
  private final PasswordEncoder passwordEncoder;

  /**
   * Initializes the instance once, or verifies a previously completed bootstrap.
   *
   * <p>The singleton coordination lock prevents competing application processes from creating
   * multiple instances. If persisted state exists but is incomplete or inconsistent, startup fails
   * instead of attempting an unsafe partial repair.
   *
   * @throws IllegalStateException when the coordination row is missing or persisted bootstrap state
   *     is incomplete
   * @throws InvalidBootstrapInputException when first-run configuration does not satisfy the
   *     bootstrap input rules
   */
  @Transactional
  public void initialize() {
    if (instanceRepository.lockBootstrapRow() == null) {
      throw new IllegalStateException("A linha de coordenação do bootstrap não existe");
    }
    Optional<InstanceEntity> existing = instanceRepository.findBootstrapInstance();

    if (existing.isPresent()) {
      InstanceEntity instance = existing.get();
      Optional<InstanceSettingsEntity> settings =
          settingsRepository.findByInstanceId(instance.getId());
      Optional<UserEntity> owner =
          Optional.ofNullable(instance.getOwnerUserId()).flatMap(userRepository::findById);

      if (instance.getStatus() == InstanceStatus.READY
          && settings.isPresent()
          && owner
              .filter(user ->
                  user.getRole() == UserRole.MASTER
                      && user.getStatus() == UserStatus.ACTIVE
                      && user.getInstanceId().equals(instance.getId()))
              .isPresent()) {
        return;
      }

      throw new IllegalStateException("O estado persistido do bootstrap está incompleto");
    }

    BootstrapInput input = inputValidator.validate(bootstrapEnvironment.read());
    InstanceEntity instance = new InstanceEntity();
    instance.setStatus(InstanceStatus.UNINITIALIZED);
    instance = instanceRepository.saveAndFlush(instance);

    UserEntity master = new UserEntity();
    master.setInstanceId(instance.getId());
    master.setUsername(input.masterUsername());
    master.setUsernameCanonical(input.masterUsername());
    master.setPasswordHash(passwordEncoder.encode(input.masterPassword()));
    master.setRole(UserRole.MASTER);
    master.setStatus(UserStatus.ACTIVE);
    master = userRepository.saveAndFlush(master);

    InstanceSettingsEntity settings = new InstanceSettingsEntity();
    settings.setInstance(instance);
    settings.setName(input.instanceName());
    settings.setDescription("");
    settings.setIcon(null);
    settings.setJoinPolicy(JoinPolicy.APPROVAL_REQUIRED);
    settingsRepository.save(settings);

    instance.setOwnerUserId(master.getId());
    instance.setStatus(InstanceStatus.READY);
    instanceRepository.save(instance);
  }
}
