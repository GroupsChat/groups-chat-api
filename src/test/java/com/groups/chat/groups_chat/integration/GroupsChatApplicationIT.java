package com.groups.chat.groups_chat.integration;

import static org.assertj.core.api.Assertions.assertThat;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.patch;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import com.groups.chat.groups_chat.config.bootstrap.BootstrapEnvironment;
import com.groups.chat.groups_chat.config.bootstrap.BootstrapInput;
import com.groups.chat.groups_chat.model.entity.InstanceEntity;
import com.groups.chat.groups_chat.model.entity.InstanceSettingsEntity;
import com.groups.chat.groups_chat.model.entity.UserEntity;
import com.groups.chat.groups_chat.model.enums.InstanceStatus;
import com.groups.chat.groups_chat.model.enums.JoinPolicy;
import com.groups.chat.groups_chat.model.enums.UserRole;
import com.groups.chat.groups_chat.repository.InstanceRepository;
import com.groups.chat.groups_chat.repository.InstanceSettingsRepository;
import com.groups.chat.groups_chat.repository.UserRepository;
import com.groups.chat.groups_chat.service.bootstrap.BootstrapService;
import com.jayway.jsonpath.JsonPath;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.context.TestConfiguration;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Import;
import org.springframework.context.annotation.Primary;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.test.context.DynamicPropertyRegistry;
import org.springframework.test.context.DynamicPropertySource;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;
import org.testcontainers.junit.jupiter.Container;
import org.testcontainers.junit.jupiter.Testcontainers;
import org.testcontainers.postgresql.PostgreSQLContainer;

/**
 * End-to-end API integration tests backed by PostgreSQL and a Spring application context.
 *
 * <p>The suite verifies first-run bootstrap, public discovery, registration policy, authentication
 * and rate limiting, token rotation and replay protection, session ownership, and optimistic
 * settings updates. Requests use MockMvc while Testcontainers supplies a real database for
 * transaction and locking behavior.
 */
@Testcontainers
@SpringBootTest
@AutoConfigureMockMvc
@Import(GroupsChatApplicationIT.BootstrapEnvironmentTestConfiguration.class)
class GroupsChatApplicationIT {
  private static final AtomicReference<BootstrapInput> BOOTSTRAP_INPUT =
      new AtomicReference<>(
          new BootstrapInput(
              "IntegrationMaster", "integration-test-password", "Integration Test Instance"));

  @Container
  static final PostgreSQLContainer POSTGRES = new PostgreSQLContainer("postgres:18-alpine");

  /**
   * Supplies connection details from the container to Spring's datasource configuration.
   *
   * @param registry dynamic property registry populated before the context starts
   */
  @DynamicPropertySource
  static void databaseProperties(DynamicPropertyRegistry registry) {
    registry.add("spring.datasource.url", POSTGRES::getJdbcUrl);
    registry.add("spring.datasource.username", POSTGRES::getUsername);
    registry.add("spring.datasource.password", POSTGRES::getPassword);
  }

  @Autowired private InstanceRepository instanceRepository;
  @Autowired private InstanceSettingsRepository settingsRepository;
  @Autowired private UserRepository userRepository;
  @Autowired private PasswordEncoder passwordEncoder;
  @Autowired private BootstrapService bootstrapService;
  @Autowired private JdbcTemplate jdbcTemplate;
  @Autowired private MockMvc mockMvc;

  /**
   * Restores the shared fixture to its initial state before each test.
   *
   * <p>The MASTER account and bootstrapped instance are retained, while sessions and other accounts
   * are removed to prevent state leaking between requests and assertions.
   */
  @BeforeEach
  void resetTestData() {
    BOOTSTRAP_INPUT.set(
        new BootstrapInput(
            "IntegrationMaster", "integration-test-password", "Integration Test Instance"));
    jdbcTemplate.update(
        "UPDATE instance_settings SET name = ?, description = '', icon = NULL, "
            + "join_policy = 'APPROVAL_REQUIRED', version = 1",
        "Integration Test Instance");
    jdbcTemplate.update("DELETE FROM auth_sessions");
    jdbcTemplate.update("DELETE FROM users WHERE username <> 'IntegrationMaster'");
  }

