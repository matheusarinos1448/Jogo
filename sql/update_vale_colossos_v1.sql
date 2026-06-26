-- Execute este arquivo uma vez no PostgreSQL antes de testar o Vale dos Colossos.

ALTER TABLE saves
    ADD COLUMN IF NOT EXISTS couro_grosso INT DEFAULT 0,
    ADD COLUMN IF NOT EXISTS caranguejos_mortos INT DEFAULT 0,
    ADD COLUMN IF NOT EXISTS morcegos_mortos INT DEFAULT 0,
    ADD COLUMN IF NOT EXISTS javalis_mortos INT DEFAULT 0;
