CREATE TABLE bootstrap_lock (
    lock_key SMALLINT PRIMARY KEY,
    CONSTRAINT bootstrap_lock_singleton CHECK (lock_key = 1)
);

INSERT INTO bootstrap_lock (lock_key) VALUES (1);

ALTER TABLE instances
    ADD COLUMN singleton_key SMALLINT NOT NULL DEFAULT 1,
    ADD CONSTRAINT instances_singleton_key_check CHECK (singleton_key = 1),
    ADD CONSTRAINT instances_singleton_key_unique UNIQUE (singleton_key);

CREATE TABLE users (
    id UUID PRIMARY KEY,
    instance_id UUID NOT NULL,
    username VARCHAR(32) NOT NULL,
    username_canonical VARCHAR(32) NOT NULL,
    password_hash VARCHAR(255) NOT NULL,
    role VARCHAR(20) NOT NULL,
    status VARCHAR(20) NOT NULL,
    created_at TIMESTAMP WITHOUT TIME ZONE NOT NULL,
    CONSTRAINT users_instance_fk
        FOREIGN KEY (instance_id) REFERENCES instances (id) ON DELETE CASCADE,
    CONSTRAINT users_role_check
        CHECK (role IN ('MASTER', 'ADMIN', 'MEMBER')),
    CONSTRAINT users_status_check
        CHECK (status IN ('ACTIVE', 'PENDING', 'DISABLED')),
    CONSTRAINT users_instance_username_unique
        UNIQUE (instance_id, username_canonical),
    CONSTRAINT users_instance_id_unique
        UNIQUE (instance_id, id)
);

CREATE UNIQUE INDEX users_one_master_per_instance
    ON users (instance_id)
    WHERE role = 'MASTER';

ALTER TABLE instances
    ADD COLUMN owner_user_id UUID;

ALTER TABLE instances
    ADD CONSTRAINT instances_owner_user_fk
        FOREIGN KEY (id, owner_user_id) REFERENCES users (instance_id, id),
    ADD CONSTRAINT instances_ready_owner_check
        CHECK (status <> 'READY' OR owner_user_id IS NOT NULL);

CREATE TABLE auth_sessions (
    id UUID PRIMARY KEY,
    user_id UUID NOT NULL,
    device_name VARCHAR(100),
    created_at TIMESTAMP WITHOUT TIME ZONE NOT NULL,
    last_seen_at TIMESTAMP WITHOUT TIME ZONE NOT NULL,
    expires_at TIMESTAMP WITHOUT TIME ZONE NOT NULL,
    revoked_at TIMESTAMP WITHOUT TIME ZONE,
    access_token_hash VARCHAR(64) NOT NULL UNIQUE,
    access_expires_at TIMESTAMP WITHOUT TIME ZONE NOT NULL,
    refresh_token_hash VARCHAR(64) NOT NULL UNIQUE,
    refresh_expires_at TIMESTAMP WITHOUT TIME ZONE NOT NULL,
    CONSTRAINT auth_sessions_user_fk
        FOREIGN KEY (user_id) REFERENCES users (id) ON DELETE CASCADE
);

CREATE INDEX auth_sessions_user_id_idx ON auth_sessions (user_id);

CREATE TABLE auth_refresh_history (
    id UUID PRIMARY KEY,
    session_id UUID NOT NULL,
    token_hash VARCHAR(64) NOT NULL UNIQUE,
    used_at TIMESTAMP WITHOUT TIME ZONE NOT NULL,
    CONSTRAINT auth_refresh_history_session_fk
        FOREIGN KEY (session_id) REFERENCES auth_sessions (id) ON DELETE CASCADE
);

CREATE INDEX auth_refresh_history_session_id_idx
    ON auth_refresh_history (session_id);

ALTER TABLE instance_settings
    ALTER COLUMN version TYPE BIGINT
        USING CASE
            WHEN version ~ '^[0-9]+$' THEN version::BIGINT
            ELSE 1
        END;
