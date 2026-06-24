-- Execute este arquivo uma vez no PostgreSQL antes de rodar a nova versão.
-- Ele adiciona os campos necessários para salvar os equipamentos do jogador.

ALTER TABLE saves
    ADD COLUMN IF NOT EXISTS tem_lanca_madeira BOOLEAN DEFAULT FALSE,
    ADD COLUMN IF NOT EXISTS tem_espada_enferrujada BOOLEAN DEFAULT FALSE,
    ADD COLUMN IF NOT EXISTS tem_capacete_couro BOOLEAN DEFAULT FALSE,
    ADD COLUMN IF NOT EXISTS tem_peitoral_simples BOOLEAN DEFAULT FALSE,
    ADD COLUMN IF NOT EXISTS tem_botas_cacador BOOLEAN DEFAULT FALSE;
