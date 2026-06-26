-- Execute este arquivo uma vez no PostgreSQL antes de rodar esta versão.
-- Ele adiciona o progresso da missão da Floresta Rubra e o boss Hagarár Corrompido ao sistema de saves.

ALTER TABLE saves
    ADD COLUMN IF NOT EXISTS coracao_rubro INT DEFAULT 0,
    ADD COLUMN IF NOT EXISTS lobos_mortos INT DEFAULT 0,
    ADD COLUMN IF NOT EXISTS raizes_mortas INT DEFAULT 0,
    ADD COLUMN IF NOT EXISTS aves_rubras_mortas INT DEFAULT 0,
    ADD COLUMN IF NOT EXISTS missao_rubra_aceita BOOLEAN DEFAULT FALSE,
    ADD COLUMN IF NOT EXISTS missao_rubra_concluida BOOLEAN DEFAULT FALSE,
    ADD COLUMN IF NOT EXISTS missao_rubra_entregue BOOLEAN DEFAULT FALSE,
    ADD COLUMN IF NOT EXISTS boss_rubra_liberado BOOLEAN DEFAULT FALSE,
    ADD COLUMN IF NOT EXISTS boss_rubra_derrotado BOOLEAN DEFAULT FALSE,
    ADD COLUMN IF NOT EXISTS boss_rubra_drop_coletado BOOLEAN DEFAULT FALSE;
