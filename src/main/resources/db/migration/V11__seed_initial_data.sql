-- V11__seed_initial_data: Tabela users + seed completo (instâncias, roles, membros)
-- Esta migration cria a tabela de usuários E insere dados de exemplo completos
-- Usa UUIDv7 nativo do PostgreSQL para consistência em todas as tables

-- ============================================
-- 1. Inserir usuários
-- ============================================

INSERT INTO users (
    id,
    username,
    password_hash,
    email,
    is_active,
    created_at,
    last_login
)
VALUES
(
    uuidv7(),
    'admin',
    '$2a$12$LQv3c1YwB9XqkKqRq0N8JO5jLmV.hX.YZ.tUWx.ExampleHashForAdmin123',
    'admin@groups-chat.local',
    TRUE,
    NOW(),
    NULL
),
(
    uuidv7(),
    'dev_user_1',
    '$2a$12$LQv3c1YwB9XqkKqRq0N8JO5jLmV.hX.YZ.tUWx.ExampleHashForAdmin123',
    'dev_user_1@groups-chat.local',
    TRUE,
    NOW(),
    NULL
),
(
    uuidv7(),
    'dev_user_2',
    '$2a$12$LQv3c1YwB9XqkKqRq0N8JO5jLmV.hX.YZ.tUWx.ExampleHashForAdmin123',
    'dev_user_2@groups-chat.local',
    TRUE,
    NOW(),
    NULL
),
(
    uuidv7(),
    'gamer_1',
    '$2a$12$LQv3c1YwB9XqkKqRq0N8JO5jLmV.hX.YZ.tUWx.ExampleHashForAdmin123',
    'gamer_1@groups-chat.local',
    TRUE,
    NOW(),
    NULL
),
(
    uuidv7(),
    'gamer_2',
    '$2a$12$LQv3c1YwB9XqkKqRq0N8JO5jLmV.hX.YZ.tUWx.ExampleHashForAdmin123',
    'gamer_2@groups-chat.local',
    TRUE,
    NOW(),
    NULL
),
(
    uuidv7(),
    'designer_1',
    '$2a$12$LQv3c1YwB9XqkKqRq0N8JO5jLmV.hX.YZ.tUWx.ExampleHashForAdmin123',
    'designer_1@groups-chat.local',
    TRUE,
    NOW(),
    NULL
),
(
    uuidv7(),
    'designer_2',
    '$2a$12$LQv3c1YwB9XqkKqRq0N8JO5jLmV.hX.YZ.tUWx.ExampleHashForAdmin123',
    'designer_2@groups-chat.local',
    TRUE,
    NOW(),
    NULL
)
ON CONFLICT (username) DO NOTHING;

-- ============================================
-- 2. Inserir instâncias (chat rooms/servers) de exemplo
-- ============================================

-- Instância 1: Dev Talk
INSERT INTO instances (id, name, description, slug, is_public, owner_id, topic, created_at, updated_at)
SELECT
    uuidv7(),
    'Dev Talk',
    'Grupo de discussão sobre desenvolvimento de software',
    'dev-talk',
    FALSE,
    (SELECT id FROM users WHERE username = 'admin' LIMIT 1),
    'Linguagens: Java, Python, Node.js',
    NOW(),
    NOW()
WHERE NOT EXISTS (SELECT 1 FROM instances WHERE slug = 'dev-talk');

-- Instância 2: Gaming Community
INSERT INTO instances (id, name, description, slug, is_public, owner_id, topic, created_at, updated_at)
SELECT
    uuidv7(),
    'Gaming Community',
    'Servidor para jogadores de diversos jogos',
    'gaming-community',
    TRUE,
    (SELECT id FROM users WHERE username = 'admin' LIMIT 1),
    'Games: Minecraft, Valorant, League of Legends',
    NOW(),
    NOW()
WHERE NOT EXISTS (SELECT 1 FROM instances WHERE slug = 'gaming-community');

