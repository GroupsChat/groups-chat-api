<!-- PAGE_ID: groups-chat-api_04_api-autenticacao -->
<details>
<summary>📚 Relevant source files</summary>

The following files were used as context for generating this wiki page:

- [AuthController.java:38-40](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/java/com/groups/chat/groups_chat/controller/auth/AuthController.java#L38-L40)
- [AuthController.java:66-121](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/java/com/groups/chat/groups_chat/controller/auth/AuthController.java#L66-L121)
- [AuthController.java:130-193](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/java/com/groups/chat/groups_chat/controller/auth/AuthController.java#L130-L193)
- [RegisterRequest.java:16-18](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/java/com/groups/chat/groups_chat/dto/auth/RegisterRequest.java#L16-L18)
- [RegisterResponse.java:3-11](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/java/com/groups/chat/groups_chat/dto/auth/RegisterResponse.java#L3-L11)
- [LoginRequest.java:17-20](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/java/com/groups/chat/groups_chat/dto/auth/LoginRequest.java#L17-L20)
- [LoginResponse.java:3-12](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/java/com/groups/chat/groups_chat/dto/auth/LoginResponse.java#L3-L12)
- [RefreshRequest.java:14](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/java/com/groups/chat/groups_chat/dto/auth/RefreshRequest.java#L14)
- [RefreshResponse.java:3-11](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/java/com/groups/chat/groups_chat/dto/auth/RefreshResponse.java#L3-L11)
- [SessionResponse.java:16-18](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/java/com/groups/chat/groups_chat/dto/auth/SessionResponse.java#L16-L18)
- [UserResponse.java:22-28](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/java/com/groups/chat/groups_chat/dto/auth/UserResponse.java#L22-L28)
- [AuthSessionsResponse.java:12](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/java/com/groups/chat/groups_chat/dto/auth/AuthSessionsResponse.java#L12)
- [AuthSessionResponse.java:20-27](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/java/com/groups/chat/groups_chat/dto/auth/AuthSessionResponse.java#L20-L27)
- [AuthenticationService.java:67-91](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/java/com/groups/chat/groups_chat/service/auth/AuthenticationService.java#L67-L91)
- [AuthenticationService.java:109-140](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/java/com/groups/chat/groups_chat/service/auth/AuthenticationService.java#L109-L140)
- [AuthenticationService.java:142-166](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/java/com/groups/chat/groups_chat/service/auth/AuthenticationService.java#L142-L166)
- [AuthenticationService.java:189-216](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/java/com/groups/chat/groups_chat/service/auth/AuthenticationService.java#L189-L216)
- [AuthenticationService.java:224-288](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/java/com/groups/chat/groups_chat/service/auth/AuthenticationService.java#L224-L288)
- [LoginAttemptLimiter.java:17-22](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/java/com/groups/chat/groups_chat/service/auth/LoginAttemptLimiter.java#L17-L22)
- [LoginAttemptLimiter.java:31-53](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/java/com/groups/chat/groups_chat/service/auth/LoginAttemptLimiter.java#L31-L53)
- [LoginAttemptLimiter.java:74-93](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/java/com/groups/chat/groups_chat/service/auth/LoginAttemptLimiter.java#L74-L93)
- [SessionService.java:112-162](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/java/com/groups/chat/groups_chat/service/auth/SessionService.java#L112-L162)
- [SessionService.java:173-211](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/java/com/groups/chat/groups_chat/service/auth/SessionService.java#L173-L211)
- [ApiException.java:12-45](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/java/com/groups/chat/groups_chat/exception/ApiException.java#L12-L45)
- [ApiExceptionHandler.java:20-70](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/java/com/groups/chat/groups_chat/controller/advice/ApiExceptionHandler.java#L20-L70)
- [SecurityConfiguration.java:57-98](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/java/com/groups/chat/groups_chat/config/SecurityConfiguration.java#L57-L98)
- [TokenAuthenticationFilter.java:47-65](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/java/com/groups/chat/groups_chat/security/TokenAuthenticationFilter.java#L47-L65)

</details>

# API de autenticação

---

<!-- BEGIN:AUTOGEN groups-chat-api_04_api-autenticacao_cadastro-e-login -->
## Cadastro e login

As rotas públicas de cadastro e login ficam sob `/auth`. O cadastro cria uma conta `MEMBER` sem abrir sessão; o login de uma conta ativa retorna o perfil público e as credenciais de uma nova sessão ([AuthController.java:38-40](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/java/com/groups/chat/groups_chat/controller/auth/AuthController.java#L38-L40), [AuthController.java:56-91](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/java/com/groups/chat/groups_chat/controller/auth/AuthController.java#L56-L91)).

| Método e caminho | Requisição | Resposta de sucesso |
|---|---|---|
| `POST /auth/register` | JSON `{"username": "...", "password": "..."}` ([RegisterRequest.java:16-18](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/java/com/groups/chat/groups_chat/dto/auth/RegisterRequest.java#L16-L18)) | `201 Created` se ativa ou `202 Accepted` se pendente de aprovação; corpo `{"user": {...}}`, sem credenciais de sessão ([AuthController.java:66-75](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/java/com/groups/chat/groups_chat/controller/auth/AuthController.java#L66-L75), [RegisterResponse.java:3-11](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/java/com/groups/chat/groups_chat/dto/auth/RegisterResponse.java#L3-L11)) |
| `POST /auth/login` | JSON `{"username": "...", "password": "...", "deviceName": "..."}`; `deviceName` é opcional ([LoginRequest.java:17-20](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/java/com/groups/chat/groups_chat/dto/auth/LoginRequest.java#L17-L20)) | `200 OK`; corpo `{"user": {...}, "session": {"id", "accessToken", "refreshToken", "accessExpiresIn"}}` ([AuthController.java:85-91](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/java/com/groups/chat/groups_chat/controller/auth/AuthController.java#L85-L91), [LoginResponse.java:3-12](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/java/com/groups/chat/groups_chat/dto/auth/LoginResponse.java#L3-L12), [SessionResponse.java:16-18](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/java/com/groups/chat/groups_chat/dto/auth/SessionResponse.java#L16-L18)) |

O objeto `user` expõe `id`, `username`, `role`, `status` e `createdAt`; a data é serializada no padrão `yyyy-MM-dd'T'HH:mm:ss'Z'` ([UserResponse.java:22-28](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/java/com/groups/chat/groups_chat/dto/auth/UserResponse.java#L22-L28)). O cadastro aplica a política vigente da instância: política fechada resulta em `403 REGISTRATION_CLOSED`; a política pública cria conta ativa e a política que exige aprovação cria conta `PENDING` ([AuthenticationService.java:74-91](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/java/com/groups/chat/groups_chat/service/auth/AuthenticationService.java#L74-L91)). Para ambos os endpoints, a indisponibilidade da instância pronta produz `503 INSTANCE_UNAVAILABLE` ([AuthenticationService.java:224-237](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/java/com/groups/chat/groups_chat/service/auth/AuthenticationService.java#L224-L237)).

As restrições de entrada são:

- `username`: obrigatório e não branco, entre 3 e 32 caracteres, tanto no cadastro quanto no login; ([RegisterRequest.java:16-18](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/java/com/groups/chat/groups_chat/dto/auth/RegisterRequest.java#L16-L18), [LoginRequest.java:17-20](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/java/com/groups/chat/groups_chat/dto/auth/LoginRequest.java#L17-L20))
- `password`: obrigatório e não branco, no máximo 1.024 caracteres nos DTOs; adicionalmente, o cadastro exige de 15 a 1.024 pontos de código Unicode; ([RegisterRequest.java:16-18](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/java/com/groups/chat/groups_chat/dto/auth/RegisterRequest.java#L16-L18), [LoginRequest.java:17-20](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/java/com/groups/chat/groups_chat/dto/auth/LoginRequest.java#L17-L20), [AuthenticationService.java:258-266](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/java/com/groups/chat/groups_chat/service/auth/AuthenticationService.java#L258-L266))
- `deviceName`: opcional, até 100 caracteres; no login, espaços externos são removidos e caracteres de controle resultam em `400 VALIDATION_ERROR`. ([LoginRequest.java:17-20](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/java/com/groups/chat/groups_chat/dto/auth/LoginRequest.java#L17-L20), [AuthenticationService.java:278-288](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/java/com/groups/chat/groups_chat/service/auth/AuthenticationService.java#L278-L288))

O cadastro limita tentativas por endereço remoto; o login também limita tentativas e limpa o contador do endereço após autenticação bem-sucedida. O limite é 10 tentativas de cadastro ou 20 de login por janela de 15 minutos; excedê-lo resulta em `429 RATE_LIMITED` ([AuthenticationService.java:67-71](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/java/com/groups/chat/groups_chat/service/auth/AuthenticationService.java#L67-L71), [AuthenticationService.java:109-139](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/java/com/groups/chat/groups_chat/service/auth/AuthenticationService.java#L109-L139), [LoginAttemptLimiter.java:17-22](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/java/com/groups/chat/groups_chat/service/auth/LoginAttemptLimiter.java#L17-L22), [LoginAttemptLimiter.java:31-53](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/java/com/groups/chat/groups_chat/service/auth/LoginAttemptLimiter.java#L31-L53)).

No login, nome de usuário desconhecido e senha incorreta retornam o mesmo `401 INVALID_CREDENTIALS`; contas pendentes e desabilitadas retornam, respectivamente, `403 ACCOUNT_PENDING_APPROVAL` e `403 ACCOUNT_DISABLED` ([AuthenticationService.java:116-139](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/java/com/groups/chat/groups_chat/service/auth/AuthenticationService.java#L116-L139), [AuthenticationService.java:240-250](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/java/com/groups/chat/groups_chat/service/auth/AuthenticationService.java#L240-L250)).

```mermaid
sequenceDiagram
    participant C as Cliente
    participant A as API
    participant S as Serviço de autenticação
    C->>A: POST /auth/register ou /auth/login
    A->>A: Validar corpo e obter endereço remoto
    A->>S: Cadastrar ou autenticar
    alt Cadastro aceito
        S-->>A: Perfil público e status da conta
        A-->>C: 201 ou 202 com user
    else Login válido
        S-->>A: Perfil e nova sessão
        A-->>C: 200 com user e session
    else Operação recusada
        S-->>A: ApiException
        A-->>C: Problem Details com status e código
    end
```

Sources: [AuthController.java:38-40](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/java/com/groups/chat/groups_chat/controller/auth/AuthController.java#L38-L40), [AuthController.java:66-91](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/java/com/groups/chat/groups_chat/controller/auth/AuthController.java#L66-L91), [RegisterRequest.java:16-18](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/java/com/groups/chat/groups_chat/dto/auth/RegisterRequest.java#L16-L18), [LoginRequest.java:17-20](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/java/com/groups/chat/groups_chat/dto/auth/LoginRequest.java#L17-L20), [AuthenticationService.java:67-91](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/java/com/groups/chat/groups_chat/service/auth/AuthenticationService.java#L67-L91), [AuthenticationService.java:109-140](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/java/com/groups/chat/groups_chat/service/auth/AuthenticationService.java#L109-L140)
<!-- END:AUTOGEN groups-chat-api_04_api-autenticacao_cadastro-e-login -->

---

<!-- BEGIN:AUTOGEN groups-chat-api_04_api-autenticacao_tokens-e-encerramento -->
## Renovação e encerramento

`POST /auth/refresh` é público e troca um refresh token válido por novos tokens. `POST /auth/logout` e `POST /auth/logout-all` exigem uma sessão autenticada e respondem sem corpo com `204 No Content` ([AuthController.java:103-133](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/java/com/groups/chat/groups_chat/controller/auth/AuthController.java#L103-L133), [AuthController.java:172-181](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/java/com/groups/chat/groups_chat/controller/auth/AuthController.java#L172-L181)).

| Método e caminho | Requisição | Resposta de sucesso | Erros da operação |
|---|---|---|---|
| `POST /auth/refresh` | JSON `{"refreshToken": "..."}`; obrigatório, não branco, máximo de 256 caracteres ([RefreshRequest.java:14](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/java/com/groups/chat/groups_chat/dto/auth/RefreshRequest.java#L14)) | `200 OK`, corpo `{"session": {"id", "accessToken", "refreshToken", "accessExpiresIn"}}` ([AuthController.java:103-121](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/java/com/groups/chat/groups_chat/controller/auth/AuthController.java#L103-L121), [RefreshResponse.java:3-11](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/java/com/groups/chat/groups_chat/dto/auth/RefreshResponse.java#L3-L11), [SessionResponse.java:16-18](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/java/com/groups/chat/groups_chat/dto/auth/SessionResponse.java#L16-L18)) | `429 RATE_LIMITED`; `401 SESSION_EXPIRED` para token desconhecido; `401 SESSION_REVOKED` para replay ou sessão expirada/revogada/inativa ([AuthController.java:107-120](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/java/com/groups/chat/groups_chat/controller/auth/AuthController.java#L107-L120), [SessionService.java:112-146](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/java/com/groups/chat/groups_chat/service/auth/SessionService.java#L112-L146)) |
| `POST /auth/logout` | Sem corpo; usa a sessão do principal autenticado ([AuthController.java:124-133](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/java/com/groups/chat/groups_chat/controller/auth/AuthController.java#L124-L133)) | `204 No Content` ([AuthController.java:130-133](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/java/com/groups/chat/groups_chat/controller/auth/AuthController.java#L130-L133)) | Sem bearer válido, a cadeia de segurança responde `401`; a revogação de ID inexistente é inofensiva ([SecurityConfiguration.java:65-75](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/java/com/groups/chat/groups_chat/config/SecurityConfiguration.java#L65-L75), [SessionService.java:165-182](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/java/com/groups/chat/groups_chat/service/auth/SessionService.java#L165-L182)) |
| `POST /auth/logout-all` | Sem corpo; usa o ID do usuário autenticado ([AuthController.java:172-181](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/java/com/groups/chat/groups_chat/controller/auth/AuthController.java#L172-L181)) | `204 No Content` ([AuthController.java:178-181](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/java/com/groups/chat/groups_chat/controller/auth/AuthController.java#L178-L181)) | Sem bearer válido, a cadeia de segurança responde `401`; a operação revoga as sessões do usuário ([SecurityConfiguration.java:65-75](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/java/com/groups/chat/groups_chat/config/SecurityConfiguration.java#L65-L75), [SessionService.java:184-195](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/java/com/groups/chat/groups_chat/service/auth/SessionService.java#L184-L195)) |

O limite de refresh é de 30 tentativas por endereço remoto em 15 minutos. Os tokens de refresh são rotacionados: uma troca válida consome o token apresentado e persiste os hashes dos novos tokens; se um token já consumido for reapresentado, a sessão associada é revogada e o controlador retorna `SESSION_REVOKED` ([LoginAttemptLimiter.java:17-22](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/java/com/groups/chat/groups_chat/service/auth/LoginAttemptLimiter.java#L17-L22), [LoginAttemptLimiter.java:45-53](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/java/com/groups/chat/groups_chat/service/auth/LoginAttemptLimiter.java#L45-L53), [SessionService.java:112-162](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/java/com/groups/chat/groups_chat/service/auth/SessionService.java#L112-L162), [AuthController.java:111-121](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/java/com/groups/chat/groups_chat/controller/auth/AuthController.java#L111-L121)).

As sessões também podem ser encerradas explicitamente ou deixar de estar ativas após revogação, expiração absoluta ou inatividade ([SessionService.java:173-211](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/java/com/groups/chat/groups_chat/service/auth/SessionService.java#L173-L211)).

```mermaid
sequenceDiagram
    participant C as Cliente
    participant A as API
    participant S as Serviço de sessões
    C->>A: POST /auth/refresh com refreshToken
    A->>S: Validar e rotacionar token
    alt Token válido
        S-->>A: Nova dupla de tokens
        A-->>C: 200 com session atualizada
    else Token inválido ou replay
        S-->>A: Falha com código estável
        A-->>C: 401 Problem Details
    end
    C->>A: POST /auth/logout ou /auth/logout-all
    A->>S: Revogar sessão atual ou sessões do usuário
    S-->>A: Revogação concluída
    A-->>C: 204 sem corpo
```

```mermaid
stateDiagram-v2
    [*] --> SessaoAtiva
    SessaoAtiva --> SessaoAtiva: refresh válido e tokens rotacionados
    SessaoAtiva --> SessaoRevogada: logout ou logout-all
    SessaoAtiva --> SessaoRevogada: replay de refresh consumido
    SessaoAtiva --> SessaoExpirada: expiração ou inatividade
    SessaoRevogada --> [*]
    SessaoExpirada --> [*]
```

Sources: [AuthController.java:103-133](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/java/com/groups/chat/groups_chat/controller/auth/AuthController.java#L103-L133), [AuthController.java:172-181](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/java/com/groups/chat/groups_chat/controller/auth/AuthController.java#L172-L181), [SessionService.java:112-162](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/java/com/groups/chat/groups_chat/service/auth/SessionService.java#L112-L162), [SessionService.java:173-211](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/java/com/groups/chat/groups_chat/service/auth/SessionService.java#L173-L211), [LoginAttemptLimiter.java:17-22](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/java/com/groups/chat/groups_chat/service/auth/LoginAttemptLimiter.java#L17-L22)
<!-- END:AUTOGEN groups-chat-api_04_api-autenticacao_tokens-e-encerramento -->

---

<!-- BEGIN:AUTOGEN groups-chat-api_04_api-autenticacao_perfil-e-sessoes -->
## Perfil e sessões

As três rotas desta seção são protegidas por bearer access token. O filtro valida o token e instala o principal; as consultas e revogações de sessão recebem esse principal para restringir o escopo ao usuário autenticado ([SecurityConfiguration.java:57-75](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/java/com/groups/chat/groups_chat/config/SecurityConfiguration.java#L57-L75), [TokenAuthenticationFilter.java:47-65](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/java/com/groups/chat/groups_chat/security/TokenAuthenticationFilter.java#L47-L65), [AuthController.java:142-169](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/java/com/groups/chat/groups_chat/controller/auth/AuthController.java#L142-L169)).

| Método e caminho | Requisição | Resposta de sucesso | Escopo e falhas |
|---|---|---|---|
| `GET /auth/me` | Sem corpo; bearer access token | `200 OK` com `{"id", "username", "role", "status", "createdAt"}` ([AuthController.java:142-145](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/java/com/groups/chat/groups_chat/controller/auth/AuthController.java#L142-L145), [UserResponse.java:22-28](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/java/com/groups/chat/groups_chat/dto/auth/UserResponse.java#L22-L28)) | Perfil público do principal; se a conta não existir ou não estiver ativa, `401 SESSION_REVOKED` ([AuthenticationService.java:189-197](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/java/com/groups/chat/groups_chat/service/auth/AuthenticationService.java#L189-L197)) |
| `GET /auth/sessions` | Sem corpo; bearer access token | `200 OK` com `{"sessions": [...]}`; cada item contém `id`, `deviceName`, `createdAt`, `lastSeenAt` e `current` ([AuthController.java:153-155](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/java/com/groups/chat/groups_chat/controller/auth/AuthController.java#L153-L155), [AuthSessionsResponse.java:12](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/java/com/groups/chat/groups_chat/dto/auth/AuthSessionsResponse.java#L12), [AuthSessionResponse.java:20-27](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/java/com/groups/chat/groups_chat/dto/auth/AuthSessionResponse.java#L20-L27)) | Lista somente sessões ativas do usuário, da mais recente para a mais antiga; `current` identifica a sessão que fez a chamada. Tokens não são expostos ([AuthenticationService.java:142-166](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/java/com/groups/chat/groups_chat/service/auth/AuthenticationService.java#L142-L166)) |
| `DELETE /auth/sessions/{id}` | Sem corpo; `{id}` é UUID; bearer access token | `204 No Content` ([AuthController.java:165-169](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/java/com/groups/chat/groups_chat/controller/auth/AuthController.java#L165-L169)) | Revoga apenas se a sessão pertencer ao principal; ausente ou pertencente a outro usuário retorna `404 NOT_FOUND` ([AuthenticationService.java:200-216](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/java/com/groups/chat/groups_chat/service/auth/AuthenticationService.java#L200-L216)) |

As datas das sessões também usam o formato `yyyy-MM-dd'T'HH:mm:ss'Z'`; a resposta omite access e refresh tokens ([AuthSessionResponse.java:10-27](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/java/com/groups/chat/groups_chat/dto/auth/AuthSessionResponse.java#L10-L27)). Para chamadas protegidas sem autenticação válida, o filtro deixa a requisição sem principal e a cadeia de segurança responde `401` ([TokenAuthenticationFilter.java:51-65](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/java/com/groups/chat/groups_chat/security/TokenAuthenticationFilter.java#L51-L65), [SecurityConfiguration.java:65-75](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/java/com/groups/chat/groups_chat/config/SecurityConfiguration.java#L65-L75)).

Sources: [AuthController.java:142-169](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/java/com/groups/chat/groups_chat/controller/auth/AuthController.java#L142-L169), [UserResponse.java:22-28](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/java/com/groups/chat/groups_chat/dto/auth/UserResponse.java#L22-L28), [AuthSessionResponse.java:20-27](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/java/com/groups/chat/groups_chat/dto/auth/AuthSessionResponse.java#L20-L27), [AuthenticationService.java:142-166](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/java/com/groups/chat/groups_chat/service/auth/AuthenticationService.java#L142-L166), [AuthenticationService.java:189-216](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/java/com/groups/chat/groups_chat/service/auth/AuthenticationService.java#L189-L216), [SecurityConfiguration.java:57-75](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/java/com/groups/chat/groups_chat/config/SecurityConfiguration.java#L57-L75)
<!-- END:AUTOGEN groups-chat-api_04_api-autenticacao_perfil-e-sessoes -->

---

<!-- BEGIN:AUTOGEN groups-chat-api_04_api-autenticacao_erros-e-contratos -->
## Erros e contratos HTTP

Há dois caminhos distintos para erros HTTP: `ApiException` e falhas de validação/persistência passam pelo `ApiExceptionHandler`; autenticação e autorização são respondidas diretamente pela cadeia do Spring Security ([ApiExceptionHandler.java:20-70](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/java/com/groups/chat/groups_chat/controller/advice/ApiExceptionHandler.java#L20-L70), [SecurityConfiguration.java:65-98](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/java/com/groups/chat/groups_chat/config/SecurityConfiguration.java#L65-L98)).

| Origem | Status e código | Corpo observado |
|---|---|---|
| `ApiException` lançada pela aplicação | Status e código definidos pela exceção | `application/problem+json`; `title` e propriedade `code` recebem o código, e `detail` recebe a mensagem segura da exceção ([ApiException.java:12-45](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/java/com/groups/chat/groups_chat/exception/ApiException.java#L12-L45), [ApiExceptionHandler.java:23-33](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/java/com/groups/chat/groups_chat/controller/advice/ApiExceptionHandler.java#L23-L33)) |
| Falha de Bean Validation em `@Valid` | `400 VALIDATION_ERROR` | `application/problem+json`, detalhe `Request validation failed`; o handler não inclui uma lista de erros por campo ([AuthController.java:66-68](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/java/com/groups/chat/groups_chat/controller/auth/AuthController.java#L66-L68), [ApiExceptionHandler.java:35-45](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/java/com/groups/chat/groups_chat/controller/advice/ApiExceptionHandler.java#L35-L45)) |
| Corpo ausente, malformado ou ilegível | `400 VALIDATION_ERROR` | `application/problem+json`, detalhe `Request body is invalid` ([ApiExceptionHandler.java:47-57](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/java/com/groups/chat/groups_chat/controller/advice/ApiExceptionHandler.java#L47-L57)) |
| Violação de integridade persistente tratada pelo advice | `409 CONFLICT` | `application/problem+json`, detalhe genérico `The request conflicts with existing data`; não expõe detalhes de persistência ([ApiExceptionHandler.java:59-70](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/java/com/groups/chat/groups_chat/controller/advice/ApiExceptionHandler.java#L59-L70)) |
| Requisição protegida sem autenticação | `401 UNAUTHORIZED` | O entry point de segurança escreve `application/problem+json` com `title`, `status`, `code` e `detail` ([SecurityConfiguration.java:65-72](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/java/com/groups/chat/groups_chat/config/SecurityConfiguration.java#L65-L72), [SecurityConfiguration.java:88-98](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/java/com/groups/chat/groups_chat/config/SecurityConfiguration.java#L88-L98)) |
| Requisição autenticada recusada pela autorização da cadeia | `403 FORBIDDEN` | O handler de acesso negado usa o mesmo formato Problem Details ([SecurityConfiguration.java:73-75](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/java/com/groups/chat/groups_chat/config/SecurityConfiguration.java#L73-L75), [SecurityConfiguration.java:88-98](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/java/com/groups/chat/groups_chat/config/SecurityConfiguration.java#L88-L98)) |

As rotas públicas configuradas são `POST /auth/register`, `POST /auth/login`, `POST /auth/refresh` e `GET /instance/info`; qualquer outra rota exige autenticação. O filtro só instala principal quando `Authorization` contém um bearer token que resolve para sessão e conta ativas; token ausente ou não validado deixa a chamada anônima para a cadeia aplicar a regra da rota ([SecurityConfiguration.java:57-75](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/java/com/groups/chat/groups_chat/config/SecurityConfiguration.java#L57-L75), [TokenAuthenticationFilter.java:47-65](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/java/com/groups/chat/groups_chat/security/TokenAuthenticationFilter.java#L47-L65)).

Sources: [ApiException.java:12-45](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/java/com/groups/chat/groups_chat/exception/ApiException.java#L12-L45), [ApiExceptionHandler.java:20-70](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/java/com/groups/chat/groups_chat/controller/advice/ApiExceptionHandler.java#L20-L70), [SecurityConfiguration.java:57-98](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/java/com/groups/chat/groups_chat/config/SecurityConfiguration.java#L57-L98), [TokenAuthenticationFilter.java:47-65](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/java/com/groups/chat/groups_chat/security/TokenAuthenticationFilter.java#L47-L65)
<!-- END:AUTOGEN groups-chat-api_04_api-autenticacao_erros-e-contratos -->

---
