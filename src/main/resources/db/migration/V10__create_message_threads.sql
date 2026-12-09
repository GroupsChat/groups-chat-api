-- V9__create_message_threads: Threaded conversations within text channels with UUIDv7

CREATE EXTENSION IF NOT EXISTS "pgcrypto";

-- Create message_threads table for sub-conversations within a text channel
CREATE TABLE IF NOT EXISTS message_threads (
    id UUID PRIMARY KEY DEFAULT uuidv7(),
    text_channel_id UUID REFERENCES text_channels(id) ON DELETE CASCADE,
    name VARCHAR(255) NOT NULL,
    auto_archive_duration INTEGER DEFAULT 1440, -- minutos antes de arquivar automaticamente
    created_at TIMESTAMP DEFAULT NOW()
);

-- Create thread subscriptions table (which users are following which threads)
CREATE TABLE IF NOT EXISTS thread_subscriptions (
    user_id UUID REFERENCES users(id),
    thread_id UUID REFERENCES message_threads(id),
    subscribed_at TIMESTAMP DEFAULT NOW(),
    PRIMARY KEY (user_id, thread_id)
);

-- Create index for thread lookups
CREATE INDEX IF NOT EXISTS idx_threads_instance ON message_threads(text_channel_id);
CREATE INDEX IF NOT EXISTS idx_threads_archive ON message_threads(auto_archive_duration);
CREATE INDEX IF NOT EXISTS idx_subscriptions_thread ON thread_subscriptions(thread_id);

-- Comment
COMMENT ON TABLE message_threads IS 'Threads (Conversas subsidiárias) dentro de canais de texto de uma instância';
COMMENT ON COLUMN message_threads.auto_archive_duration IS 'Tempo em minutos antes de arquivar automaticamente (padrão: 24h = 1440min)';
COMMENT ON TABLE thread_subscriptions IS 'Inscrição de usuários em threads';