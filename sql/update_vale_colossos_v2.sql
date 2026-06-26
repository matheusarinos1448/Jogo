-- Execute este arquivo uma vez no PostgreSQL antes de rodar esta versão.

ALTER TABLE saves
    ADD COLUMN IF NOT EXISTS veneno INT DEFAULT 0,
    ADD COLUMN IF NOT EXISTS glandula_acida INT DEFAULT 0,
    ADD COLUMN IF NOT EXISTS chifre_colossal INT DEFAULT 0,
    ADD COLUMN IF NOT EXISTS cobras_mortas INT DEFAULT 0,
    ADD COLUMN IF NOT EXISTS escorpioes_mortos INT DEFAULT 0,
    ADD COLUMN IF NOT EXISTS missao_vale_aceita BOOLEAN DEFAULT FALSE,
    ADD COLUMN IF NOT EXISTS missao_vale_concluida BOOLEAN DEFAULT FALSE,
    ADD COLUMN IF NOT EXISTS missao_vale_entregue BOOLEAN DEFAULT FALSE,
    ADD COLUMN IF NOT EXISTS boss_vale_liberado BOOLEAN DEFAULT FALSE,
    ADD COLUMN IF NOT EXISTS boss_vale_derrotado BOOLEAN DEFAULT FALSE,
    ADD COLUMN IF NOT EXISTS boss_vale_drop_coletado BOOLEAN DEFAULT FALSE;
