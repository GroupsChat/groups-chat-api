-- V11__create_users_table: Tabela de usuários para Spring Security e autenticação JWT
-- Criada para suppor a SecurityConfig que exige authentication em endpoints protegidos

CREATE TABLE users (
    id UUID PRIMARY KEY DEFAULT uuidv7(),
    username VARCHAR(100) NOT NULL UNIQUE,
    password_hash VARCHAR(255) NOT NULL,
    email VARCHAR(255),
    is_active BOOLEAN DEFAULT TRUE,
    created_at TIMESTAMP DEFAULT NOW(),
    last_login TIMESTAMP
);

-- Índices para performance de login e queries de auth
CREATE INDEX IF NOT EXISTS idx_users_username ON users(username);
CREATE INDEX IF NOT EXISTS idx_users_active ON users(is_active) WHERE is_active = TRUE;

-- Comentário
COMMENT ON TABLE users IS 'Usuários do sistema (autenticação JWT + Spring Security)';
COMMENT ON COLUMN users.password_hash IS 'Hash da senha (SHA256)';
COMMENT ON COLUMN users.is_active IS 'Se a conta está ativa para login';