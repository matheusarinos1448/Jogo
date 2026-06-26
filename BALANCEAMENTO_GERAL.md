# Balanceamento Geral - The Forgotten Island

Esta versão ajusta a dificuldade geral para deixar o jogo menos cansativo, mais justo e com progressão mais clara.

## Objetivo do balanceamento

- Reduzir grind nas missões longas.
- Evitar waves grandes demais na tela.
- Deixar os bosses fortes, mas menos demorados.
- Tornar o poder Bleyed útil sem ficar exagerado.
- Melhorar a curva de evolução do personagem.

## Novos alvos de missão

### Vale dos Colossos

Antes: 10 javalis, 8 cobras, 6 escorpiões.

Agora:

- 6 Javalis Blindados
- 4 Cobras Gigantes
- 3 Escorpiões Ácidos

### Floresta Rubra

Antes: 8 lobos, 5 raízes, 6 aves.

Agora:

- 5 Lobos Infectados
- 3 Raízes Carnívoras
- 4 Aves Rubras

### Laboratório Escondido

Antes: 6 experimentos, 5 soldados, 4 híbridos.

Agora:

- 4 Experimentos Falhos
- 3 Soldados Infectados
- 2 Híbridos Mutantes

## Waves

As waves foram reduzidas para evitar excesso de inimigos simultâneos. Cada área continua tendo 3 waves, mas com menos inimigos por onda.

## Bosses

Bosses foram ajustados para continuar desafiadores, mas menos demorados:

- Louva-Deus Titã: 450 HP, 22 dano
- Besouro-Rinoceronte: 800 HP, 30 dano
- Hagarár Corrompido: 1150 HP, 36 dano
- Feng Darkrus Mutado: 1750 HP, 48 dano

## Player e arma Bleyed

- Vida base do jogador aumentada para 110.
- Velocidade base ajustada para 2.6.
- Armas Bleyed foram levemente ajustadas para não quebrar a dificuldade.
- Predadora Bleyed agora dá mais vida, mas menos dano bruto exagerado.

## Poder Bleyed

O poder Bleyed agora tem cooldown maior e dano mais controlado:

- Lâmina Bleyed: 30 dano
- Garra Bleyed: 50 dano
- Predadora Bleyed: 70 dano

Cooldown: 120 frames.

## Correção técnica incluída

Foi removido um `return true;` duplicado em `verificarConclusaoMissoes()`, que poderia causar erro de compilação.

## Observação

Não foi necessário alterar o banco de dados. Esta versão usa as mesmas colunas do save atual.