  /** Verifies Flyway creates the tables required by Spring Session JDBC. */
  @Test
  void flywayCreatesSpringSessionTables() {
    assertThat(
            jdbcTemplate.queryForObject(
                "SELECT to_regclass('spring_session') IS NOT NULL", Boolean.class))
        .isTrue();
    assertThat(
            jdbcTemplate.queryForObject(
                "SELECT to_regclass('spring_session_attributes') IS NOT NULL", Boolean.class))
        .isTrue();
  }

  /**
   * Verifies bootstrap persists a ready instance, active MASTER owner and initial settings.
   *
   * <p>It also checks that the configured password matches the stored encoded hash and that the
   * initial join policy requires approval.
   */
  @Test
  void bootstrapCreatesReadyInstanceSettingsAndMaster() {
    InstanceEntity instance = instanceRepository.findBootstrapInstance().orElseThrow();
    InstanceSettingsEntity settings =
        settingsRepository.findByInstanceId(instance.getId()).orElseThrow();
    UserEntity master = userRepository.findById(instance.getOwnerUserId()).orElseThrow();

    assertThat(instance.getStatus()).isEqualTo(InstanceStatus.READY);
    assertThat(master.getRole()).isEqualTo(UserRole.MASTER);
    assertThat(master.getUsername()).isEqualTo("IntegrationMaster");
    assertThat(master.getId()).isEqualTo(instance.getOwnerUserId());
    assertThat(passwordEncoder.matches("integration-test-password", master.getPasswordHash()))
        .isTrue();
    assertThat(settings.getName()).isEqualTo("Integration Test Instance");
    assertThat(settings.getJoinPolicy()).isEqualTo(JoinPolicy.APPROVAL_REQUIRED);
  }

  /**
   * Verifies bootstrap is idempotent after successful initialization.
   *
   * <p>Even when the environment values are replaced with invalid values, startup initialization
   * must leave the existing instance and owner intact without rereading those values.
   */
  @Test
  void bootstrapIsIdempotentWhenEnvironmentChanges() {
    BOOTSTRAP_INPUT.set(new BootstrapInput(null, null, null));
    bootstrapService.initialize();

    assertThat(instanceRepository.findAll()).hasSize(1);
    assertThat(userRepository.findAll()).hasSize(1);
  }

  /**
   * Verifies discovery is accessible without authentication.
   *
   * <p>The response is checked for persisted instance details, protocol compatibility and the
   * feature flags advertised by this server build.
   */
  @Test
  void discoveryIsPublicAndDoesNotRequireAuthentication() throws Exception {
    mockMvc
        .perform(get("/instance/info"))
        .andExpect(status().isOk())
        .andExpect(jsonPath("$.instance.name").value("Integration Test Instance"))
        .andExpect(jsonPath("$.instance.status").value("READY"))
        .andExpect(jsonPath("$.protocol.version").value("1.0"))
        .andExpect(jsonPath("$.features.voiceChat").value(false));
  }

  /**
   * Verifies approval-required registration creates a pending MEMBER without a session.
   *
   * <p>A subsequent login attempt must be rejected with the account-pending error code.
   */
  @Test
  void registrationFollowsApprovalPolicyAndDoesNotCreateSession() throws Exception {
    mockMvc
        .perform(
            post("/auth/register")
                .contentType("application/json")
                .content(
                    """
                    {"username":"PendingUser","password":"long-enough-password"}
                    """))
        .andExpect(status().isAccepted())
        .andExpect(jsonPath("$.user.role").value("MEMBER"))
        .andExpect(jsonPath("$.user.status").value("PENDING"))
        .andExpect(jsonPath("$.user.username").value("PendingUser"))
        .andExpect(jsonPath("$.session").doesNotExist());

    mockMvc
        .perform(
            post("/auth/login")
                .contentType("application/json")
                .content(
                    """
                    {"username":"PendingUser","password":"long-enough-password"}
                    """))
        .andExpect(status().isForbidden())
        .andExpect(jsonPath("$.code").value("ACCOUNT_PENDING_APPROVAL"));
  }

