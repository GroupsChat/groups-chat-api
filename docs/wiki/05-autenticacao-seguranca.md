<!-- PAGE_ID: groups-chat-api_05_fluxos-autenticacao-seguranca -->
<details>
<summary>📚 Relevant source files</summary>

The following files were used as context for generating this wiki page:

- [PasswordEncodingConfiguration.java:1-23](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/java/com/groups/chat/groups_chat/config/PasswordEncodingConfiguration.java#L1-L23)
- [SecurityConfiguration.java:34-99](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/java/com/groups/chat/groups_chat/config/SecurityConfiguration.java#L34-L99)
- [AuthenticatedUser.java:7-30](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/java/com/groups/chat/groups_chat/security/AuthenticatedUser.java#L7-L30)
- [TokenAuthenticationFilter.java:17-66](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/java/com/groups/chat/groups_chat/security/TokenAuthenticationFilter.java#L17-L66)
- [AuthenticationService.java:32-318](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/java/com/groups/chat/groups_chat/service/auth/AuthenticationService.java#L32-L318)
- [DummyPasswordHash.java:6-34](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/java/com/groups/chat/groups_chat/service/auth/DummyPasswordHash.java#L6-L34)
- [LoginAttemptLimiter.java:9-122](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/java/com/groups/chat/groups_chat/service/auth/LoginAttemptLimiter.java#L9-L122)
- [RefreshOutcome.java:3-42](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/java/com/groups/chat/groups_chat/service/auth/RefreshOutcome.java#L3-L42)
- [SessionService.java:20-250](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/java/com/groups/chat/groups_chat/service/auth/SessionService.java#L20-L250)
- [SessionTokens.java:5-18](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/java/com/groups/chat/groups_chat/service/auth/SessionTokens.java#L5-L18)
- [TokenService.java:10-48](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/java/com/groups/chat/groups_chat/service/auth/TokenService.java#L10-L48)
- [Username.java:6-16](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/java/com/groups/chat/groups_chat/model/valueobject/Username.java#L6-L16)

</details>

# Fluxos de autenticação e segurança

> **Related Pages**: [[API de autenticação|04-api-autenticacao.md]], [[Dados e persistência|06-dados-persistencia.md]]

---

<!-- BEGIN:AUTOGEN groups-chat-api_05_fluxos-autenticacao-seguranca_identidade-e-cadastro -->
## Identidade e cadastro

O cadastro valida o endereço de origem com o limitador, valida o username pelo value object `Username` e aplica a política vigente da instância antes de persistir a conta. O nome deve ter entre 3 e 32 caracteres ASCII, apenas letras e dígitos, e a grafia original é preservada ([Username.java:6-16](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/java/com/groups/chat/groups_chat/model/valueobject/Username.java#L6-L16)). Username duplicado na mesma instância retorna `409 USERNAME_TAKEN`.

A senha precisa conter entre 15 e 1024 pontos de código Unicode, é encodada pelo `PasswordEncoder` antes da persistência e nunca é comparada em texto claro ([AuthenticationService.java:252-265](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/java/com/groups/chat/groups_chat/service/auth/AuthenticationService.java#L252-L265), [PasswordEncodingConfiguration.java:18-22](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/java/com/groups/chat/groups_chat/config/PasswordEncodingConfiguration.java#L18-L22)). O serviço usa `Pbkdf2PasswordEncoder.defaultsForSpringSecurity_v5_8()` como estratégia de hash ([PasswordEncodingConfiguration.java:18-22](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/java/com/groups/chat/groups_chat/config/PasswordEncodingConfiguration.java#L18-L22)).

O cadastro cria uma conta `MEMBER`, com status `ACTIVE` para uma política pública ou `PENDING` para aprovação, enquanto `CLOSED` rejeita o registro. O fluxo bloqueia a configuração da instância durante a decisão e não cria sessão para conta pendente ([AuthenticationService.java:66-91](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/java/com/groups/chat/groups_chat/service/auth/AuthenticationService.java#L66-L91)).

No login, o lookup usa o username case-sensitive e permanece limitado à instância pronta. Quando o username não existe, o sistema verifica a senha contra um hash dummy pré-calculado; para contas existentes, usa o hash persistido. A falha padronizada é `INVALID_CREDENTIALS`, com o mesmo texto para usuário desconhecido ou senha incorreta ([AuthenticationService.java:108-139](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/java/com/groups/chat/groups_chat/service/auth/AuthenticationService.java#L108-L139), [DummyPasswordHash.java:6-32](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/java/com/groups/chat/groups_chat/service/auth/DummyPasswordHash.java#L6-L32), [AuthenticationService.java:240-250](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/java/com/groups/chat/groups_chat/service/auth/AuthenticationService.java#L240-L250)). Contas `PENDING` e `DISABLED` são rejeitadas antes da emissão de sessão ([AuthenticationService.java:129-139](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/java/com/groups/chat/groups_chat/service/auth/AuthenticationService.java#L129-L139)).

```mermaid
sequenceDiagram
    participant C as Cliente
    participant A as AuthenticationService
    participant I as Instancia
    participant U as Usuario

    C->>A: Cadastro ou login
    A->>I: Verificar readiness e politica
    I-->>A: Estado da instancia
    A->>U: Validar username e verificar credencial
    U-->>A: Conta e status
    A-->>C: Resultado ou sessao criada
```

Sources: [Username.java:6-16](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/java/com/groups/chat/groups_chat/model/valueobject/Username.java#L6-L16), [AuthenticationService.java:66-139](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/java/com/groups/chat/groups_chat/service/auth/AuthenticationService.java#L66-L139), [AuthenticationService.java:240-265](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/java/com/groups/chat/groups_chat/service/auth/AuthenticationService.java#L240-L265), [PasswordEncodingConfiguration.java:18-22](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/java/com/groups/chat/groups_chat/config/PasswordEncodingConfiguration.java#L18-L22), [DummyPasswordHash.java:6-32](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/java/com/groups/chat/groups_chat/service/auth/DummyPasswordHash.java#L6-L32)
<!-- END:AUTOGEN groups-chat-api_05_fluxos-autenticacao-seguranca_identidade-e-cadastro -->

---

<!-- BEGIN:AUTOGEN groups-chat-api_05_fluxos-autenticacao-seguranca_sessoes-e-tokens -->
## Sessões e tokens

Uma sessão persiste o identificador do usuário, o nome do dispositivo, datas de criação e atividade, prazo absoluto e hashes dos tokens. Os valores brutos são gerados apenas para entrega ao cliente: o access token dura 900 segundos, o refresh token é opaco e o registro não salva os valores em texto claro ([SessionService.java:20-61](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/java/com/groups/chat/groups_chat/service/auth/SessionService.java#L20-L61), [SessionTokens.java:5-18](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/java/com/groups/chat/groups_chat/service/auth/SessionTokens.java#L5-L18), [TokenService.java:17-48](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/java/com/groups/chat/groups_chat/service/auth/TokenService.java#L17-L48)). Cada credencial é formada por 48 bytes aleatórios de `SecureRandom`, codificados em Base64 URL sem padding ([TokenService.java:18-29](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/java/com/groups/chat/groups_chat/service/auth/TokenService.java#L18-L29)). Antes da persistência, os tokens são representados pelo digest SHA-256 codificado em Base64 URL ([TokenService.java:32-47](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/java/com/groups/chat/groups_chat/service/auth/TokenService.java#L32-L47)).

A validação do access token procura o hash persistido e somente aceita uma sessão não revogada, dentro do prazo absoluto e com atividade nos últimos 30 dias; uma autenticação válida atualiza `lastSeenAt` ([SessionService.java:64-100](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/java/com/groups/chat/groups_chat/service/auth/SessionService.java#L64-L100), [SessionService.java:197-210](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/java/com/groups/chat/groups_chat/service/auth/SessionService.java#L197-L210)).

O refresh usa bloqueio pessimista da sessão, registra o hash apresentado no histórico e substitui atomicamente os dois hashes e as datas de acesso e refresh. O novo refresh recebe o prazo absoluto da sessão e o novo access dura 900 segundos ([SessionService.java:102-162](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/java/com/groups/chat/groups_chat/service/auth/SessionService.java#L102-L162)). Reutilização de um refresh já registrado no histórico revoga a sessão associada e retorna `SESSION_REVOKED`; um hash totalmente desconhecido retorna `SESSION_EXPIRED` ([SessionService.java:112-133](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/java/com/groups/chat/groups_chat/service/auth/SessionService.java#L112-L133)). Sessões podem ser revogadas individualmente ou todas as sessões ativas de um usuário ([SessionService.java:165-195](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/java/com/groups/chat/groups_chat/service/auth/SessionService.java#L165-L195)). O resultado tipado distingue sucesso de falha por `tokens` ou `failureCode` ([RefreshOutcome.java:3-42](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/java/com/groups/chat/groups_chat/service/auth/RefreshOutcome.java#L3-L42)).

```mermaid
sequenceDiagram
    participant C as Cliente
    participant S as SessionService
    participant R as HistoricoRefresh

    C->>S: Apresentar refresh token
    S->>S: Buscar hash com bloqueio
    alt Token atual
        S->>R: Registrar hash consumido
        R-->>S: Registro salvo
        S-->>C: Novos access e refresh
    else Token em historico
        S->>S: Revogar sessao
        S-->>C: SESSION_REVOKED
    else Token desconhecido
        S-->>C: SESSION_EXPIRED
    end
```

```mermaid
stateDiagram-v2
    [*] --> Ativa
    Ativa --> Rotacionada : refresh valido
    Rotacionada --> Ativa : novos tokens
    Ativa --> Revogada : logout ou replay
    Ativa --> Expirada : limite absoluto ou inatividade
    Revogada --> [*]
    Expirada --> [*]
```

Sources: [SessionService.java:20-61](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/java/com/groups/chat/groups_chat/service/auth/SessionService.java#L20-L61), [SessionService.java:102-210](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/java/com/groups/chat/groups_chat/service/auth/SessionService.java#L102-L210), [TokenService.java:17-48](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/java/com/groups/chat/groups_chat/service/auth/TokenService.java#L17-L48), [RefreshOutcome.java:3-42](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/java/com/groups/chat/groups_chat/service/auth/RefreshOutcome.java#L3-L42)
<!-- END:AUTOGEN groups-chat-api_05_fluxos-autenticacao-seguranca_sessoes-e-tokens -->

---

<!-- BEGIN:AUTOGEN groups-chat-api_05_fluxos-autenticacao-seguranca_requisicao-autenticada -->
## Requisição autenticada

A cadeia HTTP desativa CSRF, usa `SessionCreationPolicy.STATELESS` e deixa públicos apenas `POST /auth/register`, `POST /auth/login`, `POST /auth/refresh` e `GET /instance/info`; qualquer outra requisição exige autenticação ([SecurityConfiguration.java:52-75](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/java/com/groups/chat/groups_chat/config/SecurityConfiguration.java#L52-L75)). O registro do filtro como servlet é desativado para evitar processamento duplicado: o filtro é instalado explicitamente antes de `UsernamePasswordAuthenticationFilter` ([SecurityConfiguration.java:34-40](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/java/com/groups/chat/groups_chat/config/SecurityConfiguration.java#L34-L40), [SecurityConfiguration.java:75-76](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/java/com/groups/chat/groups_chat/config/SecurityConfiguration.java#L75-L76)).

`TokenAuthenticationFilter` executa uma vez por requisição. Quando o header `Authorization` começa com Bearer (mantendo a implementação exata do projeto), extrai o valor e chama `authenticateAccessToken`; apenas o principal presente no resultado é colocado no `SecurityContextHolder` ([TokenAuthenticationFilter.java:47-64](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/java/com/groups/chat/groups_chat/security/TokenAuthenticationFilter.java#L47-L64)). O filtro valida o hash contra a sessão e exige sessão ativa e usuário ativo, atualizando a atividade da sessão ([SessionService.java:64-100](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/java/com/groups/chat/groups_chat/service/auth/SessionService.java#L64-L100)).

O principal `AuthenticatedUser` contém apenas UUID do usuário, username, role e ID da sessão; o nome usado pelo Spring é o username ([AuthenticatedUser.java:7-30](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/java/com/groups/chat/groups_chat/security/AuthenticatedUser.java#L7-L30)). O filtro cria uma autoridade `ROLE_<role>` a partir desse principal ([TokenAuthenticationFilter.java:51-62](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/java/com/groups/chat/groups_chat/security/TokenAuthenticationFilter.java#L51-L62)). Não há autorização baseada em método expressa nesta configuração; a proteção observada é a regra HTTP de todos os demais endpoints exigirem autenticação ([SecurityConfiguration.java:57-64](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/java/com/groups/chat/groups_chat/config/SecurityConfiguration.java#L57-L64)).

Falhas da cadeia são respostas JSON Problem Details: ausência de autenticação resulta em `401 UNAUTHORIZED` e autorização negada em `403 FORBIDDEN` ([SecurityConfiguration.java:65-97](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/java/com/groups/chat/groups_chat/config/SecurityConfiguration.java#L65-L97)). Operações de sessão confirmam propriedade da conta antes de revogar uma sessão; a consulta de perfil verifica novamente o status ativo da conta ([AuthenticationService.java:178-215](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/java/com/groups/chat/groups_chat/service/auth/AuthenticationService.java#L178-L215)).

```mermaid
sequenceDiagram
    participant C as Cliente
    participant F as TokenAuthenticationFilter
    participant S as SessionService
    participant SEC as SecurityContext

    C->>F: Authorization Bearer
    F->>S: authenticateAccessToken
    S-->>F: AuthenticatedUser ou vazio
    alt Usuario autenticado
        F->>SEC: Instalar principal e role
        SEC-->>C: Continuar requisicao
    else Sem autenticacao valida
        SEC-->>C: Cadeia aplica 401 ou rotas publicas
    end
```

```mermaid
graph TD
    A["Requisicao HTTP"] --> B{"Rota publica?"}
    B -->|"Sim"| C["Permitir cadastro login refresh ou descoberta"]
    B -->|"Nao"| D{"Bearer valido?"}
    D -->|"Sim"| E["Instalar principal e autoridade"]
    D -->|"Nao"| F["401 Unauthorized"]
    E --> G{"Requisicao permitida?"}
    G -->|"Sim"| H["Executar endpoint"]
    G -->|"Nao"| I["403 Forbidden"]
```

Sources: [SecurityConfiguration.java:34-97](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/java/com/groups/chat/groups_chat/config/SecurityConfiguration.java#L34-L97), [TokenAuthenticationFilter.java:17-66](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/java/com/groups/chat/groups_chat/security/TokenAuthenticationFilter.java#L17-L66), [AuthenticatedUser.java:7-30](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/java/com/groups/chat/groups_chat/security/AuthenticatedUser.java#L7-L30), [SessionService.java:64-100](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/java/com/groups/chat/groups_chat/service/auth/SessionService.java#L64-L100), [AuthenticationService.java:178-215](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/java/com/groups/chat/groups_chat/service/auth/AuthenticationService.java#L178-L215)
<!-- END:AUTOGEN groups-chat-api_05_fluxos-autenticacao-seguranca_requisicao-autenticada -->

---

<!-- BEGIN:AUTOGEN groups-chat-api_05_fluxos-autenticacao-seguranca_limitacao-de-tentativas -->
## Limitação de tentativas

O `LoginAttemptLimiter` mantém contadores em memória separados por operação e endereço remoto. Os limites são fixos em uma janela de 15 minutos: login permite 20 tentativas, cadastro 10 e refresh 30; o mapa aceita até 10.000 endereços rastreados ([LoginAttemptLimiter.java:9-23](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/java/com/groups/chat/groups_chat/service/auth/LoginAttemptLimiter.java#L9-L23), [LoginAttemptLimiter.java:31-53](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/java/com/groups/chat/groups_chat/service/auth/LoginAttemptLimiter.java#L31-L53)).

| Operação | Limite | Chave de contagem | Efeito |
|---|---:|---|---|
| Login | 20/15 min ([LoginAttemptLimiter.java:18-22](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/java/com/groups/chat/groups_chat/service/auth/LoginAttemptLimiter.java#L18-L22), [LoginAttemptLimiter.java:31-33](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/java/com/groups/chat/groups_chat/service/auth/LoginAttemptLimiter.java#L31-L33)) | `login:<endereço remoto>` ([LoginAttemptLimiter.java:102-103](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/java/com/groups/chat/groups_chat/service/auth/LoginAttemptLimiter.java#L102-L103)) | Login bem-sucedido limpa apenas a janela de login ([LoginAttemptLimiter.java:55-64](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/java/com/groups/chat/groups_chat/service/auth/LoginAttemptLimiter.java#L55-L64), [AuthenticationService.java:137-139](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/java/com/groups/chat/groups_chat/service/auth/AuthenticationService.java#L137-L139)) |
| Cadastro | 10/15 min ([LoginAttemptLimiter.java:18-22](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/java/com/groups/chat/groups_chat/service/auth/LoginAttemptLimiter.java#L18-L22), [LoginAttemptLimiter.java:41-43](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/java/com/groups/chat/groups_chat/service/auth/LoginAttemptLimiter.java#L41-L43)) | `registration:<endereço remoto>` ([LoginAttemptLimiter.java:102-103](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/java/com/groups/chat/groups_chat/service/auth/LoginAttemptLimiter.java#L102-L103)) | Cadastro retorna `429 RATE_LIMITED` ([AuthenticationService.java:66-71](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/java/com/groups/chat/groups_chat/service/auth/AuthenticationService.java#L66-L71)) |
| Refresh | 30/15 min ([LoginAttemptLimiter.java:18-22](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/java/com/groups/chat/groups_chat/service/auth/LoginAttemptLimiter.java#L18-L22), [LoginAttemptLimiter.java:51-53](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/java/com/groups/chat/groups_chat/service/auth/LoginAttemptLimiter.java#L51-L53)) | `refresh:<endereço remoto>` ([LoginAttemptLimiter.java:102-103](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/java/com/groups/chat/groups_chat/service/auth/LoginAttemptLimiter.java#L102-L103)) | Contador não é alterado por login bem-sucedido ([LoginAttemptLimiter.java:55-64](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/java/com/groups/chat/groups_chat/service/auth/LoginAttemptLimiter.java#L55-L64)) |

Janelas vencidas são removidas ao limpar entradas ou quando o mapa precisa abrir espaço; se os 10.000 endereços ainda estiverem ocupados após essa limpeza, novos endereços são negados ([LoginAttemptLimiter.java:74-113](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/java/com/groups/chat/groups_chat/service/auth/LoginAttemptLimiter.java#L74-L113)). O estado é process-local e `synchronized`; o código não implementa coordenação distribuída entre processos ([LoginAttemptLimiter.java:9-23](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/java/com/groups/chat/groups_chat/service/auth/LoginAttemptLimiter.java#L9-L23), [LoginAttemptLimiter.java:31-32](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/java/com/groups/chat/groups_chat/service/auth/LoginAttemptLimiter.java#L31-L32)).

Sources: [LoginAttemptLimiter.java:9-122](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/java/com/groups/chat/groups_chat/service/auth/LoginAttemptLimiter.java#L9-L122), [AuthenticationService.java:66-71](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/java/com/groups/chat/groups_chat/service/auth/AuthenticationService.java#L66-L71), [AuthenticationService.java:137-139](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/java/com/groups/chat/groups_chat/service/auth/AuthenticationService.java#L137-L139)
<!-- END:AUTOGEN groups-chat-api_05_fluxos-autenticacao-seguranca_limitacao-de-tentativas -->

---
