<!-- PAGE_ID: groups-chat-api_02_bootstrap -->
<details>
<summary>📚 Arquivos-fonte relevantes</summary>

Os seguintes arquivos foram usados como contexto para gerar esta página:

- [GroupsChatApplication.java:13-19](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/java/com/groups/chat/groups_chat/GroupsChatApplication.java#L13-L19)
- [BootstrapRunner.java:16-25](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/java/com/groups/chat/groups_chat/config/bootstrap/BootstrapRunner.java#L16-L25)
- [BootstrapService.java:51-104](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/java/com/groups/chat/groups_chat/service/bootstrap/BootstrapService.java#L51-L104)
- [BootstrapEnvironment.java:10-16](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/java/com/groups/chat/groups_chat/config/bootstrap/BootstrapEnvironment.java#L10-L16)
- [SystemBootstrapEnvironment.java:12-30](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/java/com/groups/chat/groups_chat/config/bootstrap/SystemBootstrapEnvironment.java#L12-L30)
- [BootstrapInput.java:3-24](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/java/com/groups/chat/groups_chat/config/bootstrap/BootstrapInput.java#L3-L24)
- [BootstrapInputValidator.java:15-70](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/java/com/groups/chat/groups_chat/service/bootstrap/BootstrapInputValidator.java#L15-L70)
- [InstanceRepository.java:22-37](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/java/com/groups/chat/groups_chat/repository/InstanceRepository.java#L22-L37)
- [InstanceEntity.java:27-56](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/java/com/groups/chat/groups_chat/model/entity/InstanceEntity.java#L27-L56)
- [InstanceSettingsEntity.java:31-79](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/java/com/groups/chat/groups_chat/model/entity/InstanceSettingsEntity.java#L31-L79)
- [UserEntity.java:27-72](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/java/com/groups/chat/groups_chat/model/entity/UserEntity.java#L27-L72)
- [V2__create_identity_and_session_storage.sql:1-45](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/resources/db/migration/V2__create_identity_and_session_storage.sql#L1-L45)
- [BootstrapInputValidatorTest.java:26-133](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/test/java/com/groups/chat/groups_chat/service/bootstrap/BootstrapInputValidatorTest.java#L26-L133)
- [GroupsChatApplicationIT.java:113-142](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/test/java/com/groups/chat/groups_chat/integration/GroupsChatApplicationIT.java#L113-L142)

</details>

# Inicialização e bootstrap

> **Related Pages**: [[Visão geral|01-visao-geral.md]], [[Descoberta e configurações da instância|03-instancia.md]]

---

<!-- BEGIN:AUTOGEN groups-chat-api_02_bootstrap_caminho-de-inicializacao -->
## Caminho de inicialização

O ponto de entrada inicia o contexto Spring Boot chamando `SpringApplication.run(GroupsChatApplication.class, args)` ([GroupsChatApplication.java:13-19](https://github.com/GroupsChat/groups-chat-api/blob/5f30b804e9ac64c1fba816813e7cb6b4fc604f40/src/main/java/com/groups/chat/groups_chat/GroupsChatApplication.java#L13-L19)). Depois que o contexto da aplicação foi montado, `BootstrapRunner` implementa `ApplicationRunner` e delega o ciclo de inicialização a `BootstrapService.initialize()` ([BootstrapRunner.java:16-25](https://github.com/GroupsChat/groups-chat-api/blob/5f30b804e9ac64c1fba816813e7cb6b4fc604f40/src/main/java/com/groups/chat/groups_chat/config/bootstrap/BootstrapRunner.java#L16-L25)).

`BootstrapService.initialize()` é transacional: antes de verificar ou criar estado, ele tenta obter com `FOR UPDATE` a linha singleton de coordenação `bootstrap_lock` ([BootstrapService.java:51-56](https://github.com/GroupsChat/groups-chat-api/blob/5f30b804e9ac64c1fba816813e7cb6b4fc604f40/src/main/java/com/groups/chat/groups_chat/service/bootstrap/BootstrapService.java#L51-L56), [InstanceRepository.java:27-37](https://github.com/GroupsChat/groups-chat-api/blob/5f30b804e9ac64c1fba816813e7cb6b4fc604f40/src/main/java/com/groups/chat/groups_chat/repository/InstanceRepository.java#L27-L37)). A migração cria essa linha como `lock_key = 1` e impõe que apenas esse valor seja permitido ([V2__create_identity_and_session_storage.sql:1-11](https://github.com/GroupsChat/groups-chat-api/blob/5f30b804e9ac64c1fba816813e7cb6b4fc604f40/src/main/resources/db/migration/V2__create_identity_and_session_storage.sql#L1-L11)).

Em seguida, o serviço procura a primeira instância persistida. Se nenhuma instância existir, valida a entrada fornecida pelo ambiente e inicia a criação. Se existir uma instância, verifica que ela está em `READY`, possui configurações e possui como proprietário um usuário MASTER ativo associado à mesma instância; somente nesse caso termina sem releitura dos valores de bootstrap ([BootstrapService.java:56-79](https://github.com/GroupsChat/groups-chat-api/blob/5f30b804e9ac64c1fba816813e7cb6b4fc604f40/src/main/java/com/groups/chat/groups_chat/service/bootstrap/BootstrapService.java#L56-L79)). Qualquer estado persistido diferente desses requisitos faz o startup lançar `IllegalStateException("O estado persistido do bootstrap está incompleto")`, sem tentativa de reparar parcialmente os dados ([BootstrapService.java:65-76](https://github.com/GroupsChat/groups-chat-api/blob/5f30b804e9ac64c1fba816813e7cb6b4fc604f40/src/main/java/com/groups/chat/groups_chat/service/bootstrap/BootstrapService.java#L65-L76)).

Na primeira inicialização, `BootstrapService` obtém os três valores por `BootstrapEnvironment.read()` e os entrega ao mesmo validador; em uma instância já persistida, o retorno antecipado ocorre depois da verificação do estado e não faz uma nova leitura desses valores ([BootstrapService.java:51-76](https://github.com/GroupsChat/groups-chat-api/blob/5f30b804e9ac64c1fba816813e7cb6b4fc604f40/src/main/java/com/groups/chat/groups_chat/service/bootstrap/BootstrapService.java#L51-L76)). A implementação de produção resolve esses valores pelo Spring `Environment`, que recebe as propriedades de `application.properties` e pode receber também um arquivo `.env` opcional ([SystemBootstrapEnvironment.java:13-36](https://github.com/GroupsChat/groups-chat-api/blob/5f30b804e9ac64c1fba816813e7cb6b4fc604f40/src/main/java/com/groups/chat/groups_chat/config/bootstrap/SystemBootstrapEnvironment.java#L13-L36), [application.properties:3-6](https://github.com/GroupsChat/groups-chat-api/blob/5f30b804e9ac64c1fba816813e7cb6b4fc604f40/src/main/resources/application.properties#L3-L6)).

```mermaid
sequenceDiagram
    participant Boot as Aplicação
    participant Runner as BootstrapRunner
    participant Service as BootstrapService
    participant DB as Banco de dados

    Boot->>Runner: Montar contexto
    Runner->>Service: initialize()
    activate Service
    Service->>DB: Travar bootstrap_lock
    DB-->>Service: Linha ou ausência
    Service->>DB: Buscar instância
    DB-->>Service: Instância existente ou vazio
    alt Instância já pronta
        Service->>DB: Verificar configurações e proprietário MASTER ativo
        DB-->>Service: Estado verificável
        Service-->>Runner: Retornar
    else Primeira inicialização
        Service->>Service: Ler e validar entrada
        Service->>DB: Criar instância, configurações e MASTER
        DB-->>Service: Persistência concluída
        Service-->>Runner: Concluir
    else Estado incompleto
        Service-->>Runner: Lançar IllegalStateException
    end
    deactivate Service
```

```mermaid
graph TD
    A["SpringApplication inicia"] --> B["Montar contexto"]
    B --> C["Executar BootstrapRunner"]
    C --> D["BootstrapService.initialize"]
    D --> E{"Linha bootstrap_lock existe?"}
    E -->|"Não"| F["Falha de startup"]
    E -->|"Sim"| G{"Instância existe?"}
    G -->|"Não"| H["Validar entrada"]
    H --> I{"Entrada válida?"}
    I -->|"Não"| F
    I -->|"Sim"| J["Provisionar estado"]
    J --> K["Marcar READY"]
    G -->|"Sim"| L{"Estado completo?"}
    L -->|"Não"| F
    L -->|"Sim"| M["Reutilizar estado persistido"]
```

**Incerteza de análise versus execução:** o fluxo acima é confirmado pelo código estático e pela anotação `@Transactional`; ele não demonstra por si só o comportamento de um processo real em concorrência ou a ocorrência efetiva de commit/rollback em uma implantação específica. O teste de integração demonstra criação e idempotência em um PostgreSQL iniciado por Testcontainers, mas não foi executado nesta fase ([GroupsChatApplicationIT.java:113-142](https://github.com/GroupsChat/groups-chat-api/blob/5f30b804e9ac64c1fba816813e7cb6b4fc604f40/src/test/java/com/groups/chat/groups_chat/integration/GroupsChatApplicationIT.java#L113-L142)).

Source: [GroupsChatApplication.java:13-19](https://github.com/GroupsChat/groups-chat-api/blob/5f30b804e9ac64c1fba816813e7cb6b4fc604f40/src/main/java/com/groups/chat/groups_chat/GroupsChatApplication.java#L13-L19), [BootstrapRunner.java:16-25](https://github.com/GroupsChat/groups-chat-api/blob/5f30b804e9ac64c1fba816813e7cb6b4fc604f40/src/main/java/com/groups/chat/groups_chat/config/bootstrap/BootstrapRunner.java#L16-L25), [BootstrapService.java:51-76](https://github.com/GroupsChat/groups-chat-api/blob/5f30b804e9ac64c1fba816813e7cb6b4fc604f40/src/main/java/com/groups/chat/groups_chat/service/bootstrap/BootstrapService.java#L51-L76), [InstanceRepository.java:22-37](https://github.com/GroupsChat/groups-chat-api/blob/5f30b804e9ac64c1fba816813e7cb6b4fc604f40/src/main/java/com/groups/chat/groups_chat/repository/InstanceRepository.java#L22-L37), [GroupsChatApplicationIT.java:113-142](https://github.com/GroupsChat/groups-chat-api/blob/5f30b804e9ac64c1fba816813e7cb6b4fc604f40/src/test/java/com/groups/chat/groups_chat/integration/GroupsChatApplicationIT.java#L113-L142)
<!-- END:AUTOGEN groups-chat-api_02_bootstrap_caminho-de-inicializacao -->

---

<!-- BEGIN:AUTOGEN groups-chat-api_02_bootstrap_entrada-e-validacao -->
## Entrada e validação

`BootstrapEnvironment` abstrai a origem dos valores e exige apenas que uma implementação devolva um `BootstrapInput` ([BootstrapEnvironment.java:10-16](https://github.com/GroupsChat/groups-chat-api/blob/5f30b804e9ac64c1fba816813e7cb6b4fc604f40/src/main/java/com/groups/chat/groups_chat/config/bootstrap/BootstrapEnvironment.java#L10-L16)). Em produção, `SystemBootstrapEnvironment` injeta o Spring `Environment` e lê as três propriedades `groups-chat.bootstrap.master-username`, `groups-chat.bootstrap.master-password` e `groups-chat.bootstrap.instance-name` ([SystemBootstrapEnvironment.java:13-36](https://github.com/GroupsChat/groups-chat-api/blob/5f30b804e9ac64c1fba816813e7cb6b4fc604f40/src/main/java/com/groups/chat/groups_chat/config/bootstrap/SystemBootstrapEnvironment.java#L13-L36)). Essas propriedades são definidas em `application.properties` por placeholders de `BOOTSTRAP_MASTER_USERNAME`, `BOOTSTRAP_MASTER_PASSWORD` e `BOOTSTRAP_INSTANCE_NAME`; o arquivo também importa opcionalmente o `.env` como propriedades com `spring.config.import=optional:file:.env[.properties]` ([application.properties:3-6](https://github.com/GroupsChat/groups-chat-api/blob/5f30b804e9ac64c1fba816813e7cb6b4fc604f40/src/main/resources/application.properties#L3-L6)). Assim, o valor efetivo pode vir das fontes resolvidas pelo Spring `Environment`, por exemplo `application.properties`, o `.env` opcional ou variáveis de ambiente; o resultado é colocado no `BootstrapInput`, cuja representação textual sempre substitui a senha por `[REDACTED]` ([BootstrapInput.java:3-24](https://github.com/GroupsChat/groups-chat-api/blob/5f30b804e9ac64c1fba816813e7cb6b4fc604f40/src/main/java/com/groups/chat/groups_chat/config/bootstrap/BootstrapInput.java#L3-L24)).

| Campo | Entrada | Validação implementada |
|---|---|---|
| Usuário MASTER | propriedade `groups-chat.bootstrap.master-username` | Exige 3 a 32 caracteres ASCII compostos por letras, números, `_`, `-` ou `.`; no retorno, transforma a string em minúsculas com `Locale.ROOT` ([BootstrapInputValidator.java:17-42](https://github.com/GroupsChat/groups-chat-api/blob/5f30b804e9ac64c1fba816813e7cb6b4fc604f40/src/main/java/com/groups/chat/groups_chat/service/bootstrap/BootstrapInputValidator.java#L17-L42), [BootstrapInputValidator.java:66-69](https://github.com/GroupsChat/groups-chat-api/blob/5f30b804e9ac64c1fba816813e7cb6b4fc604f40/src/main/java/com/groups/chat/groups_chat/service/bootstrap/BootstrapInputValidator.java#L66-L69)) |
| Senha MASTER | propriedade `groups-chat.bootstrap.master-password` | Não aceita `null`; exige entre 15 e 1024 pontos de código Unicode, sem remover espaços ou outros caracteres ([BootstrapInputValidator.java:44-52](https://github.com/GroupsChat/groups-chat-api/blob/5f30b804e9ac64c1fba816813e7cb6b4fc604f40/src/main/java/com/groups/chat/groups_chat/service/bootstrap/BootstrapInputValidator.java#L44-L52)) |
| Nome da instância | propriedade `groups-chat.bootstrap.instance-name` | Não aceita `null`, vazio ou somente espaços; exige no máximo 100 pontos de código e rejeita caracteres de controle ([BootstrapInputValidator.java:54-64](https://github.com/GroupsChat/groups-chat-api/blob/5f30b804e9ac64c1fba816813e7cb6b4fc604f40/src/main/java/com/groups/chat/groups_chat/service/bootstrap/BootstrapInputValidator.java#L54-L64)) |

O validador devolve um novo `BootstrapInput` com o usuário canonicalizado, mas preserva literalmente a senha e o nome da instância ([BootstrapInputValidator.java:66-69](https://github.com/GroupsChat/groups-chat-api/blob/5f30b804e9ac64c1fba816813e7cb6b4fc604f40/src/main/java/com/groups/chat/groups_chat/service/bootstrap/BootstrapInputValidator.java#L66-L69)). Quando um placeholder não encontra variável ou arquivo `.env`, a propriedade recebe a string vazia definida por `:` em `application.properties`; o validador então rejeita o usuário ou a senha em branco e o nome vazio/composto só por espaços, preservando o mesmo contrato de falha antes da persistência ([application.properties:3-6](https://github.com/GroupsChat/groups-chat-api/blob/5f30b804e9ac64c1fba816813e7cb6b4fc604f40/src/main/resources/application.properties#L3-L6), [BootstrapInputValidator.java:38-64](https://github.com/GroupsChat/groups-chat-api/blob/5f30b804e9ac64c1fba816813e7cb6b4fc604f40/src/main/java/com/groups/chat/groups_chat/service/bootstrap/BootstrapInputValidator.java#L38-L64)). Falhas lançam `InvalidBootstrapInputException`, sem incluir os valores inválidos na mensagem; essa classe é uma `IllegalArgumentException` dedicada ([InvalidBootstrapInputException.java:9-18](https://github.com/GroupsChat/groups-chat-api/blob/5f30b804e9ac64c1fba816813e7cb6b4fc604f40/src/main/java/com/groups/chat/groups_chat/service/bootstrap/InvalidBootstrapInputException.java#L9-L18)).

Os testes unitários cobrem limites de usuário e senha, preservação de espaços, nome máximo de 100 caracteres e redação da senha em `toString()` ([BootstrapInputValidatorTest.java:26-133](https://github.com/GroupsChat/groups-chat-api/blob/5f30b804e9ac64c1fba816813e7cb6b4fc604f40/src/test/java/com/groups/chat/groups_chat/service/bootstrap/BootstrapInputValidatorTest.java#L26-L133)). `SystemBootstrapEnvironmentTest` também verifica que o adaptador resolve as três propriedades pelo Spring `Environment` usando a configuração da aplicação ([SystemBootstrapEnvironmentTest.java:11-26](https://github.com/GroupsChat/groups-chat-api/blob/5f30b804e9ac64c1fba816813e7cb6b4fc604f40/src/test/java/com/groups/chat/groups_chat/config/bootstrap/SystemBootstrapEnvironmentTest.java#L11-L26)).

Source: [SystemBootstrapEnvironment.java:13-37](https://github.com/GroupsChat/groups-chat-api/blob/5f30b804e9ac64c1fba816813e7cb6b4fc604f40/src/main/java/com/groups/chat/groups_chat/config/bootstrap/SystemBootstrapEnvironment.java#L13-L37), [BootstrapInput.java:3-24](https://github.com/GroupsChat/groups-chat-api/blob/5f30b804e9ac64c1fba816813e7cb6b4fc604f40/src/main/java/com/groups/chat/groups_chat/config/bootstrap/BootstrapInput.java#L3-L24), [BootstrapInputValidator.java:15-69](https://github.com/GroupsChat/groups-chat-api/blob/5f30b804e9ac64c1fba816813e7cb6b4fc604f40/src/main/java/com/groups/chat/groups_chat/service/bootstrap/BootstrapInputValidator.java#L15-L69), [BootstrapInputValidatorTest.java:26-133](https://github.com/GroupsChat/groups-chat-api/blob/5f30b804e9ac64c1fba816813e7cb6b4fc604f40/src/test/java/com/groups/chat/groups_chat/service/bootstrap/BootstrapInputValidatorTest.java#L26-L133), [SystemBootstrapEnvironmentTest.java:11-26](https://github.com/GroupsChat/groups-chat-api/blob/5f30b804e9ac64c1fba816813e7cb6b4fc604f40/src/test/java/com/groups/chat/groups_chat/config/bootstrap/SystemBootstrapEnvironmentTest.java#L11-L26)
<!-- END:AUTOGEN groups-chat-api_02_bootstrap_entrada-e-validacao -->

---

<!-- BEGIN:AUTOGEN groups-chat-api_02_bootstrap_provisionamento-e-estado -->
## Provisionamento e estado

Após validar a entrada, o serviço começa uma transição persistida. Primeiro cria uma `InstanceEntity` com status `UNINITIALIZED` e usa `saveAndFlush` antes de criar as entidades dependentes ([BootstrapService.java:79-82](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/java/com/groups/chat/groups_chat/service/bootstrap/BootstrapService.java#L79-L82)). `InstanceStatus` tem exatamente dois estados implementados: `UNINITIALIZED` e `READY` ([InstanceStatus.java:9-13](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/java/com/groups/chat/groups_chat/model/enums/InstanceStatus.java#L9-L13)).

Em seguida, cria o usuário MASTER com o identificador da instância, usuário display e usuário canonical iguais ao valor validado, e com a senha original passada ao `PasswordEncoder`; o texto plano não é atribuído ao campo persistido ([BootstrapService.java:84-91](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/java/com/groups/chat/groups_chat/service/bootstrap/BootstrapService.java#L84-L91)). A entidade persiste o hash e marca tanto o papel quanto o estado como `MASTER` e `ACTIVE` ([UserEntity.java:39-56](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/java/com/groups/chat/groups_chat/model/entity/UserEntity.java#L39-L56)).

As configurações iniciais recebem o nome validado, descrição vazia, ícone nulo e a política `APPROVAL_REQUIRED` ([BootstrapService.java:93-99](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/java/com/groups/chat/groups_chat/service/bootstrap/BootstrapService.java#L93-L99)). `InstanceSettingsEntity` usa o identificador da instância como chave compartilhada e inicia sua versão como 1 em persistência; seu timestamp de atualização é preenchido no lifecycle JPA ([InstanceSettingsEntity.java:31-79](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/java/com/groups/chat/groups_chat/model/entity/InstanceSettingsEntity.java#L31-L79)).

Por fim, o serviço grava o UUID do MASTER como `ownerUserId` da instância e altera o status para `READY`; as duas alterações são feitas na mesma entidade antes de `save` ([BootstrapService.java:101-104](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/java/com/groups/chat/groups_chat/service/bootstrap/BootstrapService.java#L101-L104)). A migração reforça no banco que a instância é singleton, que existe somente um MASTER por instância e que uma instância `READY` deve possuir `owner_user_id` ([V2__create_identity_and_session_storage.sql:8-45](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/resources/db/migration/V2__create_identity_and_session_storage.sql#L8-L45)).

```mermaid
stateDiagram-v2
    [*] --> UNINITIALIZED : Criar instância
    UNINITIALIZED --> READY : Salvar proprietário MASTER
    READY --> READY : Reinicialização válida
    READY --> [*]
```

```mermaid
sequenceDiagram
    participant Service as BootstrapService
    participant Instance as InstanceRepository
    participant User as UserRepository
    participant Settings as InstanceSettingsRepository
    participant Encoder as PasswordEncoder

    Service->>Instance: saveAndFlush instância UNINITIALIZED
    Service->>Encoder: encode senha
    Encoder-->>Service: Hash
    Service->>User: saveAndFlush MASTER ACTIVE
    User-->>Service: Usuário persistido
    Service->>Settings: save configurações iniciais
    Settings-->>Service: Configurações persistidas
    Service->>Instance: salvar owner e READY
    Instance-->>Service: Instância pronta
```

**Incerteza de análise versus execução:** o estado final e os vínculos são evidenciados pelo código e pelo teste de integração, mas o commit da transação não foi observado nesta geração de documentação ([GroupsChatApplicationIT.java:113-127](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/test/java/com/groups/chat/groups_chat/integration/GroupsChatApplicationIT.java#L113-L127)). A transação declarada em `BootstrapService.initialize()` indica que os flushes, gravações e alteração final são destinados a uma unidade Spring/JPA; a efetiva visibilidade do commit em concorrência depende da configuração e do comportamento observado do banco em execução.

Source: [BootstrapService.java:79-104](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/java/com/groups/chat/groups_chat/service/bootstrap/BootstrapService.java#L79-L104), [InstanceStatus.java:9-13](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/java/com/groups/chat/groups_chat/model/enums/InstanceStatus.java#L9-L13), [UserEntity.java:39-56](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/java/com/groups/chat/groups_chat/model/entity/UserEntity.java#L39-L56), [InstanceSettingsEntity.java:31-79](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/java/com/groups/chat/groups_chat/model/entity/InstanceSettingsEntity.java#L31-L79), [V2__create_identity_and_session_storage.sql:8-45](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/main/resources/db/migration/V2__create_identity_and_session_storage.sql#L8-L45), [GroupsChatApplicationIT.java:113-127](https://github.com/GroupsChat/groups-chat-api/blob/bc93f03fe39e81703dec1a7ebcb13e37848ded42/src/test/java/com/groups/chat/groups_chat/integration/GroupsChatApplicationIT.java#L113-L127)
<!-- END:AUTOGEN groups-chat-api_02_bootstrap_provisionamento-e-estado -->

---