  /**
   * Verifies failed login requests are limited by remote address.
   *
   * <p>The allowed attempts return the ordinary invalid-credentials response; the next request from
   * the same address receives HTTP 429 and the stable rate-limit code.
   */
  @Test
  void loginAttemptsAreRateLimitedByRemoteAddress() throws Exception {
    for (int attempt = 0; attempt < 20; attempt++) {
      mockMvc
          .perform(
              post("/auth/login")
                  .with(request -> {
                    request.setRemoteAddr("192.0.2.77");
                    return request;
                  })
                  .contentType("application/json")
                  .content(
                      """
                      {"username":"missinguser","password":"long-enough-password"}
                      """))
          .andExpect(status().isUnauthorized());
    }

    mockMvc
        .perform(
            post("/auth/login")
                .with(request -> {
                  request.setRemoteAddr("192.0.2.77");
                  return request;
                })
                .contentType("application/json")
                .content(
                    """
                    {"username":"missinguser","password":"long-enough-password"}
                    """))
        .andExpect(status().isTooManyRequests())
        .andExpect(jsonPath("$.code").value("RATE_LIMITED"));
  }

  /**
   * Verifies settings authorization, optimistic versioning and registration-policy updates.
   *
   * <p>The scenario rejects anonymous access and stale versions, accepts a current version, rejects
   * unknown fields, and confirms that switching registration to CLOSED blocks new accounts.
   */
  @Test
  void settingsRequireMasterAndUseOptimisticVersion() throws Exception {
    mockMvc
        .perform(get("/instance/settings"))
        .andExpect(status().isUnauthorized())
        .andExpect(jsonPath("$.code").value("UNAUTHORIZED"));

    String accessToken = login("IntegrationMaster", "integration-test-password");
    mockMvc
        .perform(get("/instance/settings").header("Authorization", "Bearer " + accessToken))
        .andExpect(status().isOk())
        .andExpect(jsonPath("$.joinPolicy").value("APPROVAL_REQUIRED"))
        .andExpect(jsonPath("$.version").value(1));

    mockMvc
        .perform(
            patch("/instance/settings")
                .header("Authorization", "Bearer " + accessToken)
                .contentType("application/json")
                .content(
                    """
                    {"version":1,"name":"Updated Instance"}
                    """))
        .andExpect(status().isOk())
        .andExpect(jsonPath("$.name").value("Updated Instance"))
        .andExpect(jsonPath("$.version").value(2));

    mockMvc
        .perform(
            patch("/instance/settings")
                .header("Authorization", "Bearer " + accessToken)
                .contentType("application/json")
                .content(
                    """
                    {"version":1,"description":"stale update"}
                    """))
        .andExpect(status().isConflict())
        .andExpect(jsonPath("$.code").value("CONFLICT"));

    mockMvc
        .perform(
            patch("/instance/settings")
                .header("Authorization", "Bearer " + accessToken)
                .contentType("application/json")
                .content(
                    """
                    {"version":2,"ownerUserId":"unexpected"}
                    """))
        .andExpect(status().isBadRequest());

    mockMvc
        .perform(
            patch("/instance/settings")
                .header("Authorization", "Bearer " + accessToken)
                .contentType("application/json")
                .content(
                    """
                    {"version":2,"joinPolicy":"CLOSED"}
                    """))
        .andExpect(status().isOk());
    mockMvc
        .perform(
            post("/auth/register")
                .contentType("application/json")
                .content(
                    """
                    {"username":"closedregistration","password":"long-enough-password"}
                    """))
        .andExpect(status().isForbidden())
        .andExpect(jsonPath("$.code").value("REGISTRATION_CLOSED"));
  }

