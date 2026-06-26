-- Execute este arquivo uma vez no PostgreSQL antes de rodar esta versão.

ALTER TABLE saves
    ADD COLUMN IF NOT EXISTS laboratorio_liberado BOOLEAN DEFAULT FALSE;

-- Garante que saves antigos com Coração Rubro já coletado possam continuar a progressão.
UPDATE saves
SET laboratorio_liberado = TRUE,
    arma_bleyed_nivel = 3
WHERE boss_rubra_drop_coletado = TRUE
  AND arma_bleyed_nivel < 3;
