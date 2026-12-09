-- V4__create_text_channels: Text channels within instances with UUIDv7

CREATE EXTENSION IF NOT EXISTS "pgcrypto";

-- Create text channels table
CREATE TABLE IF NOT EXISTS text_channels (
    id UUID PRIMARY KEY DEFAULT uuidv7(),
    instance_id UUID REFERENCES instances(id) ON DELETE CASCADE,
    category_id UUID REFERENCES channel_categories(id) ON DELETE SET NULL,
    name VARCHAR(255) NOT NULL,
    topic TEXT,
    is_nsfw BOOLEAN DEFAULT FALSE,
    is_private BOOLEAN DEFAULT FALSE,
    position INTEGER DEFAULT 0,
    created_at TIMESTAMP DEFAULT NOW()
);

-- Indices for text channel queries
CREATE INDEX IF NOT EXISTS idx_text_channels_instance ON text_channels(instance_id);
CREATE INDEX IF NOT EXISTS idx_text_channels_category ON text_channels(category_id);
CREATE INDEX IF NOT EXISTS idx_text_channels_position ON text_channels(instance_id, position);
CREATE INDEX IF NOT EXISTS idx_text_channels_private ON text_channels(is_private);

-- Comment
COMMENT ON TABLE text_channels IS 'Canais de texto dentro de uma instância';
COMMENT ON COLUMN text_channels.is_private IS 'Se o canal é privado (apenas membros com permissões)';
COMMENT ON COLUMN text_channels.topic IS 'Assunto/tópico do canal';