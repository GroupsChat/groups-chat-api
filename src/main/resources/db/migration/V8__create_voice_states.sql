-- V7__create_voice_states: Voice connection state per user per instance with UUIDv7

CREATE EXTENSION IF NOT EXISTS "pgcrypto";

-- Create voice_states table to track user voice connections
CREATE TABLE IF NOT EXISTS voice_states (
    id UUID PRIMARY KEY DEFAULT uuidv7(),
    user_id UUID REFERENCES users(id),
    instance_id UUID REFERENCES instances(id),
    channel_id UUID REFERENCES voice_channels(id),
    session_id VARCHAR(255), -- ID da sessão de voz do cliente
    is_muted BOOLEAN DEFAULT TRUE,
    is_deafened BOOLEAN DEFAULT TRUE,
    suppress BOOLEAN DEFAULT FALSE,
    session_started_at TIMESTAMP DEFAULT NOW(),
    last_heartbeat_at TIMESTAMP
);

-- Indices for voice state queries (critical for real-time tracking)
CREATE INDEX IF NOT EXISTS idx_voice_states_user ON voice_states(user_id);
CREATE INDEX IF NOT EXISTS idx_voice_states_instance ON voice_states(instance_id);
CREATE INDEX IF NOT EXISTS idx_voice_states_channel ON voice_states(channel_id);
CREATE INDEX IF NOT EXISTS idx_voice_states_session ON voice_states(session_id);

-- Comment
COMMENT ON TABLE voice_states IS 'Estado de conexão de voz de usuários em instâncias';
COMMENT ON COLUMN voice_states.session_id IS 'ID da sessão WebSocket/RTC do cliente de voz';
COMMENT ON COLUMN voice_states.last_heartbeat_at IS 'Último heartbeat para detecção de desconexão';