-- Instância 3: Design Hub
INSERT INTO instances (id, name, description, slug, is_public, owner_id, topic, created_at, updated_at)
SELECT
    uuidv7(),
    'Design Hub',
    'Espaço para designers e artistas',
    'design-hub',
    FALSE,
    (SELECT id FROM users WHERE username = 'admin' LIMIT 1),
    'Figma, Photoshop, Illustrator',
    NOW(),
    NOW()
WHERE NOT EXISTS (SELECT 1 FROM instances WHERE slug = 'design-hub');

-- ============================================
-- 3. Inserir roles por instância
-- ============================================

-- Roles para Dev Talk
INSERT INTO roles (id, instance_id, name, color, position, is_manageable, created_at)
SELECT
    uuidv7(),
    (SELECT id FROM instances WHERE slug = 'dev-talk'),
    'Admin',
    '#3f51b5',
    1,
    TRUE,
    NOW()
WHERE NOT EXISTS (SELECT 1 FROM roles WHERE name = 'Admin' AND instance_id = (SELECT id FROM instances WHERE slug = 'dev-talk'));

INSERT INTO roles (id, instance_id, name, color, position, is_manageable, created_at)
SELECT
    uuidv7(),
    (SELECT id FROM instances WHERE slug = 'dev-talk'),
    'Moderator',
    '#f57c00',
    2,
    TRUE,
    NOW()
WHERE NOT EXISTS (SELECT 1 FROM roles WHERE name = 'Moderator' AND instance_id = (SELECT id FROM instances WHERE slug = 'dev-talk'));

INSERT INTO roles (id, instance_id, name, color, position, is_manageable, created_at)
SELECT
    uuidv7(),
    (SELECT id FROM instances WHERE slug = 'dev-talk'),
    'Member',
    '#4caf50',
    3,
    FALSE,
    NOW()
WHERE NOT EXISTS (SELECT 1 FROM roles WHERE name = 'Member' AND instance_id = (SELECT id FROM instances WHERE slug = 'dev-talk'));

-- Roles para Gaming Community
INSERT INTO roles (id, instance_id, name, color, position, is_manageable, created_at)
SELECT
    uuidv7(),
    (SELECT id FROM instances WHERE slug = 'gaming-community'),
    'Admin',
    '#e53935',
    1,
    TRUE,
    NOW()
WHERE NOT EXISTS (SELECT 1 FROM roles WHERE name = 'Admin' AND instance_id = (SELECT id FROM instances WHERE slug = 'gaming-community'));

INSERT INTO roles (id, instance_id, name, color, position, is_manageable, created_at)
SELECT
    uuidv7(),
    (SELECT id FROM instances WHERE slug = 'gaming-community'),
    'Moderator',
    '#ff9800',
    2,
    TRUE,
    NOW()
WHERE NOT EXISTS (SELECT 1 FROM roles WHERE name = 'Moderator' AND instance_id = (SELECT id FROM instances WHERE slug = 'gaming-community'));

INSERT INTO roles (id, instance_id, name, color, position, is_manageable, created_at)
SELECT
    uuidv7(),
    (SELECT id FROM instances WHERE slug = 'gaming-community'),
    'Member',
    '#00e676',
    3,
    FALSE,
    NOW()
WHERE NOT EXISTS (SELECT 1 FROM roles WHERE name = 'Member' AND instance_id = (SELECT id FROM instances WHERE slug = 'gaming-community'));

-- Roles para Design Hub
INSERT INTO roles (id, instance_id, name, color, position, is_manageable, created_at)
SELECT
    uuidv7(),
    (SELECT id FROM instances WHERE slug = 'design-hub'),
    'Admin',
    '#9c27b0',
    1,
    TRUE,
    NOW()
WHERE NOT EXISTS (SELECT 1 FROM roles WHERE name = 'Admin' AND instance_id = (SELECT id FROM instances WHERE slug = 'design-hub'));

INSERT INTO roles (id, instance_id, name, color, position, is_manageable, created_at)
SELECT
    uuidv7(),
    (SELECT id FROM instances WHERE slug = 'design-hub'),
    'Designer',
    '#ffc107',
    2,
    TRUE,
    NOW()
