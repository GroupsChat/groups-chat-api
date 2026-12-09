-- V3__create_channel_categories: Categorias para organizar canais com UUIDv7

CREATE EXTENSION IF NOT EXISTS "pgcrypto";

-- Create categories table to organize channels within instances
CREATE TABLE IF NOT EXISTS channel_categories (
    id UUID PRIMARY KEY DEFAULT uuidv7(),
    instance_id UUID REFERENCES instances(id) ON DELETE CASCADE,
    name VARCHAR(255) NOT NULL,
    position INTEGER DEFAULT 0,
    created_at TIMESTAMP DEFAULT NOW()
);

-- Index for categorization queries
CREATE INDEX IF NOT EXISTS idx_categories_instance ON channel_categories(instance_id);
CREATE INDEX IF NOT EXISTS idx_categories_position ON channel_categories(instance_id, position);

-- Comment
COMMENT ON TABLE channel_categories IS 'Categorias para organizar canais de texto e voz dentro de uma instância';
COMMENT ON COLUMN channel_categories.position IS 'Ordem de exibição da categoria';