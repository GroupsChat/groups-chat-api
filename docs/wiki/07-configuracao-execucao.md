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

O arquivo de configuração declara duas propriedades Spring: `spring.application.name=groups-chat` e `server.forward-headers-strategy=framework` ([application.properties:1-2](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/resources/application.properties#L1-L2)).

| Configuração | Categoria | Declaração | Uso confirmado |
|---|---|---|---|
| `spring.application.name` | Propriedade Spring | `groups-chat` ([application.properties:1](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/resources/application.properties#L1)) | Presente no arquivo, sem uso adicional localizado entre as fontes desta página |
| `server.forward-headers-strategy` | Propriedade Spring | `framework` ([application.properties:2](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/resources/application.properties#L2)) | É o valor configurado para o tratamento Spring de cabeçalhos encaminhados |
| `groups-chat.public-api-url` | Propriedade Spring usada pelo código | Não possui entrada em `application.properties`; valor padrão vazio em `@Value` ([InstanceController.java:41-46](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/java/com/groups/chat/groups_chat/controller/instance/InstanceController.java#L41-L46)) | Quando preenchida, remove a barra final; quando vazia, deriva a URL da requisição HTTP ([InstanceController.java:108-120](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/java/com/groups/chat/groups_chat/controller/instance/InstanceController.java#L108-L120)). Em uma implantação com Spring, o nome comum correspondente à variável de ambiente é `GROUPS_CHAT_PUBLIC_API_URL`; o README documenta essa variável ([README.md:33-36](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/README.md#L33-L36)) |
| `BOOTSTRAP_MASTER_USERNAME` | Variável de ambiente | Leitura direta com `System.getenv` ([SystemBootstrapEnvironment.java:13-16](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/java/com/groups/chat/groups_chat/config/bootstrap/SystemBootstrapEnvironment.java#L13-L16)) | Nome de usuário inicial do usuário MASTER ([SystemBootstrapEnvironment.java:24-29](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/java/com/groups/chat/groups_chat/config/bootstrap/SystemBootstrapEnvironment.java#L24-L29)) |
| `BOOTSTRAP_MASTER_PASSWORD` | Variável de ambiente | Leitura direta com `System.getenv` ([SystemBootstrapEnvironment.java:13-16](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/java/com/groups/chat/groups_chat/config/bootstrap/SystemBootstrapEnvironment.java#L13-L16)) | Senha inicial do usuário MASTER ([SystemBootstrapEnvironment.java:24-29](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/java/com/groups/chat/groups_chat/config/bootstrap/SystemBootstrapEnvironment.java#L24-L29)) |
| `BOOTSTRAP_INSTANCE_NAME` | Variável de ambiente | Leitura direta com `System.getenv` ([SystemBootstrapEnvironment.java:13-16](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/java/com/groups/chat/groups_chat/config/bootstrap/SystemBootstrapEnvironment.java#L13-L16)) | Nome inicial da instância ([SystemBootstrapEnvironment.java:24-29](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/java/com/groups/chat/groups_chat/config/bootstrap/SystemBootstrapEnvironment.java#L24-L29)) |

As três variáveis de bootstrap são exigidas na primeira execução pelo fluxo documentado; depois que a instância atinge `READY`, alterar ou remover esses valores não redefine conta ou configurações persistidas ([README.md:21-23](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/README.md#L21-L23)).

Não há propriedades `spring.datasource.*` explícitas em `application.properties`. Também não há propriedades `spring.data.redis.*` ou equivalentes declaradas nesse arquivo ([application.properties:1-2](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/resources/application.properties#L1-L2)).

Sources: [application.properties:1-2](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/resources/application.properties#L1-L2), [SystemBootstrapEnvironment.java:13-30](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/java/com/groups/chat/groups_chat/config/bootstrap/SystemBootstrapEnvironment.java#L13-L30), [InstanceController.java:41-46](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/java/com/groups/chat/groups_chat/controller/instance/InstanceController.java#L41-L46), [InstanceController.java:108-120](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/java/com/groups/chat/groups_chat/controller/instance/InstanceController.java#L108-L120), [README.md:21-36](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/README.md#L21-L36)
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

O projeto usa Spring Boot 4.2.0 como parent e configura Java 25 e `maven.compiler.release=25`; o Maven Enforcer exige Java no intervalo `[25,26)` durante `validate` ([pom.xml:7-22](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/pom.xml#L7-L22), [pom.xml:201-224](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/pom.xml#L201-L224)). O mesmo Enforcer exige Maven 3.10.1 ou superior ([pom.xml:217-219](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/pom.xml#L217-L219)).

Os pré-requisitos documentados são Java 25 com `JAVA_HOME` apontando para essa instalação e Docker com suporte a Compose; Node.js 24 é necessário somente ao usar o hook local opcional de Commitlint ([README.md:11-17](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/README.md#L11-L17)). O Maven Wrapper é usado pela documentação e pelos comandos, portanto não é necessário instalar Maven separadamente ([README.md:17](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/README.md#L17)).

Para preparar o bootstrap na primeira execução, defina as três variáveis de ambiente e execute o servidor:

```bash
export BOOTSTRAP_MASTER_USERNAME=master
export BOOTSTRAP_MASTER_PASSWORD='replace-with-a-long-unique-password'
export BOOTSTRAP_INSTANCE_NAME='My Groups Chat'
./mvnw spring-boot:run
```

Esse bloco reproduz exatamente as instruções documentadas ([README.md:25-30](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/README.md#L25-L30)). O README também orienta operar os serviços Compose explicitamente com `docker compose up -d` e `docker compose down`, ao passo que a integração Spring Boot Docker Compose pode iniciá-los automaticamente ([README.md:70-71](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/README.md#L70-L71)).

Os comandos de build e qualidade documentados incluem:

| Tarefa | Comando | Garantia declarada |
|---|---|---|
| Aplicar formatação | `./mvnw spotless:apply` | Aplica o formato Java configurado ([README.md:73-77](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/README.md#L73-L77)) |
| Validar | `./mvnw validate` | Executa verificações Java/Maven, formatação e análise estática ([README.md:76-77](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/README.md#L76-L77)) |
| Executar testes unitários | `./mvnw test` | Maven Surefire inclui `**/*Test.java` ([pom.xml:307-315](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/pom.xml#L307-L315)); o README descreve esses testes como unitários ([README.md:78-80](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/README.md#L78-L80)) |
| Verificar tudo | `./mvnw verify` | Executa todas as verificações, testes de integração, cobertura e build ([README.md:79](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/README.md#L79)) |
| Apenas integração | `./mvnw verify -DskipUnitTests=true` | Executa os testes de integração sem os testes unitários ([README.md:80](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/README.md#L80)) |

Os testes de integração usam Testcontainers e exigem acesso ao daemon Docker; os artefatos de build e relatórios ficam em `target/` ([README.md:83-84](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/README.md#L83-L84)).

Sources: [pom.xml:7-22](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/pom.xml#L7-L22), [pom.xml:201-224](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/pom.xml#L201-L224), [pom.xml:307-324](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/pom.xml#L307-L324), [README.md:11-17](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/README.md#L11-L17), [README.md:25-36](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/README.md#L25-L36), [README.md:70-84](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/README.md#L70-L84)
<!-- END:AUTOGEN groups-chat-api_07_configuracao-e-execucao_build-e-inicializacao -->

---
