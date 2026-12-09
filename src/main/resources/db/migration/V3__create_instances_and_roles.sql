-- V2__create_instances_and_roles: Tabela instances com UUIDv7 + roles + membership
CREATE EXTENSION IF NOT EXISTS "pgcrypto";

-- Tabela instances com UUIDv7 nativo
CREATE TABLE instances (
    id UUID PRIMARY KEY DEFAULT uuidv7(),
    name VARCHAR(255) NOT NULL,
    description TEXT,
    created_at TIMESTAMP DEFAULT NOW(),
    updated_at TIMESTAMP DEFAULT NOW()
);

-- Add Discord-specific columns
ALTER TABLE instances ADD COLUMN IF NOT EXISTS slug VARCHAR(255) UNIQUE NOT NULL;
ALTER TABLE instances ADD COLUMN IF NOT EXISTS is_public BOOLEAN DEFAULT FALSE;
ALTER TABLE instances ADD COLUMN IF NOT EXISTS owner_id UUID REFERENCES users(id);
ALTER TABLE instances ADD COLUMN IF NOT EXISTS topic TEXT;

-- Tabela roles (permissions per instance)
CREATE TABLE roles (
    id UUID PRIMARY KEY DEFAULT uuidv7(),
    instance_id UUID REFERENCES instances(id) ON DELETE CASCADE,
    name VARCHAR(255) NOT NULL,
    color VARCHAR(7),
    position INTEGER DEFAULT 0,
    is_manageable BOOLEAN DEFAULT TRUE,
    created_at TIMESTAMP DEFAULT NOW()
);

-- Tabela instance_members (users in instances with roles)
CREATE TABLE instance_members (
    user_id UUID REFERENCES users(id) ON DELETE CASCADE,
    instance_id UUID REFERENCES instances(id) ON DELETE CASCADE,
    role_id UUID REFERENCES roles(id) ON DELETE SET DEFAULT,
    joined_at TIMESTAMP DEFAULT NOW(),
    is_muted BOOLEAN DEFAULT FALSE,
    is_deafened BOOLEAN DEFAULT FALSE,
    PRIMARY KEY (user_id, instance_id)
);

-- Indices for performance
CREATE INDEX IF NOT EXISTS idx_instances_slug ON instances(slug);
CREATE INDEX IF NOT EXISTS idx_instances_owner ON instances(owner_id);
CREATE INDEX IF NOT EXISTS idx_roles_instance ON roles(instance_id);
CREATE INDEX IF NOT EXISTS idx_instance_members_instance ON instance_members(instance_id);
CREATE INDEX IF NOT EXISTS idx_instance_members_user ON instance_members(user_id);

-- Migrate/seed existing data if instances already had data
-- UPDATE instances SET slug = lower(replace(name, ' ', '-')) WHERE slug IS NULL;

COMMENT ON TABLE instances IS 'Instâncias/salas de chat com UUIDv7';
COMMENT ON COLUMN instances.slug IS 'Identificador amigável para URLs';
COMMENT ON COLUMN instances.is_public IS 'Se a instância é visível para não-membros';
COMMENT ON TABLE roles IS 'Funções/permissões dentro de uma instância';
COMMENT ON TABLE instance_members IS 'Membresia de usuários em instâncias';