<!-- PAGE_ID: groups-chat-api_03_instancia -->
<details>
<summary>📚 Arquivos-fonte relevantes</summary>

Os seguintes arquivos foram usados como contexto para gerar esta página:

- [InstanceController.java:19-129](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/java/com/groups/chat/groups_chat/controller/instance/InstanceController.java#L19-L129)
- [InstanceSettingsService.java:20-238](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/java/com/groups/chat/groups_chat/service/instance/InstanceSettingsService.java#L20-L238)
- [InstanceInfoResponse.java:7-61](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/java/com/groups/chat/groups_chat/dto/instance/InstanceInfoResponse.java#L7-L61)
- [InstanceSettingsPatchRequest.java:8-91](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/java/com/groups/chat/groups_chat/dto/instance/InstanceSettingsPatchRequest.java#L8-L91)
- [InstanceSettingsResponse.java:7-28](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/java/com/groups/chat/groups_chat/dto/instance/InstanceSettingsResponse.java#L7-L28)
- [JoinPolicy.java:3-15](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/java/com/groups/chat/groups_chat/model/enums/JoinPolicy.java#L3-L15)
- [InstanceSettingsEntity.java:24-79](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/java/com/groups/chat/groups_chat/model/entity/InstanceSettingsEntity.java#L24-L79)

</details>

# Descoberta e configurações da instância

---

<!-- BEGIN:AUTOGEN groups-chat-api_03_instancia_descoberta-publica -->
## Descoberta pública

`GET /instance/info` é o documento público de descoberta da instância. A rota não declara autenticação própria e delega ao serviço a obtenção da instância pronta e das configurações persistidas ([InstanceController.java:57-78](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/java/com/groups/chat/groups_chat/controller/instance/InstanceController.java#L57-L78)).

A resposta contém identidade e estado da instância, versão do protocolo, endpoints e recursos anunciados. A versão do protocolo é fixa em `1.0` e a versão mínima de cliente em `1.0.0` ([InstanceController.java:29-30](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/java/com/groups/chat/groups_chat/controller/instance/InstanceController.java#L29-L30)).

| Campo | Conteúdo |
|---|---|
| `instance` | `id`, `name`, `description`, `icon`, `status` e `joinPolicy` ([InstanceInfoResponse.java:30-36](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/java/com/groups/chat/groups_chat/dto/instance/InstanceInfoResponse.java#L30-L36)) |
| `protocol` | `version` e `minClientVersion` ([InstanceInfoResponse.java:38-44](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/java/com/groups/chat/groups_chat/dto/instance/InstanceInfoResponse.java#L38-L44)) |
| `endpoints` | URLs `api` e `realtime` ([InstanceInfoResponse.java:46-52](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/java/com/groups/chat/groups_chat/dto/instance/InstanceInfoResponse.java#L46-L52)) |
| `features` | `textChat`, `voiceChat` e `screenShare` ([InstanceInfoResponse.java:54-61](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/java/com/groups/chat/groups_chat/dto/instance/InstanceInfoResponse.java#L54-L61)) |

A URL HTTP da API usa `groups-chat.public-api-url` quando configurada e não vazia; caso contrário, o controlador a deriva do esquema, do host e da porta da requisição atual ([InstanceController.java:108-120](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/java/com/groups/chat/groups_chat/controller/instance/InstanceController.java#L108-L120)). Um endereço realtime é derivado dessa URL: HTTPS produz `wss://` e HTTP produz `ws://`, com o sufixo `/realtime` ([InstanceController.java:62-66](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/java/com/groups/chat/groups_chat/controller/instance/InstanceController.java#L62-L66)).

```mermaid
sequenceDiagram
    participant C as Cliente
    participant I as InstanceController
    participant S as InstanceSettingsService

    C->>I: GET /instance/info
    I->>S: getReadyInstance()
    S-->>I: Instância pronta
    I->>S: getInstanceSettingsForDiscovery()
    S-->>I: Configurações persistidas
    I->>I: Resolver URLs públicas
    I-->>C: 200 InstanceInfoResponse
```

O fluxo exige uma instância presente e com status `READY`; o registro de configurações também precisa existir ([InstanceSettingsService.java:140-153](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/java/com/groups/chat/groups_chat/service/instance/InstanceSettingsService.java#L140-L153), [InstanceSettingsService.java:124-131](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/java/com/groups/chat/groups_chat/service/instance/InstanceSettingsService.java#L124-L131)). O controlador anuncia os três recursos como `false` ([InstanceController.java:68-78](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/java/com/groups/chat/groups_chat/controller/instance/InstanceController.java#L68-L78)). O campo `realtime` é uma URL derivada pelo controlador; o código desta página não demonstra um servidor WebSocket implementado em `/realtime`.

Source: [InstanceController.java:57-120](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/java/com/groups/chat/groups_chat/controller/instance/InstanceController.java#L57-L120), [InstanceInfoResponse.java:30-61](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/java/com/groups/chat/groups_chat/dto/instance/InstanceInfoResponse.java#L30-L61), [InstanceSettingsService.java:124-153](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/java/com/groups/chat/groups_chat/service/instance/InstanceSettingsService.java#L124-L153)
<!-- END:AUTOGEN groups-chat-api_03_instancia_descoberta-publica -->

---

<!-- BEGIN:AUTOGEN groups-chat-api_03_instancia_leitura-e-atualizacao -->
## Leitura e atualização

`GET /instance/settings` retorna os valores editáveis e a versão otimista ao usuário autenticado. Antes de montar a resposta, o serviço exige uma instância pronta e a combinação do papel `MASTER` com a propriedade persistida da instância ([InstanceSettingsService.java:36-47](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/java/com/groups/chat/groups_chat/service/instance/InstanceSettingsService.java#L36-L47), [InstanceSettingsService.java:163-167](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/java/com/groups/chat/groups_chat/service/instance/InstanceSettingsService.java#L163-L167)).

`PATCH /instance/settings` aplica uma atualização parcial. Somente propriedades presentes no JSON são alteradas, mas a presença é registrada separadamente para distinguir omissão de `null` ([InstanceSettingsPatchRequest.java:8-25](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/java/com/groups/chat/groups_chat/dto/instance/InstanceSettingsPatchRequest.java#L8-L25)). Campos não reconhecidos são rejeitados pelo DTO ([InstanceSettingsPatchRequest.java:81-91](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/java/com/groups/chat/groups_chat/dto/instance/InstanceSettingsPatchRequest.java#L81-L91)).

```mermaid
sequenceDiagram
    participant C as Cliente
    participant I as InstanceController
    participant S as InstanceSettingsService
    participant R as Repositório

    C->>I: GET ou PATCH /instance/settings
    I->>S: getSettings ou updateSettings
    S->>S: Verificar instância e proprietário MASTER
    alt PATCH
        S->>S: Validar campos e versão
        S->>R: saveAndFlush
        R-->>S: Configuração salva
    end
    S-->>I: InstanceSettingsResponse
    I-->>C: 200 ou erro de validação
```

A autorização é dupla: `currentUser.role()` precisa ser `MASTER` e `currentUser.id()` precisa ser igual ao `ownerUserId` da instância pronta ([InstanceSettingsService.java:156-167](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/java/com/groups/chat/groups_chat/service/instance/InstanceSettingsService.java#L156-L167)). Falhas de instância ou de autorização produzem os códigos definidos pelo serviço: `503 INSTANCE_UNAVAILABLE` para instância ausente/não pronta ou configurações ausentes, e `403 FORBIDDEN` para usuário não autorizado ([InstanceSettingsService.java:124-153](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/java/com/groups/chat/groups_chat/service/instance/InstanceSettingsService.java#L124-L153), [InstanceSettingsService.java:163-167](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/java/com/groups/chat/groups_chat/service/instance/InstanceSettingsService.java#L163-L167)).

O PATCH valida primeiro a autorização e a entrada. É obrigatório informar pelo menos um campo mutável e uma `version` positiva; em caso inválido, o serviço lança `400 VALIDATION_ERROR` ([InstanceSettingsService.java:179-188](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/java/com/groups/chat/groups_chat/service/instance/InstanceSettingsService.java#L179-L188)). Depois, a `version` enviada deve coincidir com a versão persistida; divergência ou falha de locking otimista resulta em `409 CONFLICT` ([InstanceSettingsService.java:62-72](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/java/com/groups/chat/groups_chat/service/instance/InstanceSettingsService.java#L62-L72), [InstanceSettingsService.java:87-91](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/java/com/groups/chat/groups_chat/service/instance/InstanceSettingsService.java#L87-L91)).

Source: [InstanceController.java:81-106](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/java/com/groups/chat/groups_chat/controller/instance/InstanceController.java#L81-L106), [InstanceSettingsService.java:36-91](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/java/com/groups/chat/groups_chat/service/instance/InstanceSettingsService.java#L36-L91), [InstanceSettingsPatchRequest.java:8-91](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/java/com/groups/chat/groups_chat/dto/instance/InstanceSettingsPatchRequest.java#L8-L91)
<!-- END:AUTOGEN groups-chat-api_03_instancia_leitura-e-atualizacao -->

---

<!-- BEGIN:AUTOGEN groups-chat-api_03_instancia_contratos-e-politicas -->
## Contratos e políticas

O DTO de descoberta agrupa os quatro blocos `instance`, `protocol`, `endpoints` e `features` ([InstanceInfoResponse.java:18-19](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/java/com/groups/chat/groups_chat/dto/instance/InstanceInfoResponse.java#L18-L19)). Já a resposta administrativa expõe `name`, `description`, `icon`, `joinPolicy`, `version` e `updatedAt`; o horário usa o formato textual `yyyy-MM-dd'T'HH:mm:ss'Z'` ([InstanceSettingsResponse.java:21-28](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/java/com/groups/chat/groups_chat/dto/instance/InstanceSettingsResponse.java#L21-L28)).

| Campo | Regra no PATCH |
|---|---|
| `name` | Obrigatório quando fornecido; não pode ser nulo nem vazio/branco, ter mais de 100 pontos de código ou conter caracteres de controle ([InstanceSettingsService.java:189-195](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/java/com/groups/chat/groups_chat/service/instance/InstanceSettingsService.java#L189-L195)) |
| `description` | Quando fornecida, não pode ser nula, exceder 500 pontos de código ou conter caracteres de controle ([InstanceSettingsService.java:196-202](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/java/com/groups/chat/groups_chat/service/instance/InstanceSettingsService.java#L196-L202)) |
| `icon` | Pode ser nula para limpar o valor; quando não nula, limita-se a 255 pontos de código e não admite caracteres de controle ([InstanceSettingsService.java:203-208](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/java/com/groups/chat/groups_chat/service/instance/InstanceSettingsService.java#L203-L208)) |
| `joinPolicy` | Não pode ser nula quando fornecida ([InstanceSettingsService.java:209-211](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/java/com/groups/chat/groups_chat/service/instance/InstanceSettingsService.java#L209-L211)) |
| `version` | Deve ser um número positivo maior ou igual a 1 ([InstanceSettingsService.java:179-182](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/java/com/groups/chat/groups_chat/service/instance/InstanceSettingsService.java#L179-L182)) |

O PATCH possui presença explícita para `name`, `description`, `icon` e `joinPolicy`; os setters marcam o campo como fornecido mesmo quando o JSON informa `null` ([InstanceSettingsPatchRequest.java:38-79](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/java/com/groups/chat/groups_chat/dto/instance/InstanceSettingsPatchRequest.java#L38-L79)). O serviço aplica cada campo somente quando sua marca de presença está ativa ([InstanceSettingsService.java:74-85](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/java/com/groups/chat/groups_chat/service/instance/InstanceSettingsService.java#L74-L85)).

Os valores persistíveis de `JoinPolicy` são três:

| Valor | Efeito documentado no enum |
|---|---|
| `PUBLIC` | Novas contas ficam ativas imediatamente e podem autenticar ([JoinPolicy.java:9-11](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/java/com/groups/chat/groups_chat/model/enums/JoinPolicy.java#L9-L11)) |
| `APPROVAL_REQUIRED` | Novas contas são criadas pendentes e não entram até serem ativadas ([JoinPolicy.java:11-13](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/java/com/groups/chat/groups_chat/model/enums/JoinPolicy.java#L11-L13)) |
| `CLOSED` | Solicitações públicas de registro são rejeitadas ([JoinPolicy.java:13-15](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/java/com/groups/chat/groups_chat/model/enums/JoinPolicy.java#L13-L15)) |

A entidade persiste `joinPolicy` como texto enumerado, mantém limites de coluna para nome, descrição e ícone e usa uma coluna versionada pelo JPA ([InstanceSettingsEntity.java:41-56](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/java/com/groups/chat/groups_chat/model/entity/InstanceSettingsEntity.java#L41-L56)). Na inserção, a versão começa em `1`; antes de inserir ou atualizar, `updatedAt` recebe o horário UTC atual ([InstanceSettingsEntity.java:66-79](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/java/com/groups/chat/groups_chat/model/entity/InstanceSettingsEntity.java#L66-L79)).

Source: [InstanceInfoResponse.java:18-61](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/java/com/groups/chat/groups_chat/dto/instance/InstanceInfoResponse.java#L18-L61), [InstanceSettingsResponse.java:7-28](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/java/com/groups/chat/groups_chat/dto/instance/InstanceSettingsResponse.java#L7-L28), [InstanceSettingsPatchRequest.java:38-91](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/java/com/groups/chat/groups_chat/dto/instance/InstanceSettingsPatchRequest.java#L38-L91), [InstanceSettingsService.java:179-237](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/java/com/groups/chat/groups_chat/service/instance/InstanceSettingsService.java#L179-L237), [JoinPolicy.java:3-15](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/java/com/groups/chat/groups_chat/model/enums/JoinPolicy.java#L3-L15), [InstanceSettingsEntity.java:41-79](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/java/com/groups/chat/groups_chat/model/entity/InstanceSettingsEntity.java#L41-L79)
<!-- END:AUTOGEN groups-chat-api_03_instancia_contratos-e-politicas -->

---
