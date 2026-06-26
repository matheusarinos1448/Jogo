# Correção das imagens de cenário em tela cheia

Ajustes feitos em `src/main/java/controller/GameController.java`:

- Corrigido o limite da câmera para não ficar negativo quando a tela for maior que o tamanho do mundo.
- Criados métodos auxiliares para desenhar mapas do mundo usando pelo menos o tamanho atual do Canvas.
- Mapas principais agora preenchem a tela inteira em modo maximizado/tela cheia, sem deixar faixas pretas ou áreas vazias.
- Mantido `gc.setImageSmoothing(false)` para preservar o visual pixelado.
- Jogabilidade, colisões, posições e progressão não foram alteradas.

Obs.: não foi possível rodar Maven neste ambiente porque o comando `mvn` não está instalado. Foi feita verificação básica de estrutura/chaves do arquivo Java.
