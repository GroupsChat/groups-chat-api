<!-- PAGE_ID: groups-chat-api_08_testes-e-desenvolvimento -->
<details>
<summary>📚 Arquivos-fonte relevantes</summary>

Os seguintes arquivos foram usados como contexto para gerar esta página:

- [pom.xml:26-36](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/pom.xml#L26-L36)
- [BootstrapInputValidatorTest.java:10-133](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/test/java/com/groups/chat/groups_chat/service/bootstrap/BootstrapInputValidatorTest.java#L10-L133)
- [GroupsChatApplicationIT.java:55-557](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/test/java/com/groups/chat/groups_chat/integration/GroupsChatApplicationIT.java#L55-L557)
- [CONTRIBUTING.md:3-71](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/CONTRIBUTING.md#L3-L71)
- [ci.md:3-90](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/docs/development/ci.md#L3-L90)
- [reusable-quality.yml:9-29](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/.github/workflows/reusable-quality.yml#L9-L29)
- [reusable-tests.yml:9-52](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/.github/workflows/reusable-tests.yml#L9-L52)

</details>

# Testes e desenvolvimento

---

<!-- BEGIN:AUTOGEN groups-chat-api_08_testes-e-desenvolvimento_estrategia-e-cobertura -->
## Estratégia e cobertura atual

A base de testes é dividida em testes unitários com o sufixo `*Test` e testes de integração com o sufixo `*IT`. O Maven configura Surefire para incluir `**/*Test.java` e Failsafe para incluir `**/*IT.java`; o diretório de testes integra testes focados em `service/bootstrap` e testes transversais em `integration` ([pom.xml:306-335](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/pom.xml#L306-L335), [CONTRIBUTING.md:44-46](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/CONTRIBUTING.md#L44-L46)).

Os testes unitários encontrados cobrem diretamente a entrada de bootstrap. `BootstrapInputValidatorTest` verifica a grafia original do username e preservação da senha, limites de tamanho do username, caracteres inválidos, comprimento mínimo da senha, redação no diagnóstico e limites do nome da instância ([BootstrapInputValidatorTest.java:20-35](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/test/java/com/groups/chat/groups_chat/service/bootstrap/BootstrapInputValidatorTest.java#L20-L35), [BootstrapInputValidatorTest.java:38-66](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/test/java/com/groups/chat/groups_chat/service/bootstrap/BootstrapInputValidatorTest.java#L38-L66), [BootstrapInputValidatorTest.java:69-132](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/test/java/com/groups/chat/groups_chat/service/bootstrap/BootstrapInputValidatorTest.java#L69-L132)).

O teste de integração `GroupsChatApplicationIT` usa Spring Boot, MockMvc e um contêiner PostgreSQL gerenciado pelo Testcontainers. Ele instala propriedades dinâmicas da base e limpa dados e sessões antes de cada cenário ([GroupsChatApplicationIT.java:55-78](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/test/java/com/groups/chat/groups_chat/integration/GroupsChatApplicationIT.java#L55-L78), [GroupsChatApplicationIT.java:92-107](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/test/java/com/groups/chat/groups_chat/integration/GroupsChatApplicationIT.java#L92-L107)).

| Garantia coberta | Evidência no teste existente |
|---|---|
| Bootstrap cria instância pronta, configurações iniciais e usuário MASTER; uma segunda inicialização com entradas nulas não altera os registros existentes | ([GroupsChatApplicationIT.java:113-142](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/test/java/com/groups/chat/groups_chat/integration/GroupsChatApplicationIT.java#L113-L142)) |
| Descoberta pública não requer autenticação e reporta estado, protocolo e ausência de voice chat | ([GroupsChatApplicationIT.java:150-158](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/test/java/com/groups/chat/groups_chat/integration/GroupsChatApplicationIT.java#L150-L158)) |
| Registro segue a política de aprovação sem criar sessão; tentativas de login são limitadas pelo endereço remoto | ([GroupsChatApplicationIT.java:166-227](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/test/java/com/groups/chat/groups_chat/integration/GroupsChatApplicationIT.java#L166-L227)) |
| Configurações exigem usuário MASTER, rejeitam acesso anônimo e versões obsoletas, aceitam a versão atual e bloqueiam registro quando fechado | ([GroupsChatApplicationIT.java:235-315](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/test/java/com/groups/chat/groups_chat/integration/GroupsChatApplicationIT.java#L235-L315)) |
| Renovação rotaciona token e detecta reutilização; requisições concorrentes não podem ambas obter sucesso | ([GroupsChatApplicationIT.java:317-412](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/test/java/com/groups/chat/groups_chat/integration/GroupsChatApplicationIT.java#L317-L412)) |
| `logout-all` revoga apenas sessões do usuário autenticado; usuário MEMBER não lê nem altera configurações administrativas | ([GroupsChatApplicationIT.java:415-490](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/test/java/com/groups/chat/groups_chat/integration/GroupsChatApplicationIT.java#L415-L490)) |

JaCoCo prepara o agente para unitários e integração e gera o relatório combinado na fase `verify`, mas o projeto não define, no POM encontrado, limiar mínimo de cobertura ([pom.xml:278-304](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/pom.xml#L278-L304), [ci.md:40-42](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/docs/development/ci.md#L40-L42)). Não há evidência neste conjunto de testes para coberturas além dos cenários acima.

Sources: [BootstrapInputValidatorTest.java:10-133](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/test/java/com/groups/chat/groups_chat/service/bootstrap/BootstrapInputValidatorTest.java#L10-L133), [GroupsChatApplicationIT.java:55-557](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/test/java/com/groups/chat/groups_chat/integration/GroupsChatApplicationIT.java#L55-L557), [pom.xml:278-335](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/pom.xml#L278-L335)
<!-- END:AUTOGEN groups-chat-api_08_testes-e-desenvolvimento_estrategia-e-cobertura -->

---

<!-- BEGIN:AUTOGEN groups-chat-api_08_testes-e-desenvolvimento_comandos-de-qualidade -->
## Comandos de qualidade

Os comandos locais documentados são `./mvnw validate`, `./mvnw test`, `./mvnw verify` e `./mvnw spotless:apply`. `validate` aplica os requisitos de ambiente, formatação e análise estática; `test` executa `*Test`; `verify` reúne validação, testes unitários, testes `*IT`, cobertura JaCoCo e empacotamento ([CONTRIBUTING.md:34-52](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/CONTRIBUTING.md#L34-L52), [ci.md:30-42](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/docs/development/ci.md#L30-L42)).

O POM exige Java entre 25 (inclusive) e 26 (exclusive), exige Maven 3.10.1 ou superior e executa Spotless, Checkstyle e Enforcer na fase `validate`. Surefire inclui `*Test`, Failsafe inclui `*IT`, e JaCoCo prepara cobertura compartilhada para ambos ([pom.xml:201-277](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/pom.xml#L201-L277), [pom.xml:278-335](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/pom.xml#L278-L335)).

```mermaid
graph TD
    A["Push ou Pull Request"] --> B["Validação de commits"]
    A --> C["Qualidade Java"]
    C --> D["Java 25 e Maven validate"]
    B --> E{"Pull Request?"}
    E -->|"Não"| F["Branch finalizado"]
    E -->|"Sim"| G["./mvnw verify"]
    D --> G
    G --> H["Relatórios Surefire"]
    G --> I["Relatórios Failsafe"]
    G --> J["Cobertura JaCoCo"]
    G --> K["Pacote JAR"]
    K --> L["CI Gate"]
```

O workflow de qualidade usa Java Temurin 25 e executa `./mvnw -B -ntp validate`; o workflow de testes usa a mesma versão e executa `./mvnw -B -ntp verify`, enviando relatórios Surefire, Failsafe e JaCoCo e o JAR gerado como artefatos por 14 dias ([reusable-quality.yml:20-29](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/.github/workflows/reusable-quality.yml#L20-L29), [reusable-tests.yml:20-52](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/.github/workflows/reusable-tests.yml#L20-L52)).

Em pull requests para `main`, o CI Gate exige sucesso dos jobs de commits, qualidade e testes; o mesmo gate falha se qualquer resultado for falha, cancelamento ou ausência ([pull-request-ci.yml:30-61](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/.github/workflows/pull-request-ci.yml#L30-L61)).

Na máquina local, testes de integração exigem acesso ao daemon Docker; `./mvnw verify -DskipUnitTests=true` executa os testes de integração sem unitários ([ci.md:76-80](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/docs/development/ci.md#L76-L80), [ci.md:34-38](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/docs/development/ci.md#L34-L38)).

Sources: [pom.xml:201-335](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/pom.xml#L201-L335), [reusable-quality.yml:20-29](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/.github/workflows/reusable-quality.yml#L20-L29), [reusable-tests.yml:20-52](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/.github/workflows/reusable-tests.yml#L20-L52)
<!-- END:AUTOGEN groups-chat-api_08_testes-e-desenvolvimento_comandos-de-qualidade -->

---

<!-- BEGIN:AUTOGEN groups-chat-api_08_testes-e-desenvolvimento_contribuicao -->
## Contribuição

O fluxo informado é GitHub Flow: `main` é o único branch permanente e alterações chegam por pull request com squash merge. Branches temporários devem usar prefixos como `feat/`, `fix/`, `docs/` e `test/`; nomes de branch, commits e títulos de pull request são escritos em inglês ([CONTRIBUTING.md:3-13](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/CONTRIBUTING.md#L3-L13)).

Commits e títulos de pull request seguem Conventional Commits. O tipo pode ser, entre outros, `feat`, `fix`, `docs`, `test` ou `ci`, e uma mudança incompatível usa `!`; o CI valida todos os commits introduzidos por uma branch ou PR, não apenas o último ([CONTRIBUTING.md:15-32](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/CONTRIBUTING.md#L15-L32), [reusable-commits.yml:34-77](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/.github/workflows/reusable-commits.yml#L34-L77)).

Antes de abrir ou atualizar um pull request, a documentação recomenda executar `validate`, `test` e `verify`, além de aplicar o formatador com `spotless:apply` ([CONTRIBUTING.md:34-52](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/CONTRIBUTING.md#L34-L52)). O hook local opcional instala Commitlint isoladamente e aponta `core.hooksPath` para `.githooks`; GitHub Actions permanece como validação autoritativa ([CONTRIBUTING.md:54-63](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/CONTRIBUTING.md#L54-L63)).

Os requisitos descritos para PRs incluem manter o diff focado, documentar validação no template, não versionar segredos, arquivos locais de ambiente ou `target/`, resolver conversas e atualizar o branch com `main` quando exigido. Só é permitido merge quando o `CI Gate` sucede ([CONTRIBUTING.md:65-71](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/CONTRIBUTING.md#L65-L71)).

Os requisitos documentados do ruleset exigem pull request, status `CI Gate`, branch atualizado, conversas resolvidas e histórico linear; também bloqueiam force pushes e exclusões. A configuração de merge permite apenas squash, usa o título do PR como título do squash e ativa exclusão automática do branch após merge ([ci.md:55-62](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/docs/development/ci.md#L55-L62)).

Sources: [CONTRIBUTING.md:3-71](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/CONTRIBUTING.md#L3-L71), [reusable-commits.yml:34-77](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/.github/workflows/reusable-commits.yml#L34-L77), [ci.md:55-62](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/docs/development/ci.md#L55-L62)
<!-- END:AUTOGEN groups-chat-api_08_testes-e-desenvolvimento_contribuicao -->

---
