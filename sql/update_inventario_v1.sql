-- Sistema de inventário real: poções passam a ser itens guardados no save.
ALTER TABLE saves
    ADD COLUMN IF NOT EXISTS pocoes_vida INT DEFAULT 0;