  /**
   * Verifies successful refresh rotation invalidates the old token and replay revokes the session.
   *
   * <p>After replaying the consumed credential, the test confirms even the replacement access token
   * can no longer authenticate.
   */
  @Test
  void refreshRotatesTokenAndReuseRevokesSession() throws Exception {
    MvcResult loginResult =
        mockMvc
            .perform(
                post("/auth/login")
                    .contentType("application/json")
                    .content(
                        """
                        {"username":"IntegrationMaster","password":"integration-test-password"}
                        """))
            .andExpect(status().isOk())
            .andReturn();
    String response = loginResult.getResponse().getContentAsString();
    String oldRefreshToken = JsonPath.read(response, "$.session.refreshToken");

    MvcResult refreshedResult =
        mockMvc
            .perform(
                post("/auth/refresh")
                    .contentType("application/json")
                    .content("{\"refreshToken\":\"" + oldRefreshToken + "\"}"))
            .andExpect(status().isOk())
            .andReturn();
    String refreshedResponse = refreshedResult.getResponse().getContentAsString();
    String newAccessToken = JsonPath.read(refreshedResponse, "$.session.accessToken");

    mockMvc
        .perform(
            post("/auth/refresh")
                .contentType("application/json")
                .content("{\"refreshToken\":\"" + oldRefreshToken + "\"}"))
        .andExpect(status().isUnauthorized())
        .andExpect(jsonPath("$.code").value("SESSION_REVOKED"));

    mockMvc
        .perform(get("/auth/me").header("Authorization", "Bearer " + newAccessToken))
        .andExpect(status().isUnauthorized());
  }

  /**
   * Verifies simultaneous refresh requests cannot both consume the same token.
   *
   * <p>Two requests are released together and must yield exactly one success and one unauthorized
   * response, exercising database serialization rather than only sequential behavior.
   */
  @Test
  void concurrentRefreshRequestsCannotBothSucceed() throws Exception {
    MvcResult loginResult =
        mockMvc
            .perform(
                post("/auth/login")
                    .contentType("application/json")
                    .content(
                        """
                        {"username":"IntegrationMaster","password":"integration-test-password"}
                        """))
            .andExpect(status().isOk())
            .andReturn();
    String refreshToken =
        JsonPath.read(loginResult.getResponse().getContentAsString(), "$.session.refreshToken");
    CountDownLatch start = new CountDownLatch(1);
    try (var executor = Executors.newFixedThreadPool(2)) {
      var first = executor.submit(() -> refreshAtSameTime(start, refreshToken));
      var second = executor.submit(() -> refreshAtSameTime(start, refreshToken));
      start.countDown();
      List<Integer> statuses =
          List.of(first.get(30, TimeUnit.SECONDS), second.get(30, TimeUnit.SECONDS));
      assertThat(statuses).containsExactlyInAnyOrder(200, 401);
    }
  }

  /**
   * Waits for the concurrency barrier and submits one refresh request.
   *
   * @param start latch released by the test to align the competing requests
   * @param refreshToken shared single-use token under test
   * @return HTTP status produced by the refresh endpoint
   * @throws Exception if the wait is interrupted or request processing fails
   */
  private int refreshAtSameTime(CountDownLatch start, String refreshToken) throws Exception {
    start.await(5, TimeUnit.SECONDS);
    return mockMvc
        .perform(
            post("/auth/refresh")
                .contentType("application/json")
                .content("{\"refreshToken\":\"" + refreshToken + "\"}"))
        .andReturn()
        .getResponse()
        .getStatus();
  }

