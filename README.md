# Groups Chat API

Groups Chat API is the self-hosted application server for Groups Chat. The backend is a
Spring Boot modular monolith that uses PostgreSQL as its source of truth and can use Redis
for transient coordination as the product evolves.

The current repository contains the application foundation and its development and CI
contracts. Product modules are described in
[`docs/groups-chat-arquitetura-base-v1.md`](docs/groups-chat-arquitetura-base-v1.md).

## Prerequisites

- Java 25 with `JAVA_HOME` pointing to the Java 25 installation
- Docker with Compose support
- Node.js 24 only when using the optional local Commitlint hook

The project uses the Maven Wrapper, so a separate Maven installation is not required.

## Development

The server bootstraps its first instance and `MASTER` account from environment variables.
Provide them on the first run; after the instance reaches `READY`, changing or removing
these variables does not reset the stored account or settings.

```bash
export BOOTSTRAP_MASTER_USERNAME=master
export BOOTSTRAP_MASTER_PASSWORD='replace-with-a-long-unique-password'
export BOOTSTRAP_INSTANCE_NAME='My Groups Chat'
./mvnw spring-boot:run
```

Use a secret manager or equivalent protected configuration for deployments, and remove the
bootstrap password after initialization. For deployments behind a reverse proxy, configure
`GROUPS_CHAT_PUBLIC_API_URL` to the externally reachable API base URL so `/instance/info`
can advertise the correct API and realtime endpoints. Forwarded headers must be accepted
only from a trusted proxy.

The current server foundation implements bootstrap, local username/password authentication,
revocable sessions, instance settings and public instance discovery. The HTTP routes are:

- `POST /auth/register`, `POST /auth/login`, `POST /auth/refresh`, `POST /auth/logout`
- `GET /auth/me`, `GET /auth/sessions`, `DELETE /auth/sessions/{id}`,
  `POST /auth/logout-all`
- `GET /instance/info`, `GET /instance/settings`, `PATCH /instance/settings`

Registration follows the persisted `joinPolicy`; new instances default to
`APPROVAL_REQUIRED`. The desktop client, `/realtime` WebSocket, user approval workflows,
messaging and LiveKit integration are not implemented yet.

Authentication rate limits are process-local. Deployments with multiple API replicas should
also enforce shared limits at a trusted gateway until a shared limiter is introduced.

## Source structure

The Java application follows a layered MVC structure under
`com.groups.chat.groups_chat`:

- `controller`: HTTP controllers and API exception handling
- `dto`: request and response contracts, grouped by domain
- `service`: application/domain logic, grouped by feature
- `repository`: Spring Data persistence interfaces
- `model`: JPA entities, enums and shared model types
- `config`: Spring configuration and startup bootstrap wiring
- `security`: authenticated principal and HTTP token filter
- `exception`: shared application exceptions consumed by controllers/services

The test source tree uses `integration` for cross-layer integration tests and mirrors
production packages for focused unit tests.

Spring Boot's Docker Compose integration starts the services declared in `compose.yaml`.
To manage them explicitly, use `docker compose up -d` and `docker compose down`.

Useful commands:

```bash
./mvnw spotless:apply              # Apply Java formatting
./mvnw validate                    # Check Java/Maven, formatting, and static analysis
./mvnw test                        # Run unit tests (*Test)
./mvnw verify                      # Run all checks, integration tests, coverage, and build
./mvnw verify -DskipUnitTests=true # Run integration tests without unit tests
```

Integration tests use Testcontainers and require access to a Docker daemon. Build outputs
and reports are generated under `target/`.

## Contributing

See [`CONTRIBUTING.md`](CONTRIBUTING.md) for the branch, commit, pull request, and local
hook conventions. CI behavior and troubleshooting are documented in
[`docs/development/ci.md`](docs/development/ci.md).

## License

This project is licensed under the terms in [`LICENSE`](LICENSE).
