<!-- PAGE_ID: groups-chat-api_01_visao-geral -->
<details>
<summary>📚 Arquivos-fonte relevantes</summary>

Os seguintes arquivos foram usados como contexto para gerar esta página da wiki:

- [README.md:3-48](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/README.md#L3-L48)
- [README.md:53-68](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/README.md#L53-L68)
- [pom.xml:7-22](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/pom.xml#L7-L22)
- [pom.xml:39-94](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/pom.xml#L39-L94)
- [GroupsChatApplication.java:6-18](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/java/com/groups/chat/groups_chat/GroupsChatApplication.java#L6-L18)

</details>

# Visão geral

---

<!-- BEGIN:AUTOGEN groups-chat-api_01_visao-geral_proposito-e-escopo -->
## Propósito e escopo atual

O Groups Chat API é o servidor de aplicação autohospedado do Groups Chat. A implementação atual é um monólito modular em Spring Boot, com PostgreSQL como fonte de verdade e Redis disponível para coordenação transitória à medida que o produto evolui ([README.md:3-5](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/README.md#L3-L5)).

A fundação implementada cobre o bootstrap da primeira instância, autenticação local por usuário e senha, sessões revogáveis, configurações da instância e descoberta pública da instância ([README.md:38-39](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/README.md#L38-L39)). O servidor expõe rotas de cadastro, login, renovação e encerramento de autenticação, consulta de perfil e sessões, além dos endpoints públicos e de configuração da instância ([README.md:41-44](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/README.md#L41-L44)).

O repositório ainda não implementa o cliente desktop, o WebSocket em `/realtime`, os fluxos de aprovação de usuários, mensagens e integração com LiveKit ([README.md:46-48](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/README.md#L46-L48)). Portanto, referências a um endereço realtime anunciável não devem ser interpretadas como prova de que o canal `/realtime` já está implementado.

A aplicação usa Java 25 e Spring Boot 4.2.0 ([pom.xml:7-22](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/pom.xml#L7-L22)). A configuração Maven inclui persistência JPA, Redis, migrações com Flyway, segurança, sessões JDBC, validação, MVC Web e driver PostgreSQL ([pom.xml:39-94](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/pom.xml#L39-L94)).

Source: [README.md:38-48](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/README.md#L38-L48), [pom.xml:7-22](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/pom.xml#L7-L22), [pom.xml:39-94](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/pom.xml#L39-L94)
<!-- END:AUTOGEN groups-chat-api_01_visao-geral_proposito-e-escopo -->

---

<!-- BEGIN:AUTOGEN groups-chat-api_01_visao-geral_mapa-da-aplicacao -->
## Mapa da aplicação

O ponto de entrada cria o contexto Spring, ativa a descoberta de componentes e a configuração automática e inicia os serviços antes que o servidor passe a atender requisições ([GroupsChatApplication.java:6-18](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/java/com/groups/chat/groups_chat/GroupsChatApplication.java#L6-L18)).

```mermaid
graph TD
    A["Spring Boot"] --> B["Controladores"]
    A --> C["Configuração"]
    A --> D["Segurança"]
    B --> E["DTO"]
    B --> F["Serviços"]
    F --> G["Repositórios"]
    G --> H["PostgreSQL"]
    F --> I["Modelos"]
    C --> J["Bootstrap"]
    D --> K["Autenticação por Token"]
    L["Redis"] -->|"Coordenação futura"| F
```

A organização Java segue uma estrutura MVC em camadas: `controller` recebe HTTP e trata exceções, `dto` define contratos por domínio, `service` concentra lógica por recurso, `repository` fornece interfaces Spring Data, `model` contém entidades e tipos compartilhados, `config` organiza configurações e bootstrap, `security` mantém o principal autenticado e o filtro de token, e `exception` reúne exceções compartilhadas ([README.md:55-65](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/README.md#L55-L65)).

Os domínios visíveis na fundação atual são o bootstrap da instância, a autenticação, a descoberta e configuração da instância e os componentes transversais de segurança e persistência ([README.md:38-44](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/README.md#L38-L44)). Spring Data JPA, Redis e PostgreSQL aparecem como tecnologias Maven, com JPA e PostgreSQL também ligados à persistência de dados da aplicação ([pom.xml:39-94](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/pom.xml#L39-L94)).

Source: [GroupsChatApplication.java:6-18](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/java/com/groups/chat/groups_chat/GroupsChatApplication.java#L6-L18), [README.md:55-65](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/README.md#L55-L65), [README.md:38-44](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/README.md#L38-L44), [pom.xml:39-94](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/pom.xml#L39-L94)
<!-- END:AUTOGEN groups-chat-api_01_visao-geral_mapa-da-aplicacao -->

---