  /**
   * Verifies session listing omits credentials and logout-all is scoped to one account.
   *
   * <p>The test creates sessions for both MASTER and MEMBER accounts, revokes all MASTER sessions,
   * then confirms the member's independent session remains usable.
   */
  @Test
  void logoutAllRevokesOnlyTheAuthenticatedUsersSessions() throws Exception {
    String masterToken = login("IntegrationMaster", "integration-test-password");
    mockMvc
        .perform(get("/auth/sessions").header("Authorization", "Bearer " + masterToken))
        .andExpect(status().isOk())
        .andExpect(jsonPath("$.sessions.length()").value(1))
        .andExpect(jsonPath("$.sessions[0].current").value(true))
        .andExpect(jsonPath("$.sessions[0].accessToken").doesNotExist());

    mockMvc
        .perform(
            patch("/instance/settings")
                .header("Authorization", "Bearer " + masterToken)
                .contentType("application/json")
                .content(
                    """
                    {"version":1,"joinPolicy":"PUBLIC"}
                    """))
        .andExpect(status().isOk());
    mockMvc
        .perform(
            post("/auth/register")
                .contentType("application/json")
                .content(
                    """
                    {"username":"activemember","password":"active-member-password-long"}
                    """))
        .andExpect(status().isCreated());
    String memberToken = login("activemember", "active-member-password-long");
    String secondMasterToken = login("IntegrationMaster", "integration-test-password");

    mockMvc
        .perform(post("/auth/logout-all").header("Authorization", "Bearer " + secondMasterToken))
        .andExpect(status().isNoContent());
    mockMvc
        .perform(get("/auth/me").header("Authorization", "Bearer " + masterToken))
        .andExpect(status().isUnauthorized());
    mockMvc
        .perform(get("/auth/me").header("Authorization", "Bearer " + memberToken))
        .andExpect(status().isOk());
  }

  /**
   * Verifies a MEMBER cannot read or modify MASTER-only instance settings.
   *
   * <p>The scenario also exercises exact username uniqueness and confirms public registration does
   * not implicitly create a session.
   */
  @Test
  void memberCannotReadOrUpdateAdministrativeSettings() throws Exception {
    String masterToken = login("IntegrationMaster", "integration-test-password");
    mockMvc
        .perform(
            patch("/instance/settings")
                .header("Authorization", "Bearer " + masterToken)
                .contentType("application/json")
                .content(
                    """
                    {"version":1,"joinPolicy":"PUBLIC"}
                    """))
        .andExpect(status().isOk());

    mockMvc
        .perform(
            post("/auth/register")
                .contentType("application/json")
                .content(
                    """
                    {"username":"integrationmember","password":"member-password-that-is-long"}
                    """))
        .andExpect(status().isCreated())
        .andExpect(jsonPath("$.user.status").value("ACTIVE"))
        .andExpect(jsonPath("$.session").doesNotExist());

    mockMvc
        .perform(
            post("/auth/register")
                .contentType("application/json")
                .content(
                    """
                    {"username":"integrationmember","password":"another-long-password"}
                    """))
        .andExpect(status().isConflict())
        .andExpect(jsonPath("$.code").value("USERNAME_TAKEN"));

    String memberToken = login("integrationmember", "member-password-that-is-long");
    mockMvc
        .perform(get("/instance/settings").header("Authorization", "Bearer " + memberToken))
        .andExpect(status().isForbidden());
    mockMvc
        .perform(
            patch("/instance/settings")
                .header("Authorization", "Bearer " + memberToken)
                .contentType("application/json")
                .content(
                    """
                    {"version":2,"name":"Unauthorized"}
                    """))
        .andExpect(status().isForbidden());
  }

