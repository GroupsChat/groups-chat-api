-- V8__create_settings_with_version: Settings with version tracking and UUIDv7

CREATE EXTENSION IF NOT EXISTS "pgcrypto";

-- Create settings table for application configuration (comandos, features, etc.)
CREATE TABLE IF NOT EXISTS settings (
    id UUID PRIMARY KEY DEFAULT uuidv7(),
    key VARCHAR(255) UNIQUE NOT NULL,
    value JSONB NOT NULL DEFAULT '{}',
    version INTEGER DEFAULT 1,
    description TEXT,
    is_current BOOLEAN DEFAULT TRUE,
    created_at TIMESTAMP DEFAULT NOW(),
    updated_at TIMESTAMP DEFAULT NOW(),
    updated_by UUID REFERENCES users(id)
);

-- Create history table for tracking all setting changes
CREATE TABLE IF NOT EXISTS settings_history (
    id UUID PRIMARY KEY DEFAULT uuidv7(),
    setting_id UUID REFERENCES settings(id) ON DELETE CASCADE,
    old_value JSONB,
    new_value JSONB NOT NULL,
    version INTEGER NOT NULL,
    changed_by UUID REFERENCES users(id),
    changed_at TIMESTAMP DEFAULT NOW(),
    reason TEXT
);

-- Indices for settings queries
CREATE INDEX IF NOT EXISTS idx_settings_key ON settings(key);
CREATE INDEX IF NOT EXISTS idx_settings_is_current ON settings(is_current);
CREATE INDEX IF NOT EXISTS idx_history_setting ON settings_history(setting_id);
CREATE INDEX IF NOT EXISTS idx_history_version ON settings_history(version);

-- Trigger to auto-increment version on setting updates
CREATE OR REPLACE FUNCTION increment_setting_version()
RETURNS TRIGGER AS $$
BEGIN
    NEW.version = COALESCE(OLD.version, 0) + 1;
    NEW.updated_at = NOW();
    IF NEW.value IS DISTINCT FROM OLD.value THEN
        NEW.is_current = TRUE;
        OLD.is_current = FALSE;
        -- Registrar histórico
        INSERT INTO settings_history (setting_id, old_value, new_value, version, changed_by, changed_at, reason)
        VALUES (OLD.id, OLD.value, NEW.value, NEW.version, NEW.updated_by, NOW(), COALESCE(OLD.description, 'Atualização de configuração'));
    END IF;
    RETURN NEW;
END;
$$ LANGUAGE plpgsql;

CREATE TRIGGER set_setting_version
BEFORE UPDATE ON settings
FOR EACH ROW EXECUTE FUNCTION increment_setting_version();

-- Indice para buscar setting corrente rapidamente
CREATE INDEX IF NOT EXISTS idx_settings_current ON settings(is_current) WHERE is_current = TRUE;

-- Comment
COMMENT ON TABLE settings IS 'Configurações do aplicacao com versionamento completo e UUIDv7';
COMMENT ON COLUMN settings.value IS 'Valor da configuração em JSONB (flexível para quaisquer tipos)';
COMMENT ON COLUMN settings.version IS 'Número da versão (incrementado a cada alteração)';
COMMENT ON TABLE settings_history IS 'Histórico completo de todas as mudanças de configuração';