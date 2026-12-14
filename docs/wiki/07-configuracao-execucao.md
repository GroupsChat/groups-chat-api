<!-- PAGE_ID: groups-chat-api_07_configuracao-e-execucao -->
<details>
<summary>📚 Relevant source files</summary>

The following files were used as context for generating this wiki page:

- [application.properties:1-2](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/resources/application.properties#L1-L2)
- [compose.yaml:1-14](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/compose.yaml#L1-L14)
- [pom.xml:7-93](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/pom.xml#L7-L93)
- [pom.xml:201-224](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/pom.xml#L201-L224)
- [pom.xml:307-324](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/pom.xml#L307-L324)
- [README.md:11-36](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/README.md#L11-L36)
- [README.md:70-84](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/README.md#L70-L84)
- [SystemBootstrapEnvironment.java:13-30](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/java/com/groups/chat/groups_chat/config/bootstrap/SystemBootstrapEnvironment.java#L13-L30)
- [InstanceController.java:41-46](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/java/com/groups/chat/groups_chat/controller/instance/InstanceController.java#L41-L46)
- [InstanceController.java:108-120](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/java/com/groups/chat/groups_chat/controller/instance/InstanceController.java#L108-L120)

</details>

# Configuração e execução

> **Related Pages**: [[Inicialização e bootstrap|02-bootstrap.md]], [[Dados e persistência|06-dados-persistencia.md]], [[Testes e desenvolvimento|08-testes-desenvolvimento.md]]

---

<!-- BEGIN:AUTOGEN groups-chat-api_07_configuracao-e-execucao_propriedades -->
## Propriedades e variáveis

O arquivo principal declara o nome da aplicação e a estratégia de cabeçalhos encaminhados: `spring.application.name=groups-chat` e `server.forward-headers-strategy=framework` ([application.properties:1-2](https://github.com/GroupsChat/groups-chat-api/blob/5f30b804e9ac64c1fba816813e7cb6b4fc604f40/src/main/resources/application.properties#L1-L2)). Ele também importa opcionalmente o arquivo `.env` pelo caminho `optional:file:.env[.properties]` ([application.properties:3](https://github.com/GroupsChat/groups-chat-api/blob/5f30b804e9ac64c1fba816813e7cb6b4fc604f40/src/main/resources/application.properties#L3)).

| Configuração | Categoria | Declaração | Uso confirmado |
|---|---|---|---|
| `spring.application.name` | Propriedade Spring | `groups-chat` ([application.properties:1](https://github.com/GroupsChat/groups-chat-api/blob/5f30b804e9ac64c1fba816813e7cb6b4fc604f40/src/main/resources/application.properties#L1)) | Nome da aplicação declarado no bootstrap Spring |
| `server.forward-headers-strategy` | Propriedade Spring | `framework` ([application.properties:2](https://github.com/GroupsChat/groups-chat-api/blob/5f30b804e9ac64c1fba816813e7cb6b4fc604f40/src/main/resources/application.properties#L2)) | Habilita a estratégia do framework Spring para cabeçalhos encaminhados |
| `groups-chat.bootstrap.master-username` | Propriedade Spring | `${BOOTSTRAP_MASTER_USERNAME:}` ([application.properties:4](https://github.com/GroupsChat/groups-chat-api/blob/5f30b804e9ac64c1fba816813e7cb6b4fc604f40/src/main/resources/application.properties#L4)) | Obrigatória no primeiro bootstrap; fornece o nome do usuário MASTER ([SystemBootstrapEnvironment.java:12-29](https://github.com/GroupsChat/groups-chat-api/blob/5f30b804e9ac64c1fba816813e7cb6b4fc604f40/src/main/java/com/groups/chat/groups_chat/config/bootstrap/SystemBootstrapEnvironment.java#L12-L29)) |
| `groups-chat.bootstrap.master-password` | Propriedade Spring | `${BOOTSTRAP_MASTER_PASSWORD:}` ([application.properties:5](https://github.com/GroupsChat/groups-chat-api/blob/5f30b804e9ac64c1fba816813e7cb6b4fc604f40/src/main/resources/application.properties#L5)) | Obrigatória no primeiro bootstrap; fornece a senha do usuário MASTER ([.env.example:1-4](https://github.com/GroupsChat/groups-chat-api/blob/5f30b804e9ac64c1fba816813e7cb6b4fc604f40/.env.example#L1-L4)) |
| `groups-chat.bootstrap.instance-name` | Propriedade Spring | `${BOOTSTRAP_INSTANCE_NAME:}` ([application.properties:6](https://github.com/GroupsChat/groups-chat-api/blob/5f30b804e9ac64c1fba816813e7cb6b4fc604f40/src/main/resources/application.properties#L6)) | Obrigatória no primeiro bootstrap; fornece o nome inicial da instância ([.env.example:1-4](https://github.com/GroupsChat/groups-chat-api/blob/5f30b804e9ac64c1fba816813e7cb6b4fc604f40/.env.example#L1-L4)) |
| `groups-chat.public-api-url` | Propriedade Spring usada pelo código | `${GROUPS_CHAT_PUBLIC_API_URL:}` ([application.properties:7](https://github.com/GroupsChat/groups-chat-api/blob/5f30b804e9ac64c1fba816813e7cb6b4fc604f40/src/main/resources/application.properties#L7)); opcional em `.env.example` ([.env.example:6-7](https://github.com/GroupsChat/groups-chat-api/blob/5f30b804e9ac64c1fba816813e7cb6b4fc604f40/.env.example#L6-L7)) | Quando vazia, deriva a URL da requisição; quando preenchida, remove a barra final ([InstanceController.java:41-46](https://github.com/GroupsChat/groups-chat-api/blob/5f30b804e9ac64c1fba816813e7cb6b4fc604f40/src/main/java/com/groups/chat/groups_chat/controller/instance/InstanceController.java#L41-L46), [InstanceController.java:108-120](https://github.com/GroupsChat/groups-chat-api/blob/5f30b804e9ac64c1fba816813e7cb6b4fc604f40/src/main/java/com/groups/chat/groups_chat/controller/instance/InstanceController.java#L108-L120)) |

As três variáveis de bootstrap são exigidas na primeira inicialização: `BOOTSTRAP_MASTER_USERNAME`, `BOOTSTRAP_MASTER_PASSWORD` e `BOOTSTRAP_INSTANCE_NAME`; seus nomes e valores de exemplo estão em `.env.example` ([.env.example:1-4](https://github.com/GroupsChat/groups-chat-api/blob/5f30b804e9ac64c1fba816813e7cb6b4fc604f40/.env.example#L1-L4)). Depois que a instância atinge `READY`, alterar ou remover essas variáveis não redefine a conta ou as configurações persistidas ([README.md:21-32](https://github.com/GroupsChat/groups-chat-api/blob/5f30b804e9ac64c1fba816813e7cb6b4fc604f40/README.md#L21-L32)).

`GROUPS_CHAT_PUBLIC_API_URL` é opcional. Em uma implantação atrás de proxy reverso, ela deve conter a URL pública da API para que `/instance/info` anuncie os endpoints corretos ([.env.example:6-7](https://github.com/GroupsChat/groups-chat-api/blob/5f30b804e9ac64c1fba816813e7cb6b4fc604f40/.env.example#L6-L7), [README.md:33-36](https://github.com/GroupsChat/groups-chat-api/blob/5f30b804e9ac64c1fba816813e7cb6b4fc604f40/README.md#L33-L36)).

O Compose integra PostgreSQL ao ambiente local, mas não há integração Redis usada pelo código atual: Redis aparece como serviço Compose e como dependência do Maven, porém não há configuração `spring.data.redis.*` nem uso atual dessa infraestrutura identificado nas fontes desta página ([compose.yaml:11-14](https://github.com/GroupsChat/groups-chat-api/blob/5f30b804e9ac64c1fba816813e7cb6b4fc604f40/compose.yaml#L11-L14), [pom.xml:39-47](https://github.com/GroupsChat/groups-chat-api/blob/5f30b804e9ac64c1fba816813e7cb6b4fc604f40/pom.xml#L39-L47), [application.properties:1-7](https://github.com/GroupsChat/groups-chat-api/blob/5f30b804e9ac64c1fba816813e7cb6b4fc604f40/src/main/resources/application.properties#L1-L7)).

Sources: [application.properties:1-7](https://github.com/GroupsChat/groups-chat-api/blob/5f30b804e9ac64c1fba816813e7cb6b4fc604f40/src/main/resources/application.properties#L1-L7), [.env.example:1-7](https://github.com/GroupsChat/groups-chat-api/blob/5f30b804e9ac64c1fba816813e7cb6b4fc604f40/.env.example#L1-L7), [SystemBootstrapEnvironment.java:12-29](https://github.com/GroupsChat/groups-chat-api/blob/5f30b804e9ac64c1fba816813e7cb6b4fc604f40/src/main/java/com/groups/chat/groups_chat/config/bootstrap/SystemBootstrapEnvironment.java#L12-L29), [InstanceController.java:108-120](https://github.com/GroupsChat/groups-chat-api/blob/5f30b804e9ac64c1fba816813e7cb6b4fc604f40/src/main/java/com/groups/chat/groups_chat/controller/instance/InstanceController.java#L108-L120), [compose.yaml:1-14](https://github.com/GroupsChat/groups-chat-api/blob/5f30b804e9ac64c1fba816813e7cb6b4fc604f40/compose.yaml#L1-L14), [pom.xml:39-47](https://github.com/GroupsChat/groups-chat-api/blob/5f30b804e9ac64c1fba816813e7cb6b4fc604f40/pom.xml#L39-L47), [README.md:21-36](https://github.com/GroupsChat/groups-chat-api/blob/5f30b804e9ac64c1fba816813e7cb6b4fc604f40/README.md#L21-L36)
<!-- END:AUTOGEN groups-chat-api_07_configuracao-e-execucao_propriedades -->

---

<!-- BEGIN:AUTOGEN groups-chat-api_07_configuracao-e-execucao_dependencias-locais -->
## Dependências locais

O Compose declara dois serviços: `postgres` com a imagem `postgres:18-alpine` e `redis` com a imagem `redis:8-alpine` ([compose.yaml:1-14](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/compose.yaml#L1-L14)). O serviço PostgreSQL recebe `POSTGRES_DB=groups_chat`, `POSTGRES_PASSWORD=groups_chat` e `POSTGRES_USER=groups_chat`; as portas declaradas são `5432` e `6379`, respectivamente ([compose.yaml:2-14](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/compose.yaml#L2-L14)).

O projeto declara Spring Boot JPA/Flyway/PostgreSQL como base de persistência e inclui o integration runtime para Docker Compose, além de um starter Redis ([pom.xml:39-93](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/pom.xml#L39-L93)). O README informa que PostgreSQL é a fonte de verdade e que Redis pode ser usado para coordenação transitória à medida que o produto evolui, mas não afirma que Redis já esteja integrado aos fluxos atuais ([README.md:3-9](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/README.md#L3-L9)). Na base examinada desta página não foi localizado uso em código de `RedisTemplate`, APIs Redis ou classes similares; portanto, o serviço é declarado como dependência local, não como recurso efetivamente usado pela implementação atual.

```mermaid
graph TD
    A["Aplicação Spring Boot"] -->|"Persistência declarada"| B[("PostgreSQL")]
    A -->|"Dependência declarada"| C["Redis"]
    D["Spring Boot Docker Compose"] -->|"Inicia serviços"| B
    D -->|"Inicia serviços"| C
```

O Spring Boot Docker Compose é uma dependência opcional de runtime e o README afirma que a integração inicia os serviços de `compose.yaml` ([pom.xml:84-89](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/pom.xml#L84-L89), [README.md:70-71](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/README.md#L70-L71)). Para gerenciamento explícito, os comandos documentados são `docker compose up -d` e `docker compose down` ([README.md:70-71](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/README.md#L70-L71)).

Sources: [compose.yaml:1-14](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/compose.yaml#L1-L14), [pom.xml:39-93](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/pom.xml#L39-L93), [README.md:3-9](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/README.md#L3-L9), [README.md:70-71](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/README.md#L70-L71)
<!-- END:AUTOGEN groups-chat-api_07_configuracao-e-execucao_dependencias-locais -->

---

<!-- BEGIN:AUTOGEN groups-chat-api_07_configuracao-e-execucao_build-e-inicializacao -->
## Build e inicialização

O projeto usa Spring Boot 4.2.0 como parent e configura Java 25 e `maven.compiler.release=25`; o Maven Enforcer exige Java no intervalo `[25,26)` durante `validate` ([pom.xml:7-22](https://github.com/GroupsChat/groups-chat-api/blob/5f30b804e9ac64c1fba816813e7cb6b4fc604f40/pom.xml#L7-L22), [pom.xml:201-224](https://github.com/GroupsChat/groups-chat-api/blob/5f30b804e9ac64c1fba816813e7cb6b4fc604f40/pom.xml#L201-L224)). O mesmo Enforcer exige Maven 3.10.1 ou superior ([pom.xml:217-219](https://github.com/GroupsChat/groups-chat-api/blob/5f30b804e9ac64c1fba816813e7cb6b4fc604f40/pom.xml#L217-L219)).

Os pré-requisitos são Java 25 com `JAVA_HOME` apontando para essa instalação e Docker com suporte a Compose; Node.js 24 é necessário somente ao usar o hook local opcional de Commitlint ([README.md:11-17](https://github.com/GroupsChat/groups-chat-api/blob/5f30b804e9ac64c1fba816813e7cb6b4fc604f40/README.md#L11-L17)). O Maven Wrapper elimina a necessidade de uma instalação Maven separada ([README.md:17](https://github.com/GroupsChat/groups-chat-api/blob/5f30b804e9ac64c1fba816813e7cb6b4fc604f40/README.md#L17)).

Na primeira inicialização, crie o `.env` a partir do modelo e preencha o nome do usuário, a senha e o nome da instância:

```bash
cp .env.example .env
./mvnw spring-boot:run
```

O modelo `.env.example` marca as três propriedades como exigidas no primeiro startup e também fornece `GROUPS_CHAT_PUBLIC_API_URL` como valor opcional vazio ([.env.example:1-7](https://github.com/GroupsChat/groups-chat-api/blob/5f30b804e9ac64c1fba816813e7cb6b4fc604f40/.env.example#L1-L7)). O README confirma que Spring Boot carrega `.env` e que o arquivo deve ser criado antes da primeira execução ([README.md:21-30](https://github.com/GroupsChat/groups-chat-api/blob/5f30b804e9ac64c1fba816813e7cb6b4fc604f40/README.md#L21-L30)).

O Compose declara `postgres` e `redis`; a integração de Spring Boot Docker Compose inicia os serviços declarados em `compose.yaml`, enquanto o PostgreSQL está também explicitamente configurado no Compose e incluído como driver Maven ([compose.yaml:1-14](https://github.com/GroupsChat/groups-chat-api/blob/5f30b804e9ac64c1fba816813e7cb6b4fc604f40/compose.yaml#L1-L14), [pom.xml:85-93](https://github.com/GroupsChat/groups-chat-api/blob/5f30b804e9ac64c1fba816813e7cb6b4fc604f40/pom.xml#L85-L93), [README.md:70-71](https://github.com/GroupsChat/groups-chat-api/blob/5f30b804e9ac64c1fba816813e7cb6b4fc604f40/README.md#L70-L71)). Para gerenciar os serviços manualmente, use `docker compose up -d` e `docker compose down`; a integração Redis permanece disponível no Compose e no Maven, mas não é usada pelo código atual ([compose.yaml:11-14](https://github.com/GroupsChat/groups-chat-api/blob/5f30b804e9ac64c1fba816813e7cb6b4fc604f40/compose.yaml#L11-L14), [pom.xml:39-47](https://github.com/GroupsChat/groups-chat-api/blob/5f30b804e9ac64c1fba816813e7cb6b4fc604f40/pom.xml#L39-L47)).

Os comandos de build e qualidade documentados incluem:

| Tarefa | Comando | Garantia declarada |
|---|---|---|
| Aplicar formatação | `./mvnw spotless:apply` | Aplica o formato Java configurado ([README.md:73-77](https://github.com/GroupsChat/groups-chat-api/blob/5f30b804e9ac64c1fba816813e7cb6b4fc604f40/README.md#L73-L77)) |
| Validar | `./mvnw validate` | Executa verificações Java/Maven, formatação e análise estática ([README.md:76-77](https://github.com/GroupsChat/groups-chat-api/blob/5f30b804e9ac64c1fba816813e7cb6b4fc604f40/README.md#L76-L77)) |
| Executar testes unitários | `./mvnw test` | Maven Surefire inclui `**/*Test.java` ([pom.xml:307-315](https://github.com/GroupsChat/groups-chat-api/blob/5f30b804e9ac64c1fba816813e7cb6b4fc604f40/pom.xml#L307-L315)); o README descreve esses testes como unitários ([README.md:78-80](https://github.com/GroupsChat/groups-chat-api/blob/5f30b804e9ac64c1fba816813e7cb6b4fc604f40/README.md#L78-L80)) |
| Verificar tudo | `./mvnw verify` | Executa todas as verificações, testes de integração, cobertura e build ([README.md:79](https://github.com/GroupsChat/groups-chat-api/blob/5f30b804e9ac64c1fba816813e7cb6b4fc604f40/README.md#L79)) |
| Apenas integração | `./mvnw verify -DskipUnitTests=true` | Executa os testes de integração sem os testes unitários ([README.md:80](https://github.com/GroupsChat/groups-chat-api/blob/5f30b804e9ac64c1fba816813e7cb6b4fc604f40/README.md#L80)) |

Os testes de integração usam Testcontainers e exigem acesso ao daemon Docker; os artefatos de build e relatórios ficam em `target/` ([README.md:83-84](https://github.com/GroupsChat/groups-chat-api/blob/5f30b804e9ac64c1fba816813e7cb6b4fc604f40/README.md#L83-L84)).

Sources: [.env.example:1-7](https://github.com/GroupsChat/groups-chat-api/blob/5f30b804e9ac64c1fba816813e7cb6b4fc604f40/.env.example#L1-L7), [pom.xml:7-22](https://github.com/GroupsChat/groups-chat-api/blob/5f30b804e9ac64c1fba816813e7cb6b4fc604f40/pom.xml#L7-L22), [pom.xml:39-47](https://github.com/GroupsChat/groups-chat-api/blob/5f30b804e9ac64c1fba816813e7cb6b4fc604f40/pom.xml#L39-L47), [pom.xml:85-93](https://github.com/GroupsChat/groups-chat-api/blob/5f30b804e9ac64c1fba816813e7cb6b4fc604f40/pom.xml#L85-L93), [pom.xml:307-324](https://github.com/GroupsChat/groups-chat-api/blob/5f30b804e9ac64c1fba816813e7cb6b4fc604f40/pom.xml#L307-L324), [compose.yaml:1-14](https://github.com/GroupsChat/groups-chat-api/blob/5f30b804e9ac64c1fba816813e7cb6b4fc604f40/compose.yaml#L1-L14), [README.md:11-17](https://github.com/GroupsChat/groups-chat-api/blob/5f30b804e9ac64c1fba816813e7cb6b4fc604f40/README.md#L11-L17), [README.md:21-36](https://github.com/GroupsChat/groups-chat-api/blob/5f30b804e9ac64c1fba816813e7cb6b4fc604f40/README.md#L21-L36), [README.md:70-84](https://github.com/GroupsChat/groups-chat-api/blob/5f30b804e9ac64c1fba816813e7cb6b4fc604f40/README.md#L70-L84)
<!-- END:AUTOGEN groups-chat-api_07_configuracao-e-execucao_build-e-inicializacao -->

---
