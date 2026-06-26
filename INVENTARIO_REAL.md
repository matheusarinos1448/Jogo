# Sistema de Inventário Real

Esta versão transforma o inventário em uma tela jogável, não apenas informativa.

## Controles

- `I`: abrir/fechar inventário
- `ESC`: fechar inventário
- `A/D` ou `←/→`: trocar aba
- `W/S` ou `↑/↓`: selecionar item
- `ENTER` ou `E`: usar/equipar item selecionado

## Abas

### Consumíveis
- Poção de Vida: cura 45 HP e é consumida.
- Carne: cura 18 HP e é consumida.
- Blood Bleyed: aparece como recurso do poder especial.

### Materiais
Mostra todos os materiais coletados no jogo.

### Equipamentos
Permite equipar armas, armaduras e botas que o jogador possui.

### História
Mostra progresso importante: arma Bleyed, corrupção, moedas e área.

## Banco de dados

Execute:

```sql
ALTER TABLE saves
    ADD COLUMN IF NOT EXISTS pocoes_vida INT DEFAULT 0;
```

Também existe o arquivo:

`sql/update_inventario_v1.sql`

## Loja

A poção comprada na loja agora vai para o inventário em vez de curar automaticamente.
