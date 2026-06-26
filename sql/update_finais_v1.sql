-- Execute este arquivo uma vez no PostgreSQL antes de rodar a versão com finais.

ALTER TABLE saves
    ADD COLUMN IF NOT EXISTS jogo_finalizado BOOLEAN DEFAULT FALSE,
    ADD COLUMN IF NOT EXISTS final_escolhido VARCHAR(30) DEFAULT '';
