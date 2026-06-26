-- ============================================================
-- THE FORGOTTEN ISLAND - PostgreSQL completo
-- Versão compatível com TFI_finais_pronto
-- Execute este arquivo no PostgreSQL antes de rodar o jogo.
-- ============================================================

-- Se quiser zerar tudo e recriar do zero, descomente estas linhas:
-- DROP TABLE IF EXISTS save_inimigos;
-- DROP TABLE IF EXISTS save_recursos;
-- DROP TABLE IF EXISTS saves;

CREATE TABLE IF NOT EXISTS saves (
    slot INT PRIMARY KEY,
    nome_jogador VARCHAR(50) DEFAULT 'Caçador',

    -- Estado geral do jogador
    area_atual INT DEFAULT 0,
    player_x DOUBLE PRECISION DEFAULT 850,
    player_y DOUBLE PRECISION DEFAULT 820,
    vida INT DEFAULT 100,
    moedas INT DEFAULT 0,
    tempo_jogado BIGINT DEFAULT 0,
    nivel INT DEFAULT 1,

    -- Recursos básicos
    madeira INT DEFAULT 0,
    pedra INT DEFAULT 0,
    metal INT DEFAULT 0,
    couro INT DEFAULT 0,
    carne INT DEFAULT 0,
    casco INT DEFAULT 0,
    asa INT DEFAULT 0,

    -- Recursos do Vale dos Colossos
    couro_grosso INT DEFAULT 0,
    veneno INT DEFAULT 0,
    glandula_acida INT DEFAULT 0,
    chifre_colossal INT DEFAULT 0,

    -- Recursos da Floresta Rubra / campanha
    coracao_rubro INT DEFAULT 0,
    pocoes_vida INT DEFAULT 0,

    -- Blood Bleyed / corrupção
    fragmentos_bleyed INT DEFAULT 0,
    arma_bleyed_recebida BOOLEAN DEFAULT FALSE,
    arma_bleyed_nivel INT DEFAULT 0,
    corrupcao_bleyed INT DEFAULT 0,

    -- Equipamentos comprados / obtidos
    tem_lanca_madeira BOOLEAN DEFAULT FALSE,
    tem_espada_enferrujada BOOLEAN DEFAULT FALSE,
    tem_capacete_couro BOOLEAN DEFAULT FALSE,
    tem_peitoral_simples BOOLEAN DEFAULT FALSE,
    tem_botas_cacador BOOLEAN DEFAULT FALSE,

    -- Contadores de inimigos mortos: Costa / Floresta
    ratos_mortos INT DEFAULT 0,
    caranguejos_mortos INT DEFAULT 0,
    morcegos_mortos INT DEFAULT 0,

    -- Contadores de inimigos mortos: Vale dos Colossos
    javalis_mortos INT DEFAULT 0,
    cobras_mortas INT DEFAULT 0,
    escorpioes_mortos INT DEFAULT 0,

    -- Contadores de inimigos mortos: Floresta Rubra
    lobos_mortos INT DEFAULT 0,
    raizes_mortas INT DEFAULT 0,
    aves_rubras_mortas INT DEFAULT 0,

    -- Contadores de inimigos mortos: Laboratório
    experimentos_mortos INT DEFAULT 0,
    soldados_mortos INT DEFAULT 0,
    hibridos_mortos INT DEFAULT 0,

    -- Missão inicial / Costa
    missao_aceita BOOLEAN DEFAULT FALSE,
    missao_concluida BOOLEAN DEFAULT FALSE,
    missao_entregue BOOLEAN DEFAULT FALSE,

    -- Missão da Floresta
    missao_floresta_aceita BOOLEAN DEFAULT FALSE,
    missao_floresta_concluida BOOLEAN DEFAULT FALSE,
    missao_floresta_entregue BOOLEAN DEFAULT FALSE,

    -- Missão do Vale dos Colossos
    missao_vale_aceita BOOLEAN DEFAULT FALSE,
    missao_vale_concluida BOOLEAN DEFAULT FALSE,
    missao_vale_entregue BOOLEAN DEFAULT FALSE,

    -- Missão da Floresta Rubra
    missao_rubra_aceita BOOLEAN DEFAULT FALSE,
    missao_rubra_concluida BOOLEAN DEFAULT FALSE,
    missao_rubra_entregue BOOLEAN DEFAULT FALSE,

    -- Missão do Laboratório
    missao_laboratorio_aceita BOOLEAN DEFAULT FALSE,
    missao_laboratorio_concluida BOOLEAN DEFAULT FALSE,
    missao_laboratorio_entregue BOOLEAN DEFAULT FALSE,

    -- Boss 1: Louva-Deus Titã
    boss_liberado BOOLEAN DEFAULT FALSE,
    boss_derrotado BOOLEAN DEFAULT FALSE,
    boss_drop_coletado BOOLEAN DEFAULT FALSE,

    -- Liberação do Vale
    vale_liberado BOOLEAN DEFAULT FALSE,

    -- Boss 2: Besouro-Rinoceronte Devastador
    boss_vale_liberado BOOLEAN DEFAULT FALSE,
    boss_vale_derrotado BOOLEAN DEFAULT FALSE,
    boss_vale_drop_coletado BOOLEAN DEFAULT FALSE,

    -- Liberação da Floresta Rubra
    floresta_rubra_liberada BOOLEAN DEFAULT FALSE,

    -- Boss 3: Hagarár Corrompido
    boss_rubra_liberado BOOLEAN DEFAULT FALSE,
    boss_rubra_derrotado BOOLEAN DEFAULT FALSE,
    boss_rubra_drop_coletado BOOLEAN DEFAULT FALSE,

    -- Liberação do Laboratório
    laboratorio_liberado BOOLEAN DEFAULT FALSE,

    -- Boss final: Feng Darkrus Mutado
    boss_final_liberado BOOLEAN DEFAULT FALSE,
    boss_final_derrotado BOOLEAN DEFAULT FALSE,

    -- Finais
    jogo_finalizado BOOLEAN DEFAULT FALSE,
    final_escolhido VARCHAR(30) DEFAULT '',

    -- Data do save
    data_save TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- Recursos coletados no mapa, para não renascerem depois do save/load.
CREATE TABLE IF NOT EXISTS save_recursos (
    slot INT NOT NULL,
    recurso_id VARCHAR(50) NOT NULL,
    coletado BOOLEAN DEFAULT FALSE,
    PRIMARY KEY (slot, recurso_id),
    CONSTRAINT fk_save_recursos_slot
        FOREIGN KEY (slot)
        REFERENCES saves(slot)
        ON DELETE CASCADE
);

-- Inimigos mortos no mapa, caso você use IDs fixos para impedir respawn.
CREATE TABLE IF NOT EXISTS save_inimigos (
    slot INT NOT NULL,
    inimigo_id VARCHAR(50) NOT NULL,
    morto BOOLEAN DEFAULT FALSE,
    PRIMARY KEY (slot, inimigo_id),
    CONSTRAINT fk_save_inimigos_slot
        FOREIGN KEY (slot)
        REFERENCES saves(slot)
        ON DELETE CASCADE
);

-- Índices úteis para consultas rápidas.
CREATE INDEX IF NOT EXISTS idx_saves_data_save ON saves(data_save);
CREATE INDEX IF NOT EXISTS idx_save_recursos_slot ON save_recursos(slot);
CREATE INDEX IF NOT EXISTS idx_save_inimigos_slot ON save_inimigos(slot);

-- ============================================================
-- Atualização segura para quem já tem a tabela saves criada.
-- Pode executar sem medo: ADD COLUMN IF NOT EXISTS não duplica colunas.
-- ============================================================

ALTER TABLE saves
    ADD COLUMN IF NOT EXISTS nome_jogador VARCHAR(50) DEFAULT 'Caçador',
    ADD COLUMN IF NOT EXISTS area_atual INT DEFAULT 0,
    ADD COLUMN IF NOT EXISTS player_x DOUBLE PRECISION DEFAULT 850,
    ADD COLUMN IF NOT EXISTS player_y DOUBLE PRECISION DEFAULT 820,
    ADD COLUMN IF NOT EXISTS vida INT DEFAULT 100,
    ADD COLUMN IF NOT EXISTS moedas INT DEFAULT 0,
    ADD COLUMN IF NOT EXISTS tempo_jogado BIGINT DEFAULT 0,
    ADD COLUMN IF NOT EXISTS nivel INT DEFAULT 1,

    ADD COLUMN IF NOT EXISTS madeira INT DEFAULT 0,
    ADD COLUMN IF NOT EXISTS pedra INT DEFAULT 0,
    ADD COLUMN IF NOT EXISTS metal INT DEFAULT 0,
    ADD COLUMN IF NOT EXISTS couro INT DEFAULT 0,
    ADD COLUMN IF NOT EXISTS carne INT DEFAULT 0,
    ADD COLUMN IF NOT EXISTS casco INT DEFAULT 0,
    ADD COLUMN IF NOT EXISTS asa INT DEFAULT 0,

    ADD COLUMN IF NOT EXISTS couro_grosso INT DEFAULT 0,
    ADD COLUMN IF NOT EXISTS veneno INT DEFAULT 0,
    ADD COLUMN IF NOT EXISTS glandula_acida INT DEFAULT 0,
    ADD COLUMN IF NOT EXISTS chifre_colossal INT DEFAULT 0,
    ADD COLUMN IF NOT EXISTS coracao_rubro INT DEFAULT 0,
    pocoes_vida INT DEFAULT 0,

    ADD COLUMN IF NOT EXISTS fragmentos_bleyed INT DEFAULT 0,
    ADD COLUMN IF NOT EXISTS arma_bleyed_recebida BOOLEAN DEFAULT FALSE,
    ADD COLUMN IF NOT EXISTS arma_bleyed_nivel INT DEFAULT 0,
    ADD COLUMN IF NOT EXISTS corrupcao_bleyed INT DEFAULT 0,

    ADD COLUMN IF NOT EXISTS tem_lanca_madeira BOOLEAN DEFAULT FALSE,
    ADD COLUMN IF NOT EXISTS tem_espada_enferrujada BOOLEAN DEFAULT FALSE,
    ADD COLUMN IF NOT EXISTS tem_capacete_couro BOOLEAN DEFAULT FALSE,
    ADD COLUMN IF NOT EXISTS tem_peitoral_simples BOOLEAN DEFAULT FALSE,
    ADD COLUMN IF NOT EXISTS tem_botas_cacador BOOLEAN DEFAULT FALSE,

    ADD COLUMN IF NOT EXISTS ratos_mortos INT DEFAULT 0,
    ADD COLUMN IF NOT EXISTS caranguejos_mortos INT DEFAULT 0,
    ADD COLUMN IF NOT EXISTS morcegos_mortos INT DEFAULT 0,
    ADD COLUMN IF NOT EXISTS javalis_mortos INT DEFAULT 0,
    ADD COLUMN IF NOT EXISTS cobras_mortas INT DEFAULT 0,
    ADD COLUMN IF NOT EXISTS escorpioes_mortos INT DEFAULT 0,
    ADD COLUMN IF NOT EXISTS lobos_mortos INT DEFAULT 0,
    ADD COLUMN IF NOT EXISTS raizes_mortas INT DEFAULT 0,
    ADD COLUMN IF NOT EXISTS aves_rubras_mortas INT DEFAULT 0,
    ADD COLUMN IF NOT EXISTS experimentos_mortos INT DEFAULT 0,
    ADD COLUMN IF NOT EXISTS soldados_mortos INT DEFAULT 0,
    ADD COLUMN IF NOT EXISTS hibridos_mortos INT DEFAULT 0,

    ADD COLUMN IF NOT EXISTS missao_aceita BOOLEAN DEFAULT FALSE,
    ADD COLUMN IF NOT EXISTS missao_concluida BOOLEAN DEFAULT FALSE,
    ADD COLUMN IF NOT EXISTS missao_entregue BOOLEAN DEFAULT FALSE,
    ADD COLUMN IF NOT EXISTS missao_floresta_aceita BOOLEAN DEFAULT FALSE,
    ADD COLUMN IF NOT EXISTS missao_floresta_concluida BOOLEAN DEFAULT FALSE,
    ADD COLUMN IF NOT EXISTS missao_floresta_entregue BOOLEAN DEFAULT FALSE,
    ADD COLUMN IF NOT EXISTS missao_vale_aceita BOOLEAN DEFAULT FALSE,
    ADD COLUMN IF NOT EXISTS missao_vale_concluida BOOLEAN DEFAULT FALSE,
    ADD COLUMN IF NOT EXISTS missao_vale_entregue BOOLEAN DEFAULT FALSE,
    ADD COLUMN IF NOT EXISTS missao_rubra_aceita BOOLEAN DEFAULT FALSE,
    ADD COLUMN IF NOT EXISTS missao_rubra_concluida BOOLEAN DEFAULT FALSE,
    ADD COLUMN IF NOT EXISTS missao_rubra_entregue BOOLEAN DEFAULT FALSE,
    ADD COLUMN IF NOT EXISTS missao_laboratorio_aceita BOOLEAN DEFAULT FALSE,
    ADD COLUMN IF NOT EXISTS missao_laboratorio_concluida BOOLEAN DEFAULT FALSE,
    ADD COLUMN IF NOT EXISTS missao_laboratorio_entregue BOOLEAN DEFAULT FALSE,

    ADD COLUMN IF NOT EXISTS boss_liberado BOOLEAN DEFAULT FALSE,
    ADD COLUMN IF NOT EXISTS boss_derrotado BOOLEAN DEFAULT FALSE,
    ADD COLUMN IF NOT EXISTS boss_drop_coletado BOOLEAN DEFAULT FALSE,
    ADD COLUMN IF NOT EXISTS vale_liberado BOOLEAN DEFAULT FALSE,
    ADD COLUMN IF NOT EXISTS boss_vale_liberado BOOLEAN DEFAULT FALSE,
    ADD COLUMN IF NOT EXISTS boss_vale_derrotado BOOLEAN DEFAULT FALSE,
    ADD COLUMN IF NOT EXISTS boss_vale_drop_coletado BOOLEAN DEFAULT FALSE,
    ADD COLUMN IF NOT EXISTS floresta_rubra_liberada BOOLEAN DEFAULT FALSE,
    ADD COLUMN IF NOT EXISTS boss_rubra_liberado BOOLEAN DEFAULT FALSE,
    ADD COLUMN IF NOT EXISTS boss_rubra_derrotado BOOLEAN DEFAULT FALSE,
    ADD COLUMN IF NOT EXISTS boss_rubra_drop_coletado BOOLEAN DEFAULT FALSE,
    ADD COLUMN IF NOT EXISTS laboratorio_liberado BOOLEAN DEFAULT FALSE,
    ADD COLUMN IF NOT EXISTS boss_final_liberado BOOLEAN DEFAULT FALSE,
    ADD COLUMN IF NOT EXISTS boss_final_derrotado BOOLEAN DEFAULT FALSE,

    ADD COLUMN IF NOT EXISTS jogo_finalizado BOOLEAN DEFAULT FALSE,
    ADD COLUMN IF NOT EXISTS final_escolhido VARCHAR(30) DEFAULT '',
    ADD COLUMN IF NOT EXISTS data_save TIMESTAMP DEFAULT CURRENT_TIMESTAMP;

-- Correção de saves antigos: se já recebeu arma Bleyed, garante nível mínimo 1.
UPDATE saves
SET arma_bleyed_nivel = 1
WHERE arma_bleyed_recebida = TRUE
  AND arma_bleyed_nivel = 0;

-- Consultas úteis para teste.
SELECT
    slot,
    nome_jogador,
    area_atual,
    player_x,
    player_y,
    vida,
    moedas,
    arma_bleyed_nivel,
    corrupcao_bleyed,
    jogo_finalizado,
    final_escolhido,
    data_save
FROM saves
ORDER BY slot;
