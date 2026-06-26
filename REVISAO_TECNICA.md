# Revisão técnica - The Forgotten Island

Esta versão foi revisada para corrigir problemas de progressão e estabilidade encontrados após o sistema de waves.

## Correções principais

- Drops de bosses pendentes agora são restaurados ao carregar o save.
- O jogador não fica mais preso se salvar depois de derrotar um boss, mas antes de pegar o item principal.
- A floresta continua liberada corretamente ao carregar um save com a primeira missão já aceita.
- A tela de Game Over não salva mais automaticamente a morte ao voltar para o menu.
- Ao reviver pelo Game Over, inimigos, drops, boss e cooldowns são limpos corretamente.
- Movimento diagonal foi normalizado para o personagem não andar mais rápido na diagonal.
- Ataque normal e poder Bleyed agora são bloqueados durante inventário, pause, final e escolha final.
- Se Feng já estiver derrotado e o jogador carregar antes de escolher o final, a tela de escolha final volta corretamente.
- SQL completo atualizado incluído em `sql/postgresql_completo_atual.sql`.

## Observação

O `GameController.java` ainda está grande. Para uma versão futura, o ideal é separar em managers:

- `WaveManager`
- `QuestManager`
- `SaveManager`
- `CombatManager`
- `WorldManager`

Mas nesta versão eu priorizei corrigir bugs reais sem quebrar a estrutura atual do projeto.
