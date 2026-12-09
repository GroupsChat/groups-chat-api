-- V5__create_voice_channels: Voice channels within instances with UUIDv7

CREATE EXTENSION IF NOT EXISTS "pgcrypto";

-- Create voice channels table
CREATE TABLE IF NOT EXISTS voice_channels (
    id UUID PRIMARY KEY DEFAULT uuidv7(),
    instance_id UUID REFERENCES instances(id) ON DELETE CASCADE,
    category_id UUID REFERENCES channel_categories(id) ON DELETE SET NULL,
    name VARCHAR(255) NOT NULL,
    user_limit INTEGER DEFAULT 0, -- 0 = ilimitado
    is_deafened BOOLEAN DEFAULT FALSE,
    is_muted BOOLEAN DEFAULT FALSE,
    position INTEGER DEFAULT 0,
    created_at TIMESTAMP DEFAULT NOW()
);

-- Indices for voice channel queries
CREATE INDEX IF NOT EXISTS idx_voice_channels_instance ON voice_channels(instance_id);
CREATE INDEX IF NOT EXISTS idx_voice_channels_category ON voice_channels(category_id);
CREATE INDEX IF NOT EXISTS idx_voice_channels_position ON voice_channels(instance_id, position);
CREATE INDEX IF NOT EXISTS idx_voice_channels_limit ON voice_channels(user_limit);

-- Comment
COMMENT ON TABLE voice_channels IS 'Canais de voz dentro de uma instância';
COMMENT ON COLUMN voice_channels.user_limit IS 'Limite de usuários (0 = ilimitado)';
COMMENT ON COLUMN voice_channels.is_deafened IS 'Se todos os usuários entram-muted';
COMMENT ON COLUMN voice_channels.is_muted IS 'Se todos os usuários entram-mudo';