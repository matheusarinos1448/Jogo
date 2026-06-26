-- Atualização do sistema de save.
-- Execute este arquivo uma vez no PostgreSQL.

ALTER TABLE saves
    ADD COLUMN IF NOT EXISTS ratos_mortos INT DEFAULT 0;
