-- Execute este arquivo uma vez no PostgreSQL antes de rodar esta versão.
-- Ele adiciona o nível da arma Bleyed, corrupção e liberação da Floresta Rubra.

ALTER TABLE saves
    ADD COLUMN IF NOT EXISTS arma_bleyed_nivel INT DEFAULT 0,
    ADD COLUMN IF NOT EXISTS corrupcao_bleyed INT DEFAULT 0,
    ADD COLUMN IF NOT EXISTS floresta_rubra_liberada BOOLEAN DEFAULT FALSE;

-- Ajuste automático para saves antigos que já tinham a Lâmina Bleyed.
UPDATE saves
SET arma_bleyed_nivel = 1
WHERE arma_bleyed_recebida = TRUE
  AND arma_bleyed_nivel = 0;
