-- Execute este arquivo uma vez no PostgreSQL antes de rodar esta versão.
-- Ele adiciona a missão do Laboratório e o boss final Feng Darkrus ao sistema de save.

ALTER TABLE saves
    ADD COLUMN IF NOT EXISTS experimentos_mortos INT DEFAULT 0,
    ADD COLUMN IF NOT EXISTS soldados_mortos INT DEFAULT 0,
    ADD COLUMN IF NOT EXISTS hibridos_mortos INT DEFAULT 0,
    ADD COLUMN IF NOT EXISTS missao_laboratorio_aceita BOOLEAN DEFAULT FALSE,
    ADD COLUMN IF NOT EXISTS missao_laboratorio_concluida BOOLEAN DEFAULT FALSE,
    ADD COLUMN IF NOT EXISTS missao_laboratorio_entregue BOOLEAN DEFAULT FALSE,
    ADD COLUMN IF NOT EXISTS boss_final_liberado BOOLEAN DEFAULT FALSE,
    ADD COLUMN IF NOT EXISTS boss_final_derrotado BOOLEAN DEFAULT FALSE;
