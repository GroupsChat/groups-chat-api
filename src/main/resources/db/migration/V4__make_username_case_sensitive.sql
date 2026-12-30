ALTER TABLE users DROP CONSTRAINT users_instance_username_unique;
ALTER TABLE users DROP COLUMN username_canonical;
ALTER TABLE users ADD CONSTRAINT users_instance_username_unique UNIQUE (instance_id, username);
ALTER TABLE users ADD CONSTRAINT users_username_format_check CHECK (username ~ '^[A-Za-z0-9]{3,32}$');