WHERE NOT EXISTS (SELECT 1 FROM roles WHERE name = 'Designer' AND instance_id = (SELECT id FROM instances WHERE slug = 'design-hub'));

INSERT INTO roles (id, instance_id, name, color, position, is_manageable, created_at)
SELECT
    uuidv7(),
    (SELECT id FROM instances WHERE slug = 'design-hub'),
    'Member',
    '#00bcd4',
    3,
    FALSE,
    NOW()
WHERE NOT EXISTS (SELECT 1 FROM roles WHERE name = 'Member' AND instance_id = (SELECT id FROM instances WHERE slug = 'design-hub'));

-- ============================================
-- 4. Inserir instance_members (usuários em instâncias com roles)
-- ============================================

-- Membros do Dev Talk
INSERT INTO instance_members (user_id, instance_id, role_id, joined_at, is_muted, is_deafened)
SELECT
    (SELECT id FROM users WHERE username = 'admin'),
    (SELECT id FROM instances WHERE slug = 'dev-talk'),
    (SELECT id FROM roles WHERE name = 'Admin' AND instance_id = (SELECT id FROM instances WHERE slug = 'dev-talk')),
    NOW(),
    FALSE,
    FALSE
WHERE NOT EXISTS (SELECT 1 FROM instance_members WHERE user_id = (SELECT id FROM users WHERE username = 'admin') AND instance_id = (SELECT id FROM instances WHERE slug = 'dev-talk'));

INSERT INTO instance_members (user_id, instance_id, role_id, joined_at, is_muted, is_deafened)
SELECT
    (SELECT id FROM users WHERE username = 'dev_user_1'),
    (SELECT id FROM instances WHERE slug = 'dev-talk'),
    (SELECT id FROM roles WHERE name = 'Member' AND instance_id = (SELECT id FROM instances WHERE slug = 'dev-talk')),
    NOW(),
    FALSE,
    FALSE
WHERE NOT EXISTS (SELECT 1 FROM instance_members WHERE user_id = (SELECT id FROM users WHERE username = 'dev_user_1') AND instance_id = (SELECT id FROM instances WHERE slug = 'dev-talk'));

INSERT INTO instance_members (user_id, instance_id, role_id, joined_at, is_muted, is_deafened)
SELECT
    (SELECT id FROM users WHERE username = 'dev_user_2'),
    (SELECT id FROM instances WHERE slug = 'dev-talk'),
    (SELECT id FROM roles WHERE name = 'Moderator' AND instance_id = (SELECT id FROM instances WHERE slug = 'dev-talk')),
    NOW(),
    FALSE,
    FALSE
WHERE NOT EXISTS (SELECT 1 FROM instance_members WHERE user_id = (SELECT id FROM users WHERE username = 'dev_user_2') AND instance_id = (SELECT id FROM instances WHERE slug = 'dev-talk'));

-- Membros da Gaming Community
INSERT INTO instance_members (user_id, instance_id, role_id, joined_at, is_muted, is_deafened)
SELECT
    (SELECT id FROM users WHERE username = 'admin'),
    (SELECT id FROM instances WHERE slug = 'gaming-community'),
    (SELECT id FROM roles WHERE name = 'Admin' AND instance_id = (SELECT id FROM instances WHERE slug = 'gaming-community')),
    NOW(),
    FALSE,
    FALSE
WHERE NOT EXISTS (SELECT 1 FROM instance_members WHERE user_id = (SELECT id FROM users WHERE username = 'admin') AND instance_id = (SELECT id FROM instances WHERE slug = 'gaming-community'));

INSERT INTO instance_members (user_id, instance_id, role_id, joined_at, is_muted, is_deafened)
SELECT
    (SELECT id FROM users WHERE username = 'gamer_1'),
    (SELECT id FROM instances WHERE slug = 'gaming-community'),
    (SELECT id FROM roles WHERE name = 'Member' AND instance_id = (SELECT id FROM instances WHERE slug = 'gaming-community')),
    NOW(),
    FALSE,
    FALSE
