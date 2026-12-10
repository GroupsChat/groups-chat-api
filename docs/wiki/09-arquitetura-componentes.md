<!-- PAGE_ID: groups-chat-api_09_arquitetura-e-componentes -->
<details>
<summary>📚 Relevant source files</summary>

Os fontes abaixo foram usados como contexto desta página:

- [GroupsChatApplication.java:14](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/java/com/groups/chat/groups_chat/GroupsChatApplication.java#L14)
- [pom.xml:7-21](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/pom.xml#L7-L21)
- [pom.xml:39-158](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/pom.xml#L39-L158)
- [application.properties:1-2](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/resources/application.properties#L1-L2)
- [AuthController.java:40-190](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/java/com/groups/chat/groups_chat/controller/auth/AuthController.java#L40-L190)
- [InstanceController.java:28-124](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/java/com/groups/chat/groups_chat/controller/instance/InstanceController.java#L28-L124)
- [AuthenticationService.java:41-318](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/java/com/groups/chat/groups_chat/service/auth/AuthenticationService.java#L41-L318)
- [SessionService.java:29-249](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/java/com/groups/chat/groups_chat/service/auth/SessionService.java#L29-L249)
- [BootstrapService.java:31-52](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/java/com/groups/chat/groups_chat/service/bootstrap/BootstrapService.java#L31-L52)
- [InstanceSettingsService.java:29-230](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/java/com/groups/chat/groups_chat/service/instance/InstanceSettingsService.java#L29-L230)
- [UserEntity.java:27-67](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/java/com/groups/chat/groups_chat/model/entity/UserEntity.java#L27-L67)
- [InstanceEntity.java:27-52](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/java/com/groups/chat/groups_chat/model/entity/InstanceEntity.java#L27-L52)

</details>

# Arquitetura e catálogo de componentes

> **Related Pages**: [[Inicialização e bootstrap|02-bootstrap.md]], [[Descoberta e configurações da instância|03-instancia.md]], [[API de autenticação|04-api-autenticacao.md]], [[Fluxos de autenticação e segurança|05-autenticacao-seguranca.md]]

---

<!-- BEGIN:AUTOGEN groups-chat-api_09_arquitetura-e-componentes_visao-arquitetural -->
## Visão arquitetural

O sistema é um monólito Spring Boot organizado por domínio técnico: entrada HTTP, serviços de aplicação, segurança, persistência JPA, configuração e DTOs. O ponto de entrada ativa o contexto Spring com `@SpringBootApplication` e Java 25; a configuração do Maven inclui Spring WebMVC, Security, Validation, Data JPA, Redis, JDBC Session, Flyway e PostgreSQL ([GroupsChatApplication.java:14-18](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/java/com/groups/chat/groups_chat/GroupsChatApplication.java#L14-L18), [pom.xml:7-21](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/pom.xml#L7-L21), [pom.xml:39-99](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/pom.xml#L39-L99)).

As propriedades da aplicação definem o nome `groups-chat` e fazem o framework resolver cabeçalhos encaminhados. Não há configuração explícita de banco ou Redis neste arquivo ([application.properties:1-2](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/resources/application.properties#L1-L2)).

```mermaid
graph TD
    A["Controladores HTTP"] --> B["Serviços de aplicação"]
    B --> C["Repositórios JPA"]
    C --> D["Entidades"]
    B --> E["Serviços de segurança"]
    E --> F["Tokens e sessões"]
    F --> C
    G["BootstrapRunner"] --> H["BootstrapService"]
    H --> C
    I["SecurityConfiguration"] --> J["TokenAuthenticationFilter"]
    J --> F
    K["PostgreSQL"]
    C --> K
```

O diagrama representa dependências identificáveis por composição e chamadas no código. Ele não prova disponibilidade de Redis, banco externo ou tarefas em execução em runtime; essas propriedades requerem evidência operacional adicional. A única integração confirmada por configuração do módulo é o conjunto de dependências do Maven ([pom.xml:39-99](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/pom.xml#L39-L99)).

Source: [GroupsChatApplication.java:14-18](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/java/com/groups/chat/groups_chat/GroupsChatApplication.java#L14-L18), [pom.xml:39-99](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/pom.xml#L39-L99), [application.properties:1-2](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/resources/application.properties#L1-L2)
<!-- END:AUTOGEN groups-chat-api_09_arquitetura-e-componentes_visao-arquitetural -->

---

<!-- BEGIN:AUTOGEN groups-chat-api_09_arquitetura-e-componentes_pacotes-e-camadas -->
## Pacotes e camadas

### Organização por responsabilidade

| Camada/pacote | Tipos principais | Responsabilidade confirmada |
|---|---|---|
| raiz | `GroupsChatApplication` | Bootstrap do Spring Boot ([GroupsChatApplication.java:14-18](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/java/com/groups/chat/groups_chat/GroupsChatApplication.java#L14-L18)). |
| `config`, `config.bootstrap` | `PasswordEncodingConfiguration`, `SecurityConfiguration`, `BootstrapEnvironment`, `BootstrapInput`, `BootstrapRunner`, `SystemBootstrapEnvironment` | Beans de senha e segurança, ambiente de bootstrap e inicialização. |
| `controller`, `controller.auth`, `controller.instance`, `controller.advice` | `AuthController`, `InstanceController`, `ApiExceptionHandler` | Tradução HTTP, contratos REST e Problem Details. |
| `dto.auth`, `dto.instance` | 15 records de autenticação/instância e DTO de patch | Entrada e saída serializável da API. |
| `service`, `service.auth`, `service.bootstrap`, `service.instance` | canonicalizador, autenticação, sessões, tokens, bootstrap e configurações | Regras de aplicação e orquestração transacional. |
| `repository` | cinco interfaces JPA | Consultas persistentes e locks pessimistas. |
| `model`, `model.entity`, `model.enums` | entidade base, cinco entidades, quatro enums | Modelo JPA e domínio persistido. |
| `security` | `AuthenticatedUser`, `TokenAuthenticationFilter` | Principal autenticado e filtro bearer. |
| `exception` | `ApiException` | Exceção HTTP tipada com status, código e mensagem. |

A camada HTTP depende diretamente dos serviços. `AuthController` recebe `AuthenticationService` e `SessionService`; `InstanceController` recebe `InstanceSettingsService` ([AuthController.java:40-67](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/java/com/groups/chat/groups_chat/controller/auth/AuthController.java#L40-L67), [InstanceController.java:28-58](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/java/com/groups/chat/groups_chat/controller/instance/InstanceController.java#L28-L58)). Os serviços usam repositórios JPA e entidades diretamente; não há uma camada de porta/adapter separada visível no código de produção.

```mermaid
graph TD
    A["Controller"] --> B["Service"]
    B --> C["Repository"]
    C --> D["Entity"]
    B --> E["DTO"]
    A --> E
    F["Security"] --> B
    G["Config"] --> B
    G --> F
    H["Exception"] --> A
    H --> B
    I["Enums"] --> D
```

### Dependências externas relevantes

O projeto usa Spring Boot 4.2.0, Java 25, Spring WebMVC, Security, Validation, JPA, Redis, JDBC Session, Flyway, PostgreSQL, Lombok e UUID Creator ([pom.xml:7-21](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/pom.xml#L7-L21), [pom.xml:39-99](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/pom.xml#L39-L99)). A análise estática não determina quais beans externos são efetivamente disponíveis ou conectados em runtime.

```mermaid
classDiagram
    class GroupsChatApplication
    class AuthController
    class InstanceController
    class AuthenticationService
    class SessionService
    class InstanceSettingsService
    class BootstrapService
    class BaseEntity
    class JpaRepository
    class AuthenticatedUser
    AuthController --> AuthenticationService
    AuthController --> SessionService
    InstanceController --> InstanceSettingsService
    AuthenticationService --> JpaRepository
    SessionService --> JpaRepository
    InstanceSettingsService --> JpaRepository
    BootstrapService --> JpaRepository
    BaseEntity <|-- UserEntity
    BaseEntity <|-- AuthSessionEntity
    AuthenticatedUser --> AuthenticationService
```

Source: [AuthController.java:40-50](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/java/com/groups/chat/groups_chat/controller/auth/AuthController.java#L40-L50), [InstanceController.java:28-43](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/java/com/groups/chat/groups_chat/controller/instance/InstanceController.java#L28-L43), [pom.xml:39-99](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/pom.xml#L39-L99)
<!-- END:AUTOGEN groups-chat-api_09_arquitetura-e-componentes_pacotes-e-camadas -->

---

<!-- BEGIN:AUTOGEN groups-chat-api_09_arquitetura-e-componentes_inventario-de-tipos -->
## Inventário de classes e tipos

O inventário abaixo cobre os 53 arquivos Java de produção presentes em `src/main/java`. Foram identificados classes, interfaces, records e enums; tipos aninhados são listados separadamente.

### Bootstrap e configuração

| Tipo | Forma | Membros/assuntos principais | Evidência |
|---|---|---|---|
| `GroupsChatApplication` | classe | `main(String[])` | ([GroupsChatApplication.java:14-18](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/java/com/groups/chat/groups_chat/GroupsChatApplication.java#L14-L18)) |
| `PasswordEncodingConfiguration` | `@Configuration` | bean de `PasswordEncoder` | ([PasswordEncodingConfiguration.java:16-27](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/java/com/groups/chat/groups_chat/config/PasswordEncodingConfiguration.java#L16-L27)) |
| `SecurityConfiguration` | `@Configuration` | cadeia HTTP; `writeProblem(...)` privada | ([SecurityConfiguration.java:25-88](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/java/com/groups/chat/groups_chat/config/SecurityConfiguration.java#L25-L88)) |
| `BootstrapEnvironment` | interface | `read(): BootstrapInput` | ([BootstrapEnvironment.java:10-12](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/java/com/groups/chat/groups_chat/config/bootstrap/BootstrapEnvironment.java#L10-L12)) |
| `BootstrapInput` | record | `masterUsername`, `masterPassword`, `instanceName`; `toString()` com senha mascarada | ([BootstrapInput.java:11-31](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/java/com/groups/chat/groups_chat/config/bootstrap/BootstrapInput.java#L11-L31)) |
| `BootstrapRunner` | classe, `ApplicationRunner` | campo `bootstrapService`; `run(ApplicationArguments)` | ([BootstrapRunner.java:18-25](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/java/com/groups/chat/groups_chat/config/bootstrap/BootstrapRunner.java#L18-L25)) |
| `SystemBootstrapEnvironment` | classe, implementa `BootstrapEnvironment` | constantes das três variáveis de ambiente; `read()` | ([SystemBootstrapEnvironment.java:13-48](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/java/com/groups/chat/groups_chat/config/bootstrap/SystemBootstrapEnvironment.java#L13-L48)) |

### Controladores, erros e segurança

| Tipo | Forma | Membros/assuntos principais | Evidência |
|---|---|---|---|
| `AuthController` | classe | `register`, `login`, `refresh`, `logout`, `currentUser`, `sessions`, `revokeSession`, `logoutAll`, `sessionResponse` | ([AuthController.java:40-190](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/java/com/groups/chat/groups_chat/controller/auth/AuthController.java#L40-L190)) |
| `InstanceController` | classe | `info`, `settings`, `updateSettings`, resolução da URL pública | ([InstanceController.java:28-124](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/java/com/groups/chat/groups_chat/controller/instance/InstanceController.java#L28-L124)) |
| `ApiExceptionHandler` | `@RestControllerAdvice` | handlers para `ApiException` e validação/erros HTTP | ([ApiExceptionHandler.java:21-120](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/java/com/groups/chat/groups_chat/controller/advice/ApiExceptionHandler.java#L21-L120)) |
| `ApiException` | classe, estende `RuntimeException` | `status`, `code`; getters | ([ApiException.java:12-43](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/java/com/groups/chat/groups_chat/exception/ApiException.java#L12-L43)) |
| `AuthenticatedUser` | record, `UserDetails` | `id`, `username`, `role`, `sessionId`; `getName()` | ([AuthenticatedUser.java:19-27](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/java/com/groups/chat/groups_chat/security/AuthenticatedUser.java#L19-L27)) |
| `TokenAuthenticationFilter` | classe, estende `OncePerRequestFilter` | campo `SessionService`; `doFilterInternal(...)` | ([TokenAuthenticationFilter.java:26-48](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/java/com/groups/chat/groups_chat/security/TokenAuthenticationFilter.java#L26-L48)) |

### DTOs

| Tipo | Forma | Componentes/campos principais | Evidência |
|---|---|---|---|
| `AuthSessionResponse`, `AuthSessionsResponse` | records | sessão individual e lista de sessões | ([AuthSessionResponse.java:20-31](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/java/com/groups/chat/groups_chat/dto/auth/AuthSessionResponse.java#L20-L31), [AuthSessionsResponse.java:12](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/java/com/groups/chat/groups_chat/dto/auth/AuthSessionsResponse.java#L12)) |
| `LoginRequest`, `LoginResponse` | records | username/senha/dispositivo; usuário e sessão | ([LoginRequest.java:17-20](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/java/com/groups/chat/groups_chat/dto/auth/LoginRequest.java#L17-L20), [LoginResponse.java:12](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/java/com/groups/chat/groups_chat/dto/auth/LoginResponse.java#L12)) |
| `RefreshRequest`, `RefreshResponse` | records | refresh token; sessão renovada | ([RefreshRequest.java:14](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/java/com/groups/chat/groups_chat/dto/auth/RefreshRequest.java#L14), [RefreshResponse.java:11](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/java/com/groups/chat/groups_chat/dto/auth/RefreshResponse.java#L11)) |
| `RegisterRequest`, `RegisterResponse` | records | username/senha; perfil criado | ([RegisterRequest.java:16-19](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/java/com/groups/chat/groups_chat/dto/auth/RegisterRequest.java#L16-L19), [RegisterResponse.java:11](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/java/com/groups/chat/groups_chat/dto/auth/RegisterResponse.java#L11)) |
| `SessionResponse`, `UserResponse` | records | tokens expiram em/expires; dados públicos do usuário | ([SessionResponse.java:16-25](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/java/com/groups/chat/groups_chat/dto/auth/SessionResponse.java#L16-L25), [UserResponse.java:22-29](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/java/com/groups/chat/groups_chat/dto/auth/UserResponse.java#L22-L29)) |
| `InstanceInfoResponse` | record raiz aninhado | identidade, protocolo, endpoints e features | ([InstanceInfoResponse.java:18-28](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/java/com/groups/chat/groups_chat/dto/instance/InstanceInfoResponse.java#L18-L28)) |
| `InstanceInfo`, `ProtocolInfo`, `EndpointInfo`, `FeatureInfo` | records aninhados | metadados da instância, protocolo, endpoints e recursos | ([InstanceInfoResponse.java:30-61](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/java/com/groups/chat/groups_chat/dto/instance/InstanceInfoResponse.java#L30-L61)) |
| `InstanceSettingsPatchRequest` | classe | setters explícitos para versão/nome/descrição/ícone/política; setter desconhecido | ([InstanceSettingsPatchRequest.java:15-88](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/java/com/groups/chat/groups_chat/dto/instance/InstanceSettingsPatchRequest.java#L15-L88)) |
| `InstanceSettingsResponse` | record | nome, descrição, ícone, política, versão e atualização | ([InstanceSettingsResponse.java:21-29](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/java/com/groups/chat/groups_chat/dto/instance/InstanceSettingsResponse.java#L21-L29)) |

### Serviços

| Tipo | Forma | Campos/métodos principais | Evidência |
|---|---|---|---|
| `UsernameCanonicalizer` | classe | padrão username; `canonicalize(String)` | ([UsernameCanonicalizer.java:16-26](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/java/com/groups/chat/groups_chat/service/UsernameCanonicalizer.java#L16-L26)) |
| `AuthenticationService` | classe | repositórios, encoder, canonicalizador, sessão e limitador; `register`, `login`, `listSessions`, `revokeOwnedSession` | ([AuthenticationService.java:41-318](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/java/com/groups/chat/groups_chat/service/auth/AuthenticationService.java#L41-L318)) |
| `RegisterResult` | record aninhado | `user`, `pendingApproval` | ([AuthenticationService.java:318](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/java/com/groups/chat/groups_chat/service/auth/AuthenticationService.java#L318)) |
| `DummyPasswordHash` | classe | hash pré-calculado; `value()` | ([DummyPasswordHash.java:14-31](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/java/com/groups/chat/groups_chat/service/auth/DummyPasswordHash.java#L14-L31)) |
| `LoginAttemptLimiter` | classe | limites de login/cadastro/refresh e janela; métodos sincronizados | ([LoginAttemptLimiter.java:17-121](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/java/com/groups/chat/groups_chat/service/auth/LoginAttemptLimiter.java#L17-L121)) |
| `AttemptWindow` | record aninhado privado | `startedAt`, `attempts` | ([LoginAttemptLimiter.java:121](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/java/com/groups/chat/groups_chat/service/auth/LoginAttemptLimiter.java#L121)) |
| `RefreshOutcome` | record | `tokens`, `failureCode`; `success`, `failure`, `succeeded` | ([RefreshOutcome.java:13-39](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/java/com/groups/chat/groups_chat/service/auth/RefreshOutcome.java#L13-L39)) |
| `SessionService` | classe | tempos de sessão, repositórios e token service; criar, autenticar, renovar, revogar | ([SessionService.java:29-249](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/java/com/groups/chat/groups_chat/service/auth/SessionService.java#L29-L249)) |
| `SessionTokenValues` | record aninhado privado | `accessToken`, `refreshToken` | ([SessionService.java:249](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/java/com/groups/chat/groups_chat/service/auth/SessionService.java#L249)) |
| `SessionTokens` | record | metadados públicos/privados de acesso e refresh | ([SessionTokens.java:17-25](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/java/com/groups/chat/groups_chat/service/auth/SessionTokens.java#L17-L25)) |
| `TokenService` | classe | `SecureRandom`; `generateToken()`, `hash(String)` | ([TokenService.java:17-39](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/java/com/groups/chat/groups_chat/service/auth/TokenService.java#L17-L39)) |
| `BootstrapInputValidator` | classe | padrões e limites; `validate(BootstrapInput)` | ([BootstrapInputValidator.java:16-33](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/java/com/groups/chat/groups_chat/service/bootstrap/BootstrapInputValidator.java#L16-L33)) |
| `BootstrapService` | classe | repositórios e encoder; `initialize()` | ([BootstrapService.java:31-52](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/java/com/groups/chat/groups_chat/service/bootstrap/BootstrapService.java#L31-L52)) |
| `InvalidBootstrapInputException` | exceção | mensagem de validação de bootstrap | ([InvalidBootstrapInputException.java:9-16](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/java/com/groups/chat/groups_chat/service/bootstrap/InvalidBootstrapInputException.java#L9-L16)) |
| `InstanceSettingsService` | classe | repositórios e limites; get/update, autorização MASTER e validação de patch | ([InstanceSettingsService.java:29-230](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/java/com/groups/chat/groups_chat/service/instance/InstanceSettingsService.java#L29-L230)) |

### Repositórios, modelo e enums

| Tipo | Forma | Campos/métodos principais | Evidência |
|---|---|---|---|
| `BaseEntity` | classe JPA | `id`, gerado/atribuído em `@PrePersist` | ([BaseEntity.java:19-32](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/java/com/groups/chat/groups_chat/model/BaseEntity.java#L19-L32)) |
| `UserEntity` | entidade JPA | instância, username/canonical, hash, role, status, createdAt | ([UserEntity.java:27-67](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/java/com/groups/chat/groups_chat/model/entity/UserEntity.java#L27-L67)) |
| `InstanceEntity` | entidade JPA | status, createdAt, ownerUserId, settings | ([InstanceEntity.java:27-52](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/java/com/groups/chat/groups_chat/model/entity/InstanceEntity.java#L27-L52)) |
| `InstanceSettingsEntity` | entidade JPA | name, description, icon, joinPolicy, version, instance, updatedAt | ([InstanceSettingsEntity.java:31-73](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/java/com/groups/chat/groups_chat/model/entity/InstanceSettingsEntity.java#L31-L73)) |
| `AuthSessionEntity` | entidade JPA | usuário, dispositivo, timestamps, hashes de acesso/refresh, revogação | ([AuthSessionEntity.java:21-64](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/java/com/groups/chat/groups_chat/model/entity/AuthSessionEntity.java#L21-L64)) |
| `RefreshTokenHistoryEntity` | entidade JPA | sessionId, tokenHash, usedAt | ([RefreshTokenHistoryEntity.java:23-47](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/java/com/groups/chat/groups_chat/model/entity/RefreshTokenHistoryEntity.java#L23-L47)) |
| `InstanceStatus` | enum | `UNINITIALIZED`, `READY` | ([InstanceStatus.java:9-13](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/java/com/groups/chat/groups_chat/model/enums/InstanceStatus.java#L9-L13)) |
| `JoinPolicy` | enum | `PUBLIC`, `APPROVAL_REQUIRED`, `CLOSED` | ([JoinPolicy.java:9-15](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/java/com/groups/chat/groups_chat/model/enums/JoinPolicy.java#L9-L15)) |
| `UserRole` | enum | `MASTER`, `ADMIN`, `MEMBER` | ([UserRole.java:9-15](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/java/com/groups/chat/groups_chat/model/enums/UserRole.java#L9-L15)) |
| `UserStatus` | enum | `ACTIVE`, `PENDING`, `DISABLED` | ([UserStatus.java:10-16](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/java/com/groups/chat/groups_chat/model/enums/UserStatus.java#L10-L16)) |
| `UserRepository` | interface JPA | consulta por instância e username canonical | ([UserRepository.java:16-24](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/java/com/groups/chat/groups_chat/repository/UserRepository.java#L16-L24)) |
| `InstanceRepository` | interface JPA | consulta da instância única de bootstrap | ([InstanceRepository.java:16-34](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/java/com/groups/chat/groups_chat/repository/InstanceRepository.java#L16-L34)) |
| `InstanceSettingsRepository` | interface JPA | leitura normal e com lock pessimista por instanceId | ([InstanceSettingsRepository.java:19-36](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/java/com/groups/chat/groups_chat/repository/InstanceSettingsRepository.java#L19-L36)) |
| `AuthSessionRepository` | interface JPA | consultas por hashes, ID, usuário e revogação; locks | ([AuthSessionRepository.java:20-72](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/java/com/groups/chat/groups_chat/repository/AuthSessionRepository.java#L20-L72)) |
| `RefreshTokenHistoryRepository` | interface JPA | consulta por tokenHash | ([RefreshTokenHistoryRepository.java:15-23](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/java/com/groups/chat/groups_chat/repository/RefreshTokenHistoryRepository.java#L15-L23)) |

```mermaid
classDiagram
    class BaseEntity
    class InstanceEntity
    class InstanceSettingsEntity
    class UserEntity
    class AuthSessionEntity
    class RefreshTokenHistoryEntity
    class InstanceStatus
    class JoinPolicy
    class UserRole
    class UserStatus
    BaseEntity <|-- InstanceEntity
    BaseEntity <|-- InstanceSettingsEntity
    BaseEntity <|-- UserEntity
    BaseEntity <|-- AuthSessionEntity
    BaseEntity <|-- RefreshTokenHistoryEntity
    InstanceEntity *-- InstanceSettingsEntity
    InstanceEntity --> InstanceStatus
    InstanceSettingsEntity --> JoinPolicy
    UserEntity --> UserRole
    UserEntity --> UserStatus
```

Os tipos aninhados confirmados são `InstanceInfo`, `ProtocolInfo`, `EndpointInfo` e `FeatureInfo` em `InstanceInfoResponse`; `RegisterResult` em `AuthenticationService`; `AttemptWindow` em `LoginAttemptLimiter`; e `SessionTokenValues` em `SessionService`. Não foi encontrada uma declaração aninhada adicional além dessas no inventário produzido pelo código ([InstanceInfoResponse.java:30-61](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/java/com/groups/chat/groups_chat/dto/instance/InstanceInfoResponse.java#L30-L61), [AuthenticationService.java:318](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/java/com/groups/chat/groups_chat/service/auth/AuthenticationService.java#L318), [LoginAttemptLimiter.java:121](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/java/com/groups/chat/groups_chat/service/auth/LoginAttemptLimiter.java#L121), [SessionService.java:249](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/java/com/groups/chat/groups_chat/service/auth/SessionService.java#L249)).

Source: [InstanceInfoResponse.java:18-61](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/java/com/groups/chat/groups_chat/dto/instance/InstanceInfoResponse.java#L18-L61), [AuthenticationService.java:318](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/java/com/groups/chat/groups_chat/service/auth/AuthenticationService.java#L318), [LoginAttemptLimiter.java:121](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/java/com/groups/chat/groups_chat/service/auth/LoginAttemptLimiter.java#L121), [SessionService.java:249](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/java/com/groups/chat/groups_chat/service/auth/SessionService.java#L249)
<!-- END:AUTOGEN groups-chat-api_09_arquitetura-e-componentes_inventario-de-tipos -->

---

<!-- BEGIN:AUTOGEN groups-chat-api_09_arquitetura-e-componentes_assinaturas-e-relacionamentos -->
## Assinaturas e relacionamentos

### Entrada HTTP e contratos

`AuthController` declara um construtor com `AuthenticationService` e `SessionService`. Seus endpoints públicos incluem `register(RegisterRequest, HttpServletRequest)`, `login(LoginRequest, HttpServletRequest)`, `refresh(RefreshRequest, HttpServletRequest)` e os métodos autenticados `logout`, `currentUser`, `sessions`, `revokeSession` e `logoutAll` ([AuthController.java:40-179](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/java/com/groups/chat/groups_chat/controller/auth/AuthController.java#L40-L179)).

`InstanceController` recebe `InstanceSettingsService` e uma URL pública opcional via `@Value`; expõe `info(HttpServletRequest)`, `settings(AuthenticatedUser)` e `updateSettings(AuthenticatedUser, InstanceSettingsPatchRequest)`. Os métodos privados resolvem a URL configurada ou a URL da requisição ([InstanceController.java:28-124](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/java/com/groups/chat/groups_chat/controller/instance/InstanceController.java#L28-L124)).

`ApiExceptionHandler` relaciona `ApiException` a respostas Problem Details. `ApiException` é uma exceção com `HttpStatus status`, `String code` e mensagem herdada ([ApiException.java:12-43](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/java/com/groups/chat/groups_chat/exception/ApiException.java#L12-L43), [ApiExceptionHandler.java:21-120](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/java/com/groups/chat/groups_chat/controller/advice/ApiExceptionHandler.java#L21-L120)).

### Segurança e sessões

`TokenAuthenticationFilter` depende de `SessionService` e sobrescreve `doFilterInternal(HttpServletRequest, HttpServletResponse, FilterChain)`; `AuthenticatedUser` é um principal `UserDetails` com UUID, username, role e sessionId ([TokenAuthenticationFilter.java:26-48](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/java/com/groups/chat/groups_chat/security/TokenAuthenticationFilter.java#L26-L48), [AuthenticatedUser.java:19-27](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/java/com/groups/chat/groups_chat/security/AuthenticatedUser.java#L19-L27)).

`SessionService` depende de `AuthSessionRepository`, `RefreshTokenHistoryRepository`, `UserRepository` e `TokenService`. A relação chamadora está confirmada pelo filtro e pelo controlador em seus respectivos campos/construtores: o filtro usa `authenticateAccessToken`; `AuthController` delega logout e logout-all ao `SessionService` ([SessionService.java:29-37](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/java/com/groups/chat/groups_chat/service/auth/SessionService.java#L29-L37), [TokenAuthenticationFilter.java:26-48](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/java/com/groups/chat/groups_chat/security/TokenAuthenticationFilter.java#L26-L48), [AuthController.java:131-179](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/java/com/groups/chat/groups_chat/controller/auth/AuthController.java#L131-L179)).

`RefreshOutcome` encapsula `SessionTokens` ou `failureCode`; `RefreshOutcome.success`, `failure` e `succeeded()` são os métodos públicos estáticos/de instância confirmados ([RefreshOutcome.java:13-39](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/java/com/groups/chat/groups_chat/service/auth/RefreshOutcome.java#L13-L39)).

```mermaid
classDiagram
    class AuthController
    class InstanceController
    class AuthenticationService
    class SessionService
    class TokenAuthenticationFilter
    class AuthenticatedUser
    class TokenService
    class RefreshOutcome
    class InstanceSettingsService
    class BootstrapService
    class BootstrapRunner
    AuthController --> AuthenticationService
    AuthController --> SessionService
    InstanceController --> InstanceSettingsService
    TokenAuthenticationFilter --> SessionService
    SessionService --> TokenService
    SessionService --> RefreshOutcome
    SessionService --> AuthenticatedUser
    AuthenticationService --> SessionService
    BootstrapRunner --> BootstrapService
    RefreshOutcome --> SessionTokens
```

### Identidade e autenticação

`AuthenticationService` recebe cinco repositórios, `PasswordEncoder`, `DummyPasswordHash`, `UsernameCanonicalizer`, `SessionService` e `LoginAttemptLimiter`. Suas operações públicas são `register`, `login`, `allowRefresh`, `listSessions`, `currentUser` e `revokeOwnedSession`; a saída de registro usa o record aninhado `RegisterResult` ([AuthenticationService.java:41-67](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/java/com/groups/chat/groups_chat/service/auth/AuthenticationService.java#L41-L67), [AuthenticationService.java:152-209](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/java/com/groups/chat/groups_chat/service/auth/AuthenticationService.java#L152-L209), [AuthenticationService.java:318](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/java/com/groups/chat/groups_chat/service/auth/AuthenticationService.java#L318)).

`LoginAttemptLimiter` mantém um `LinkedHashMap<String, AttemptWindow>`, com limites distintos para login, registro e refresh e uma janela de 15 minutos. Os métodos públicos sincronizados são `allow`, `allowRegistration`, `allowRefresh` e `clear` ([LoginAttemptLimiter.java:17-62](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/java/com/groups/chat/groups_chat/service/auth/LoginAttemptLimiter.java#L17-L62), [LoginAttemptLimiter.java:111-121](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/java/com/groups/chat/groups_chat/service/auth/LoginAttemptLimiter.java#L111-L121)).

`UsernameCanonicalizer` usa o padrão `[A-Za-z0-9_.-]{3,32}` e expõe `canonicalize(String)`. `DummyPasswordHash` recebe `PasswordEncoder` e expõe o hash pré-calculado via `value()` ([UsernameCanonicalizer.java:16-26](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/java/com/groups/chat/groups_chat/service/UsernameCanonicalizer.java#L16-L26), [DummyPasswordHash.java:14-31](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/java/com/groups/chat/groups_chat/service/auth/DummyPasswordHash.java#L14-L31)).

### Bootstrap e instância

`BootstrapRunner` implementa `ApplicationRunner` e chama `BootstrapService.initialize()` em `run(ApplicationArguments)`. `BootstrapService` depende de três repositórios, `BootstrapEnvironment`, `BootstrapInputValidator` e `PasswordEncoder` ([BootstrapRunner.java:18-25](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/java/com/groups/chat/groups_chat/config/bootstrap/BootstrapRunner.java#L18-L25), [BootstrapService.java:31-52](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/java/com/groups/chat/groups_chat/service/bootstrap/BootstrapService.java#L31-L52)).

`SystemBootstrapEnvironment` implementa `BootstrapEnvironment` e lê `BOOTSTRAP_MASTER_USERNAME`, `BOOTSTRAP_MASTER_PASSWORD` e `BOOTSTRAP_INSTANCE_NAME`; `BootstrapInputValidator.validate(BootstrapInput)` aplica padrões e limites antes do provisionamento ([SystemBootstrapEnvironment.java:13-48](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/java/com/groups/chat/groups_chat/config/bootstrap/SystemBootstrapEnvironment.java#L13-L48), [BootstrapInputValidator.java:16-33](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/java/com/groups/chat/groups_chat/service/bootstrap/BootstrapInputValidator.java#L16-L33)).

`InstanceSettingsService` recebe `InstanceRepository` e `InstanceSettingsRepository`, expõe `getSettings(AuthenticatedUser)`, `updateSettings(AuthenticatedUser, InstanceSettingsPatchRequest)`, `getReadyInstance()`, `getInstanceSettingsForDiscovery(UUID)` e métodos privados de carregamento, autorização, validação e resposta ([InstanceSettingsService.java:29-230](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/java/com/groups/chat/groups_chat/service/instance/InstanceSettingsService.java#L29-L230)).

### Limites da análise estática

As relações acima são chamadores/dependências confirmadas por campos, construtores ou invocações presentes no código-fonte. Uma análise estática não demonstra:

- que os beans são criados com sucesso em um processo específico;
- quais URLs externas, banco PostgreSQL ou Redis estão disponíveis em runtime;
- que todos os métodos são alcançados por uma requisição real;
- a ordem completa de componentes externos determinados por configuração ausente.

Essas informações devem ser explicitadas como requisitos de evidência de execução, não inferidas a partir dos nomes das dependências ([pom.xml:39-99](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/pom.xml#L39-L99), [application.properties:1-2](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/resources/application.properties#L1-L2)).

Source: [AuthController.java:40-190](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/java/com/groups/chat/groups_chat/controller/auth/AuthController.java#L40-L190), [SessionService.java:29-249](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/java/com/groups/chat/groups_chat/service/auth/SessionService.java#L29-L249), [AuthenticationService.java:41-318](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/java/com/groups/chat/groups_chat/service/auth/AuthenticationService.java#L41-L318), [BootstrapService.java:31-52](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/java/com/groups/chat/groups_chat/service/bootstrap/BootstrapService.java#L31-L52), [InstanceSettingsService.java:29-230](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/java/com/groups/chat/groups_chat/service/instance/InstanceSettingsService.java#L29-L230)
<!-- END:AUTOGEN groups-chat-api_09_arquitetura-e-componentes_assinaturas-e-relacionamentos -->

---