  /**
   * Verifies that usernames differing only by case are distinct accounts in the same instance.
   *
   * <p>Registering {@code Thiago} and then {@code thiago} must succeed independently, while a
   * second registration of {@code Thiago} is rejected as a conflict.
   */
  @Test
  void registrationTreatsUsernameCaseAsSignificant() throws Exception {
    mockMvc
        .perform(
            post("/auth/register")
                .with(request -> {
                  request.setRemoteAddr("192.0.2.88");
                  return request;
                })
                .contentType("application/json")
                .content(
                    """
                    {"username":"Thiago","password":"long-enough-password"}
                    """))
        .andExpect(status().isAccepted())
        .andExpect(jsonPath("$.user.username").value("Thiago"));

    mockMvc
        .perform(
            post("/auth/register")
                .with(request -> {
                  request.setRemoteAddr("192.0.2.88");
                  return request;
                })
                .contentType("application/json")
                .content(
                    """
                    {"username":"thiago","password":"another-long-password"}
                    """))
        .andExpect(status().isAccepted())
        .andExpect(jsonPath("$.user.username").value("thiago"));

    mockMvc
        .perform(
            post("/auth/register")
                .with(request -> {
                  request.setRemoteAddr("192.0.2.88");
                  return request;
                })
                .contentType("application/json")
                .content(
                    """
                    {"username":"Thiago","password":"yet-another-long-password"}
                    """))
        .andExpect(status().isConflict())
        .andExpect(jsonPath("$.code").value("USERNAME_TAKEN"));
  }

  /**
   * Verifies login requires the exact registered username spelling.
   *
   * <p>A valid password submitted with a different case must fail as invalid credentials rather
   * than authenticating the similarly named account.
   */
  @Test
  void loginRejectsUsernameWithDifferentCase() throws Exception {
    mockMvc
        .perform(
            post("/auth/login")
                .contentType("application/json")
                .content(
                    """
                    {"username":"integrationmaster","password":"integration-test-password"}
                    """))
        .andExpect(status().isUnauthorized())
        .andExpect(jsonPath("$.code").value("INVALID_CREDENTIALS"));
  }

  /**
   * Verifies usernames containing characters outside the allowed alphabet are rejected.
   *
   * <p>The current API maps this validation failure to HTTP 400 with {@code VALIDATION_ERROR}.
   */
  @Test
  void registrationRejectsUsernameWithInvalidCharacter() throws Exception {
    mockMvc
        .perform(
            post("/auth/register")
                .with(request -> {
                  request.setRemoteAddr("192.0.2.89");
                  return request;
                })
                .contentType("application/json")
                .content(
                    """
                    {"username":"user_name","password":"long-enough-password"}
                    """))
        .andExpect(status().isBadRequest())
        .andExpect(jsonPath("$.code").value("VALIDATION_ERROR"));
  }

  /**
   * Logs in through the HTTP API and extracts the newly issued access token.
   *
   * @param username account name to authenticate
   * @param password matching plaintext test credential
   * @return bearer access token from the successful login response
   * @throws Exception if the HTTP request fails or the expected response cannot be read
   */
  private String login(String username, String password) throws Exception {
    MvcResult result =
        mockMvc
            .perform(
                post("/auth/login")
                    .contentType("application/json")
                    .content(
                        "{\"username\":\"" + username + "\",\"password\":\"" + password + "\"}"))
            .andExpect(status().isOk())
            .andReturn();
    return JsonPath.read(result.getResponse().getContentAsString(), "$.session.accessToken");
  }

  /**
   * Replaces the production environment reader with controllable test input.
   *
   * <p>The static reference allows an individual test to vary bootstrap values while preserving the
   * real bootstrap service and persistence flow.
   */
  @TestConfiguration
  static class BootstrapEnvironmentTestConfiguration {
    /**
     * Supplies the values currently configured by the test.
     *
     * @return bootstrap input set for the current test scenario
     */
    @Bean
    @Primary
    BootstrapEnvironment integrationBootstrapEnvironment() {
      return () -> BOOTSTRAP_INPUT.get();
    }
  }
}
