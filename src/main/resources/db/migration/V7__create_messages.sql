-- V6__create_messages: Messages in text channels with UUIDv7

CREATE EXTENSION IF NOT EXISTS "pgcrypto";

-- Create messages table for text channel conversations
CREATE TABLE IF NOT EXISTS messages (
    id UUID PRIMARY KEY DEFAULT uuidv7(),
    text_channel_id UUID REFERENCES text_channels(id) ON DELETE CASCADE,
    author_id UUID REFERENCES users(id),
    content TEXT NOT NULL,
    edited_at TIMESTAMP,
    is_pinned BOOLEAN DEFAULT FALSE,
    reply_to_id UUID REFERENCES messages(id), -- para threads/respostas
    created_at TIMESTAMP DEFAULT NOW()
);

-- Indices for message queries
CREATE INDEX IF NOT EXISTS idx_messages_channel ON messages(text_channel_id);
CREATE INDEX IF NOT EXISTS idx_messages_author ON messages(author_id);
CREATE INDEX IF NOT EXISTS idx_messages_pinned ON messages(is_pinned) WHERE is_pinned = TRUE;
CREATE INDEX IF NOT EXISTS idx_messages_thread ON messages(reply_to_id) WHERE reply_to_id IS NOT NULL;

-- Comment
COMMENT ON TABLE messages IS 'Mensagens em canais de texto';
COMMENT ON COLUMN messages.reply_to_id IS 'ID da mensagem mãe para threads/respostas aninhadas';
COMMENT ON COLUMN messages.is_pinned IS 'Se a mensagem está fixada no topo do canal';