WHERE NOT EXISTS (SELECT 1 FROM instance_members WHERE user_id = (SELECT id FROM users WHERE username = 'gamer_1') AND instance_id = (SELECT id FROM instances WHERE slug = 'gaming-community'));

INSERT INTO instance_members (user_id, instance_id, role_id, joined_at, is_muted, is_deafened)
SELECT
    (SELECT id FROM users WHERE username = 'gamer_2'),
    (SELECT id FROM instances WHERE slug = 'gaming-community'),
    (SELECT id FROM roles WHERE name = 'Moderator' AND instance_id = (SELECT id FROM instances WHERE slug = 'gaming-community')),
    NOW(),
    FALSE,
    FALSE
WHERE NOT EXISTS (SELECT 1 FROM instance_members WHERE user_id = (SELECT id FROM users WHERE username = 'gamer_2') AND instance_id = (SELECT id FROM instances WHERE slug = 'gaming-community'));

-- Membros do Design Hub
INSERT INTO instance_members (user_id, instance_id, role_id, joined_at, is_muted, is_deafened)
SELECT
    (SELECT id FROM users WHERE username = 'admin'),
    (SELECT id FROM instances WHERE slug = 'design-hub'),
    (SELECT id FROM roles WHERE name = 'Admin' AND instance_id = (SELECT id FROM instances WHERE slug = 'design-hub')),
    NOW(),
    FALSE,
    FALSE
WHERE NOT EXISTS (SELECT 1 FROM instance_members WHERE user_id = (SELECT id FROM users WHERE username = 'admin') AND instance_id = (SELECT id FROM instances WHERE slug = 'design-hub'));

INSERT INTO instance_members (user_id, instance_id, role_id, joined_at, is_muted, is_deafened)
SELECT
    (SELECT id FROM users WHERE username = 'designer_1'),
    (SELECT id FROM instances WHERE slug = 'design-hub'),
    (SELECT id FROM roles WHERE name = 'Designer' AND instance_id = (SELECT id FROM instances WHERE slug = 'design-hub')),
    NOW(),
    FALSE,
    FALSE
WHERE NOT EXISTS (SELECT 1 FROM instance_members WHERE user_id = (SELECT id FROM users WHERE username = 'designer_1') AND instance_id = (SELECT id FROM instances WHERE slug = 'design-hub'));

INSERT INTO instance_members (user_id, instance_id, role_id, joined_at, is_muted, is_deafened)
SELECT
    (SELECT id FROM users WHERE username = 'designer_2'),
    (SELECT id FROM instances WHERE slug = 'design-hub'),
    (SELECT id FROM roles WHERE name = 'Member' AND instance_id = (SELECT id FROM instances WHERE slug = 'design-hub')),
    NOW(),
    FALSE,
    FALSE
WHERE NOT EXISTS (SELECT 1 FROM instance_members WHERE user_id = (SELECT id FROM users WHERE username = 'designer_2') AND instance_id = (SELECT id FROM instances WHERE slug = 'design-hub'));

-- ============================================
-- 5. Resumo dos dados inseridos
-- ============================================

SELECT '--- Instâncias ---' AS section;
SELECT id, name, slug, is_public,
       (SELECT username FROM users WHERE id = owner_id) AS owner_name
FROM instances
ORDER BY name;

SELECT '--- Roles por Instância ---' AS section;
SELECT r.name AS role_name, i.name AS instance_name, r.color, r.position
FROM roles r
JOIN instances i ON r.instance_id = i.id
ORDER BY i.name, r.position;

SELECT '--- Membros das Instâncias ---' AS section;
SELECT u.username AS user_name, i.name AS instance_name, r.name AS role_name, im.joined_at
FROM instance_members im
JOIN users u ON im.user_id = u.id
JOIN instances i ON im.instance_id = i.id
JOIN roles r ON im.role_id = r.id
ORDER BY i.name, u.username;