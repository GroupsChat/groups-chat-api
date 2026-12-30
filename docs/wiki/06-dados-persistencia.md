<!-- PAGE_ID: groups-chat-api_06_dados-e-persistencia -->
<details>
<summary>📚 Relevant source files</summary>

Os arquivos abaixo foram usados como evidência para esta página:

- [BaseEntity.java:19-37](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/java/com/groups/chat/groups_chat/model/BaseEntity.java#L19-L37)
- [AuthSessionEntity.java:21-72](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/java/com/groups/chat/groups_chat/model/entity/AuthSessionEntity.java#L21-L72)
- [InstanceEntity.java:27-57](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/java/com/groups/chat/groups_chat/model/entity/InstanceEntity.java#L27-L57)
- [InstanceSettingsEntity.java:31-79](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/java/com/groups/chat/groups_chat/model/entity/InstanceSettingsEntity.java#L31-L79)
- [RefreshTokenHistoryEntity.java:23-52](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/java/com/groups/chat/groups_chat/model/entity/RefreshTokenHistoryEntity.java#L23-L52)
- [UserEntity.java:27-72](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/java/com/groups/chat/groups_chat/model/entity/UserEntity.java#L27-L72)
- [InstanceStatus.java:9-14](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/java/com/groups/chat/groups_chat/model/enums/InstanceStatus.java#L9-L14)
- [JoinPolicy.java:9-16](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/java/com/groups/chat/groups_chat/model/enums/JoinPolicy.java#L9-L16)
- [UserRole.java:9-16](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/java/com/groups/chat/groups_chat/model/enums/UserRole.java#L9-L16)
- [UserStatus.java:10-17](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/java/com/groups/chat/groups_chat/model/enums/UserStatus.java#L10-L17)
- [AuthSessionRepository.java:20-72](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/java/com/groups/chat/groups_chat/repository/AuthSessionRepository.java#L20-L72)
- [InstanceRepository.java:16-37](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/java/com/groups/chat/groups_chat/repository/InstanceRepository.java#L16-L37)
- [InstanceSettingsRepository.java:19-36](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/java/com/groups/chat/groups_chat/repository/InstanceSettingsRepository.java#L19-L36)
- [RefreshTokenHistoryRepository.java:15-23](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/java/com/groups/chat/groups_chat/repository/RefreshTokenHistoryRepository.java#L15-L23)
- [UserRepository.java:16-34](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/java/com/groups/chat/groups_chat/repository/UserRepository.java#L16-L34)
- [V1__create_instance_bootstrap.sql:1-21](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/resources/db/migration/V1__create_instance_bootstrap.sql#L1-L21)
- [V2__create_identity_and_session_storage.sql:1-82](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/resources/db/migration/V2__create_identity_and_session_storage.sql#L1-L82)

</details>

# Dados e persistência

> **Páginas relacionadas**: [[Inicialização e bootstrap|02-bootstrap.md]], [[Descoberta e configurações da instância|03-instancia.md]], [[API de autenticação|04-api-autenticacao.md]], [[Fluxos de autenticação e segurança|05-autenticacao-seguranca.md]]

---

<!-- BEGIN:AUTOGEN groups-chat-api_06_dados-e-persistencia_modelo-de-dominio -->
## Modelo de domínio

O modelo JPA persiste a instância e suas configurações, contas, sessões de autenticação e hashes de refresh tokens consumidos. As entidades compartilham um identificador UUID herdado de `BaseEntity`; o esquema relacional e os vínculos efetivamente impostos pelo banco são detalhados na seção de migrações.

### Base e entidades

`BaseEntity` é uma `@MappedSuperclass`, não uma tabela própria: fornece `id` UUID como chave primária, não nula e não atualizável; em `@PrePersist`, gera um UUID temporal quando o identificador ainda não foi fornecido, preservando IDs explícitos ([BaseEntity.java:19-37](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/java/com/groups/chat/groups_chat/model/BaseEntity.java#L19-L37)).

| Tipo / tabela | Campos persistidos (além de `id`) | Particularidades do mapeamento |
|---|---|---|
| `InstanceEntity` / `instances` | `status: InstanceStatus`, `createdAt: LocalDateTime`, `ownerUserId: UUID`, `settings: InstanceSettingsEntity` | `status` é armazenado como texto. `settings` é o lado inverso de uma relação `@OneToOne`, com carregamento lazy; `createdAt` recebe horário UTC em `@PrePersist` se não foi informado. `ownerUserId` é um UUID escalar, não uma associação JPA ([InstanceEntity.java:27-57](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/java/com/groups/chat/groups_chat/model/entity/InstanceEntity.java#L27-L57)). |
| `InstanceSettingsEntity` / `instance_settings` | `name: String`, `description: String`, `icon: String`, `joinPolicy: JoinPolicy`, `version: Long`, `instance: InstanceEntity`, `updatedAt: LocalDateTime` | Sobrescreve a coluna herdada `id` como `instance_id`; `@MapsId` compartilha a chave com a instância. `version` usa `@Version`; o callback inicializa-a em `1` quando nula e define `updatedAt` em UTC antes de inserir ou atualizar ([InstanceSettingsEntity.java:31-79](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/java/com/groups/chat/groups_chat/model/entity/InstanceSettingsEntity.java#L31-L79)). |
| `UserEntity` / `users` | `instanceId: UUID`, `username: String`, `passwordHash: String`, `role: UserRole`, `status: UserStatus`, `createdAt: LocalDateTime` | `username` é único na instância de forma case-sensitive; `role` e `status` são enums persistidos como texto. O instante de criação é preenchido em UTC se ausente. `instanceId` é um UUID escalar no mapeamento Java ([UserEntity.java:27-68](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/java/com/groups/chat/groups_chat/model/entity/UserEntity.java#L27-L68)). |
| `AuthSessionEntity` / `auth_sessions` | `userId: UUID`, `deviceName: String`, `createdAt`, `lastSeenAt`, `expiresAt`, `revokedAt: LocalDateTime`, `accessTokenHash`, `refreshTokenHash: String`, `accessExpiresAt`, `refreshExpiresAt: LocalDateTime` | Nomes de dispositivo podem ter até 100 caracteres; hashes são únicos, obrigatórios e limitados a 64 caracteres. `createdAt` recebe a hora local atual quando ausente, e `lastSeenAt` assume o valor de `createdAt` se não foi informado. `userId` é escalar na entidade ([AuthSessionEntity.java:21-72](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/java/com/groups/chat/groups_chat/model/entity/AuthSessionEntity.java#L21-L72)). |
| `RefreshTokenHistoryEntity` / `auth_refresh_history` | `sessionId: UUID`, `tokenHash: String`, `usedAt: LocalDateTime` | O hash é obrigatório, único e limitado a 64 caracteres; `usedAt` é preenchido em UTC antes da inserção se não foi fornecido. `sessionId` é escalar na entidade ([RefreshTokenHistoryEntity.java:23-52](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/java/com/groups/chat/groups_chat/model/entity/RefreshTokenHistoryEntity.java#L23-L52)). |

As relações JPA explícitas são a associação um-para-um entre instância e configurações, sendo `InstanceSettingsEntity.instance` o lado proprietário e a configuração a usar o mesmo ID da instância; `InstanceEntity.settings` é o lado `mappedBy` ([InstanceEntity.java:44-45](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/java/com/groups/chat/groups_chat/model/entity/InstanceEntity.java#L44-L45), [InstanceSettingsEntity.java:58-61](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/java/com/groups/chat/groups_chat/model/entity/InstanceSettingsEntity.java#L58-L61)). Usuário, sessão, histórico e proprietário são representados por campos UUID simples nas entidades; as chaves estrangeiras correspondentes aparecem nas migrações SQL, não como associações JPA.

```mermaid
classDiagram
    class BaseEntity {
        +UUID id
    }
    class InstanceEntity {
        +InstanceStatus status
        +LocalDateTime createdAt
        +UUID ownerUserId
    }
    class InstanceSettingsEntity {
        +String name
        +String description
        +String icon
        +JoinPolicy joinPolicy
        +Long version
        +LocalDateTime updatedAt
    }
    class UserEntity {
        +UUID instanceId
        +String username
        +String passwordHash
        +UserRole role
        +UserStatus status
        +LocalDateTime createdAt
    }
    class AuthSessionEntity {
        +UUID userId
        +String deviceName
        +LocalDateTime createdAt
        +LocalDateTime lastSeenAt
        +LocalDateTime expiresAt
        +LocalDateTime revokedAt
        +String accessTokenHash
        +LocalDateTime accessExpiresAt
        +String refreshTokenHash
        +LocalDateTime refreshExpiresAt
    }
    class RefreshTokenHistoryEntity {
        +UUID sessionId
        +String tokenHash
        +LocalDateTime usedAt
    }
    class InstanceStatus {
        <<enumeration>>
        UNINITIALIZED
        READY
    }
    class JoinPolicy {
        <<enumeration>>
        PUBLIC
        APPROVAL_REQUIRED
        CLOSED
    }
    class UserRole {
        <<enumeration>>
        MASTER
        ADMIN
        MEMBER
    }
    class UserStatus {
        <<enumeration>>
        ACTIVE
        PENDING
        DISABLED
    }
    BaseEntity <|-- InstanceEntity
    BaseEntity <|-- InstanceSettingsEntity
    BaseEntity <|-- UserEntity
    BaseEntity <|-- AuthSessionEntity
    BaseEntity <|-- RefreshTokenHistoryEntity
    InstanceEntity "1" --> "0..1" InstanceSettingsEntity : settings
    InstanceEntity ..> InstanceStatus : status
    InstanceSettingsEntity ..> JoinPolicy : joinPolicy
    UserEntity ..> UserRole : role
    UserEntity ..> UserStatus : status
```

### Enums e estados de domínio

| Enum | Valores | Significado documentado no domínio |
|---|---|---|
| `InstanceStatus` | `UNINITIALIZED`, `READY` | Representa a instância ainda em provisionamento ou pronta para atender requisições ([InstanceStatus.java:9-14](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/java/com/groups/chat/groups_chat/model/enums/InstanceStatus.java#L9-L14)). |
| `JoinPolicy` | `PUBLIC`, `APPROVAL_REQUIRED`, `CLOSED` | Controla se novos cadastros são ativados imediatamente, aguardam aprovação ou são recusados ([JoinPolicy.java:9-16](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/java/com/groups/chat/groups_chat/model/enums/JoinPolicy.java#L9-L16)). |
| `UserRole` | `MASTER`, `ADMIN`, `MEMBER` | Identifica o papel de autorização da conta; `MASTER` corresponde ao proprietário da instância ([UserRole.java:9-16](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/java/com/groups/chat/groups_chat/model/enums/UserRole.java#L9-L16)). |
| `UserStatus` | `ACTIVE`, `PENDING`, `DISABLED` | Distingue contas ativas, aguardando aprovação ou desabilitadas; somente `ACTIVE` pode autenticar segundo a documentação do enum ([UserStatus.java:10-17](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/java/com/groups/chat/groups_chat/model/enums/UserStatus.java#L10-L17)). |

O enum `InstanceStatus` lista os dois estados, mas não define por si só regras ou transições entre eles. O diagrama abaixo registra apenas o conjunto de estados declarado, sem presumir uma máquina de transições.

```mermaid
stateDiagram-v2
    state "UNINITIALIZED" as UNINITIALIZED
    state "READY" as READY
```

---
Sources: [BaseEntity.java:19-37](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/java/com/groups/chat/groups_chat/model/BaseEntity.java#L19-L37), [InstanceEntity.java:27-57](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/java/com/groups/chat/groups_chat/model/entity/InstanceEntity.java#L27-L57), [InstanceSettingsEntity.java:31-79](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/java/com/groups/chat/groups_chat/model/entity/InstanceSettingsEntity.java#L31-L79), [UserEntity.java:27-72](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/java/com/groups/chat/groups_chat/model/entity/UserEntity.java#L27-L72), [AuthSessionEntity.java:21-72](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/java/com/groups/chat/groups_chat/model/entity/AuthSessionEntity.java#L21-L72), [RefreshTokenHistoryEntity.java:23-52](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/java/com/groups/chat/groups_chat/model/entity/RefreshTokenHistoryEntity.java#L23-L52), [InstanceStatus.java:9-14](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/java/com/groups/chat/groups_chat/model/enums/InstanceStatus.java#L9-L14), [JoinPolicy.java:9-16](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/java/com/groups/chat/groups_chat/model/enums/JoinPolicy.java#L9-L16), [UserRole.java:9-16](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/java/com/groups/chat/groups_chat/model/enums/UserRole.java#L9-L16), [UserStatus.java:10-17](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/java/com/groups/chat/groups_chat/model/enums/UserStatus.java#L10-L17)
<!-- END:AUTOGEN groups-chat-api_06_dados-e-persistencia_modelo-de-dominio -->

---

<!-- BEGIN:AUTOGEN groups-chat-api_06_dados-e-persistencia_repositorios-e-consultas -->
## Repositórios e consultas

As interfaces concretas estendem `JpaRepository` com a entidade e o tipo de chave correspondentes; além das operações CRUD herdadas, expõem consultas derivadas, JPQL ou SQL nativo para os fluxos de instância, configurações, usuários e sessões.

| Repositório | Entidade / chave | Operações específicas |
|---|---|---|
| `InstanceRepository` | `InstanceEntity`, `UUID` | `findBootstrapInstance()` seleciona a instância mais antiga por `created_at` e `id`; `lockBootstrapRow()` executa `SELECT ... FOR UPDATE` na linha `lock_key = 1`, retornando a chave ou `null` se a linha não existir ([InstanceRepository.java:16-37](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/java/com/groups/chat/groups_chat/repository/InstanceRepository.java#L16-L37)). |
| `InstanceSettingsRepository` | `InstanceSettingsEntity`, `UUID` | `findByInstanceId(UUID)` busca configuração pelo ID da instância; `findByInstanceIdForUpdate(UUID)` aplica bloqueio pessimista de escrita à linha de configuração usando JPQL ([InstanceSettingsRepository.java:19-36](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/java/com/groups/chat/groups_chat/repository/InstanceSettingsRepository.java#L19-L36)). |
| `UserRepository` | `UserEntity`, `UUID` | `findByInstanceIdAndUsername(UUID, String)` procura o username case-sensitive dentro de uma instância; `existsByInstanceIdAndUsername(UUID, String)` verifica unicidade; `existsByInstanceIdAndRole(UUID, UserRole)` verifica se existe conta com determinado papel nesse escopo ([UserRepository.java:16-42](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/java/com/groups/chat/groups_chat/repository/UserRepository.java#L16-L42)). |
| `AuthSessionRepository` | `AuthSessionEntity`, `UUID` | Procura por hash do token de acesso; localiza e bloqueia por hash atual de refresh ou por ID para processamento de replay; lista sessões do usuário por criação decrescente ou sem revogação; e busca por ID com verificação de usuário ([AuthSessionRepository.java:20-72](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/java/com/groups/chat/groups_chat/repository/AuthSessionRepository.java#L20-L72)). |
| `RefreshTokenHistoryRepository` | `RefreshTokenHistoryEntity`, `UUID` | `findByTokenHash(String)` encontra o registro de hash consumido e, com ele, o `sessionId` associado ([RefreshTokenHistoryRepository.java:15-23](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/java/com/groups/chat/groups_chat/repository/RefreshTokenHistoryRepository.java#L15-L23)). |

As consultas com `@Lock(PESSIMISTIC_WRITE)` no repositório de sessões serializam operações de refresh/replay segundo os comentários e anotações da interface; a consulta de bootstrap exige transação para manter o bloqueio da linha de coordenação ([AuthSessionRepository.java:35-47](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/java/com/groups/chat/groups_chat/repository/AuthSessionRepository.java#L35-L47), [InstanceRepository.java:27-37](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/java/com/groups/chat/groups_chat/repository/InstanceRepository.java#L27-L37)). O repositório de configurações também bloqueia a linha durante avaliação da política de cadastro, enquanto atualizações usam o controle otimista `@Version` da entidade ([InstanceSettingsRepository.java:28-36](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/java/com/groups/chat/groups_chat/repository/InstanceSettingsRepository.java#L28-L36), [InstanceSettingsEntity.java:54-60](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/java/com/groups/chat/groups_chat/model/entity/InstanceSettingsEntity.java#L54-L60)).

---
Sources: [InstanceRepository.java:16-37](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/java/com/groups/chat/groups_chat/repository/InstanceRepository.java#L16-L37), [InstanceSettingsRepository.java:19-36](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/java/com/groups/chat/groups_chat/repository/InstanceSettingsRepository.java#L19-L36), [UserRepository.java:16-34](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/java/com/groups/chat/groups_chat/repository/UserRepository.java#L16-L34), [AuthSessionRepository.java:20-72](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/java/com/groups/chat/groups_chat/repository/AuthSessionRepository.java#L20-L72), [RefreshTokenHistoryRepository.java:15-23](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/java/com/groups/chat/groups_chat/repository/RefreshTokenHistoryRepository.java#L15-L23)
<!-- END:AUTOGEN groups-chat-api_06_dados-e-persistencia_repositorios-e-consultas -->

---

<!-- BEGIN:AUTOGEN groups-chat-api_06_dados-e-persistencia_migracoes -->
## Migrações

As migrações Flyway evoluem o esquema em ordem: V1 cria a instância e suas configurações; V2 adiciona coordenação de singleton, identidade, sessões e histórico de refresh, além de ajustar o tipo da versão das configurações.

### V1 — instância e configurações

`V1__create_instance_bootstrap.sql` cria `instances` com `id` UUID como chave primária, `status` e `created_at` obrigatórios, e uma constraint que limita `status` a `UNINITIALIZED` ou `READY` ([V1__create_instance_bootstrap.sql:1-7](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/resources/db/migration/V1__create_instance_bootstrap.sql#L1-L7)). `instance_settings` usa `instance_id` simultaneamente como PK e FK para `instances(id)`, com `ON DELETE CASCADE`; nome, descrição, política, versão e timestamp de atualização são obrigatórios, enquanto `icon` é opcional. A constraint `instance_settings_join_policy_check` restringe a política aos três valores suportados ([V1__create_instance_bootstrap.sql:9-21](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/resources/db/migration/V1__create_instance_bootstrap.sql#L9-L21)). Nessa versão inicial, `version` é `VARCHAR(20)`.

### V2 — bootstrap, usuários e sessões

`V2__create_identity_and_session_storage.sql` cria `bootstrap_lock` com `lock_key` como PK e `CHECK (lock_key = 1)`, e insere a única chave de coordenação `1` ([V2__create_identity_and_session_storage.sql:1-6](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/resources/db/migration/V2__create_identity_and_session_storage.sql#L1-L6)). Também adiciona `singleton_key` obrigatório, com padrão `1`, check e unicidade em `instances`, restringindo a tabela a no máximo uma instância; essa restrição é independente do bloqueio explícito sobre a linha de `bootstrap_lock` ([V2__create_identity_and_session_storage.sql:8-11](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/resources/db/migration/V2__create_identity_and_session_storage.sql#L8-L11)).

`users` tem PK `id`; `instance_id` referencia `instances(id)` com exclusão em cascata. A tabela restringe os valores de `role` a `MASTER`, `ADMIN`, `MEMBER` e os de `status` a `ACTIVE`, `PENDING`, `DISABLED`; a constraint composta `users_instance_username_unique` torna único o par `(instance_id, username)` de forma case-sensitive, e `users_instance_id_unique` torna `(instance_id, id)` uma chave candidata. A migração V4 remove `username_canonical` e adiciona `users_username_format_check`. Um índice único parcial `users_one_master_per_instance` permite no máximo um registro `MASTER` por instância ([V2__create_identity_and_session_storage.sql:13-36](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/resources/db/migration/V2__create_identity_and_session_storage.sql#L13-L36)).

`instances.owner_user_id` é opcional; a FK composta `(instances.id, instances.owner_user_id)` referencia `(users.instance_id, users.id)`, assegurando que o proprietário referenciado pertença à própria instância. Uma constraint check exige proprietário quando `status = 'READY'` ([V2__create_identity_and_session_storage.sql:38-45](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/resources/db/migration/V2__create_identity_and_session_storage.sql#L38-L45)).

`auth_sessions` referencia `users(id)` com `ON DELETE CASCADE`; os hashes de acesso e refresh são obrigatórios e únicos, e há índice em `user_id`. `auth_refresh_history` referencia `auth_sessions(id)` também com cascata, mantém `token_hash` obrigatório e único e possui índice em `session_id` ([V2__create_identity_and_session_storage.sql:47-75](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/resources/db/migration/V2__create_identity_and_session_storage.sql#L47-L75)).

Por fim, V2 converte `instance_settings.version` de texto para `BIGINT`: valores que correspondem a dígitos são convertidos; outros recebem `1` ([V2__create_identity_and_session_storage.sql:77-82](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/resources/db/migration/V2__create_identity_and_session_storage.sql#L77-L82)). Esse é o esquema SQL; ele não deve ser confundido com regras de serviço ou com associações JPA, que são limitadas às declaradas nas entidades.

### V3 — tabelas de sessão JDBC do Spring

V3 cria `SPRING_SESSION`, com `PRIMARY_ID` como chave primária e `SESSION_ID` como identificador de sessão, além de índices para `SESSION_ID` (único), `EXPIRY_TIME` e `PRINCIPAL_NAME` ([V3__create_spring_session_tables.sql:1-14](../../src/main/resources/db/migration/V3__create_spring_session_tables.sql#L1-L14)). Também cria `SPRING_SESSION_ATTRIBUTES`, cuja chave primária é composta por `(SESSION_PRIMARY_ID, ATTRIBUTE_NAME)`; sua FK `SPRING_SESSION_ATTRIBUTES_FK` aponta para `SPRING_SESSION(PRIMARY_ID)` e usa `ON DELETE CASCADE` ([V3__create_spring_session_tables.sql:16-23](../../src/main/resources/db/migration/V3__create_spring_session_tables.sql#L16-L23)).

Essas duas tabelas de sessão JDBC são distintas de `auth_sessions`, o armazenamento de sessões da aplicação criado em V2: `auth_sessions` possui `user_id`, hashes de tokens de acesso e refresh e índice por usuário, enquanto V3 declara as tabelas `SPRING_SESSION` e `SPRING_SESSION_ATTRIBUTES` ([V2__create_identity_and_session_storage.sql:47-63](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/resources/db/migration/V2__create_identity_and_session_storage.sql#L47-L63), [V3__create_spring_session_tables.sql:1-23](../../src/main/resources/db/migration/V3__create_spring_session_tables.sql#L1-L23)).

```mermaid
erDiagram
    INSTANCES {
        UUID id PK
        VARCHAR status
        TIMESTAMP created_at
        UUID owner_user_id FK
        SMALLINT singleton_key UK
    }
    INSTANCE_SETTINGS {
        UUID instance_id PK, FK
        VARCHAR name
        VARCHAR description
        VARCHAR icon
        VARCHAR join_policy
        BIGINT version
        TIMESTAMP updated_at
    }
    USERS {
        UUID id PK
        UUID instance_id FK
        VARCHAR username UK
        VARCHAR password_hash
        VARCHAR role
        VARCHAR status
        TIMESTAMP created_at
    }
    AUTH_SESSIONS {
        UUID id PK
        UUID user_id FK
        VARCHAR device_name
        TIMESTAMP created_at
        TIMESTAMP last_seen_at
        TIMESTAMP expires_at
        TIMESTAMP revoked_at
        VARCHAR access_token_hash UK
        TIMESTAMP access_expires_at
        VARCHAR refresh_token_hash UK
        TIMESTAMP refresh_expires_at
    }
    AUTH_REFRESH_HISTORY {
        UUID id PK
        UUID session_id FK
        VARCHAR token_hash UK
        TIMESTAMP used_at
    }
    BOOTSTRAP_LOCK {
        SMALLINT lock_key PK
    }
    SPRING_SESSION {
        CHAR PRIMARY_ID PK
        CHAR SESSION_ID UK
        BIGINT EXPIRY_TIME
        VARCHAR PRINCIPAL_NAME
    }
    SPRING_SESSION_ATTRIBUTES {
        CHAR SESSION_PRIMARY_ID PK
        VARCHAR ATTRIBUTE_NAME PK
        BYTEA ATTRIBUTE_BYTES
    }
    INSTANCES ||--o| INSTANCE_SETTINGS : "FK instance_id"
    INSTANCES ||--o{ USERS : "FK instance_id"
    USERS ||--o{ AUTH_SESSIONS : "FK user_id"
    AUTH_SESSIONS ||--o{ AUTH_REFRESH_HISTORY : "FK session_id"
    USERS ||--o{ INSTANCES : "FK composta owner"
    SPRING_SESSION ||--o{ SPRING_SESSION_ATTRIBUTES : "FK SESSION_PRIMARY_ID"
```

No diagrama, as relações de propriedade e de sessão representam as FKs e cascatas declaradas no SQL; a FK de proprietário é composta `(instances.id, owner_user_id) → (users.instance_id, id)`. `bootstrap_lock` não possui relação com as demais tabelas. As constraints e índices adicionais são: `instances_singleton_key_check`/unicidade de `singleton_key`, `bootstrap_lock_singleton`, checks dos enums de status/política/papel, unicidade de usuário canônico por instância, índice parcial para MASTER único e índices por usuário e sessão ([V1__create_instance_bootstrap.sql:5-20](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/resources/db/migration/V1__create_instance_bootstrap.sql#L5-L20), [V2__create_identity_and_session_storage.sql:1-75](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/resources/db/migration/V2__create_identity_and_session_storage.sql#L1-L75)).

---
Sources: [V1__create_instance_bootstrap.sql:1-21](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/resources/db/migration/V1__create_instance_bootstrap.sql#L1-L21), [V2__create_identity_and_session_storage.sql:1-82](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/resources/db/migration/V2__create_identity_and_session_storage.sql#L1-L82), [V3__create_spring_session_tables.sql:1-23](../../src/main/resources/db/migration/V3__create_spring_session_tables.sql#L1-L23)
<!-- END:AUTOGEN groups-chat-api_06_dados-e-persistencia_migracoes -->

---
