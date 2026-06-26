package controller;
import entity.Enemy;
import entity.Npc;
import entity.Player;
import javafx.animation.AnimationTimer;
import javafx.fxml.FXML;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.input.KeyCode;
import javafx.scene.input.MouseEvent;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.image.Image;
import entity.Drop;
import entity.Recurso;
import entity.Boss;
import java.util.HashSet;
import java.util.HashMap;
import java.util.Set;
import java.util.Map;
import java.util.ArrayList;
import java.util.List;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import Database.SaveDAO;
import Database.SaveData;
import Database.SaveSession;
import java.io.InputStream;


public class GameController {

    // =========================
    // BALANCEAMENTO GERAL
    // =========================
    private static final int ALVO_RATOS = 3;
    private static final int ALVO_CARANGUEJOS = 1;
    private static final int ALVO_MORCEGOS = 1;

    private static final int ALVO_JAVALIS = 6;
    private static final int ALVO_COBRAS = 4;
    private static final int ALVO_ESCORPIOES = 3;

    private static final int ALVO_LOBOS = 5;
    private static final int ALVO_RAIZES = 3;
    private static final int ALVO_AVES_RUBRAS = 4;

    private static final int ALVO_EXPERIMENTOS = 4;
    private static final int ALVO_SOLDADOS = 3;
    private static final int ALVO_HIBRIDOS = 2;

    private static final int COOLDOWN_DANO_FRAMES = 70;
    private static final int COOLDOWN_PODER_BLEYED_FRAMES = 120;
    private static final int COOLDOWN_ATAQUE_FRAMES = 45;

    @FXML
    private Canvas canvas;
    @FXML

private VBox lojaPanel;

@FXML

private Label lojaMoedasLabel;

@FXML

private Label lojaStatusLabel;

@FXML
private VBox pausePanel;
        // =========================
    // ENTIDADES E LISTAS
    // =========================

private GraphicsContext gc;
    private Player player;
    private Npc ibere;
    private final List<Enemy> inimigos = new ArrayList<>();
        // =========================
    // CONTROLES E ESTADO DO JOGO
    // =========================

private final Set<KeyCode> teclas = new HashSet<>();
    private int areaAtual = 0;
    private boolean dialogoAberto = false;
    private boolean florestaLiberada = false;
    private boolean ratoMorto = false;
        // =========================
    // MISSÕES
    // =========================

private boolean missaoAceita = false;
    private boolean missaoConcluida = false;
    private boolean missaoEntregue = false;
    private boolean lojaAberta = false;
    private boolean gameOver = false;
    private int ratosMortos = 0;
    private int caranguejosMortos = 0;
    private int morcegosMortos = 0;
    private int javalisMortos = 0;
    private int cobrasMortas = 0;
    private int escorpioesMortos = 0;
    private int lobosMortos = 0;
    private int raizesMortas = 0;
    private int avesRubrasMortas = 0;
    private int experimentosMortos = 0;
    private int soldadosMortos = 0;
    private int hibridosMortos = 0;
    private boolean missaoFlorestaAceita = false;
    private boolean missaoFlorestaConcluida = false;
    private boolean missaoFlorestaEntregue = false;
    private boolean missaoValeAceita = false;
    private boolean missaoValeConcluida = false;
    private boolean missaoValeEntregue = false;
    private boolean missaoRubraAceita = false;
    private boolean missaoRubraConcluida = false;
    private boolean missaoRubraEntregue = false;
    private boolean missaoLaboratorioAceita = false;
    private boolean missaoLaboratorioConcluida = false;
    private boolean missaoLaboratorioEntregue = false;
    private int cooldownDano = 0;
    private int cooldownAtaque = 0;
        // =========================
    // HUD / MENSAGENS / CÂMERA
    // =========================

private String mensagemTela = "";
    private int tempoMensagem = 0;
    private double cameraX = 0;
    private double cameraY = 0;
        // =========================
    // MAPA / COLISÃO
    // =========================

private final double mundoLargura = 2000;
    private final double mundoAltura = 1200;
    private final double destrocoX = 350;
    private final double destrocoY = 930;
    private final double destrocoLargura = 220;
    private final double destrocoAltura = 80;
    private final double portalX = 900;
    private final double portalY = 120;
    private final double portalLargura = 180;
    private final double portalAltura = 80;
    private boolean inventarioAberto = false;
    private int inventarioAba = 0;
    private int inventarioSelecionado = 0;
    private static final String[] INVENTARIO_ABAS = {"Consumíveis", "Materiais", "Equipamentos", "História"};
    private final List<Drop> drops = new ArrayList<>();
        // =========================
    // BOSS / PROGRESSÃO
    // =========================

private Boss boss;
    private boolean bossLiberado = false;
    private boolean bossDerrotado = false;
    private boolean bossDropColetado = false;
    private boolean armaBleyedRecebida = false;
    private boolean valeLiberado = false;
    private boolean bossValeLiberado = false;
    private boolean bossValeDerrotado = false;
    private boolean bossValeDropColetado = false;
    private boolean bossRubraLiberado = false;
    private boolean bossRubraDerrotado = false;
    private boolean bossRubraDropColetado = false;
    private boolean bossFinalLiberado = false;
    private boolean bossFinalDerrotado = false;
    private boolean escolhaFinalAberta = false;
    private boolean jogoFinalizado = false;
    private String finalEscolhido = "";

    // Overlay curto para dar impacto quando um boss é derrotado
    private boolean telaBossDerrotadoAberta = false;
    private int tempoTelaBossDerrotado = 0;
    private String tituloBossDerrotado = "";
    private String itemBossDerrotado = "";
    private String proximoPassoBossDerrotado = "";
    private int armaBleyedNivel = 0;
    private int corrupcaoBleyed = 0;
    private int cooldownPoderBleyed = 0;
    private int waveAtual = 0;
    private int areaDasWaves = -1;
    private int cooldownProximaWave = 0;
    private boolean florestaRubraLiberada = false;
    private boolean laboratorioLiberado = false;
    private final List<Recurso> recursos = new ArrayList<>();
    private final Map<String, Image> sprites = new HashMap<>();
    @FXML
    public void initialize() {
        gc = canvas.getGraphicsContext2D();
        carregarSprites();

        
        lojaPanel.setVisible(false);
        lojaPanel.setManaged(false);
        pausePanel.setVisible(false);
        pausePanel.setManaged(false);
        player = new Player();
        
        int slot = SaveSession.getSlotAtual();
SaveData save = SaveDAO.carregarSlot(slot);

System.out.println("==============");
System.out.println("SLOT: " + slot);

if (save == null) {
    System.out.println("SAVE NULL");
} else {
    System.out.println("AREA: " + save.areaAtual);
    System.out.println("X: " + save.playerX);
    System.out.println("Y: " + save.playerY);
    System.out.println("MOEDAS: " + save.moedas);
    System.out.println("MADEIRA: " + save.madeira);
}

System.out.println("==============");

if (save != null) {
    areaAtual = save.areaAtual;
    player.setPosicao(save.playerX, save.playerY);

    player.setVida(save.vida);
    player.setMoedas(save.moedas);

    player.setMadeira(save.madeira);
    player.setPedra(save.pedra);
    player.setMetal(save.metal);

    player.setCouro(save.couro);
    player.setCarne(save.carne);
    player.setCasco(save.casco);
    player.setAsa(save.asa);
    player.setCouroGrosso(save.couroGrosso);
    player.setVeneno(save.veneno);
    player.setGlandulaAcida(save.glandulaAcida);
    player.setChifreColossal(save.chifreColossal);
    player.setCoracaoRubro(save.coracaoRubro);
    player.setPocoesVida(save.pocoesVida);

    player.setFragmentosBleyed(save.fragmentosBleyed);
    ratosMortos = save.ratosMortos;
    caranguejosMortos = save.caranguejosMortos;
    morcegosMortos = save.morcegosMortos;
    javalisMortos = save.javalisMortos;
    cobrasMortas = save.cobrasMortas;
    escorpioesMortos = save.escorpioesMortos;
    lobosMortos = save.lobosMortos;
    raizesMortas = save.raizesMortas;
    avesRubrasMortas = save.avesRubrasMortas;
    experimentosMortos = save.experimentosMortos;
    soldadosMortos = save.soldadosMortos;
    hibridosMortos = save.hibridosMortos;

    player.restaurarEquipamentos(
            save.temLancaMadeira,
            save.temEspadaEnferrujada,
            save.temCapaceteCouro,
            save.temPeitoralSimples,
            save.temBotasCacador,
            save.armaBleyedRecebida
    );

    // Reaplica a vida depois dos equipamentos, pois armaduras podem aumentar a vida máxima.
    player.setVida(save.vida);

    missaoAceita = save.missaoAceita;
    missaoConcluida = save.missaoConcluida;
    missaoEntregue = save.missaoEntregue;

    missaoFlorestaAceita = save.missaoFlorestaAceita;
    missaoFlorestaConcluida = save.missaoFlorestaConcluida;
    missaoFlorestaEntregue = save.missaoFlorestaEntregue;

    missaoValeAceita = save.missaoValeAceita;
    missaoValeConcluida = save.missaoValeConcluida;
    missaoValeEntregue = save.missaoValeEntregue;

    missaoRubraAceita = save.missaoRubraAceita;
    missaoRubraConcluida = save.missaoRubraConcluida;
    missaoRubraEntregue = save.missaoRubraEntregue;

    missaoLaboratorioAceita = save.missaoLaboratorioAceita;
    missaoLaboratorioConcluida = save.missaoLaboratorioConcluida;
    missaoLaboratorioEntregue = save.missaoLaboratorioEntregue;

    bossLiberado = save.bossLiberado;
    bossDerrotado = save.bossDerrotado;
    bossDropColetado = save.bossDropColetado;

    armaBleyedRecebida = save.armaBleyedRecebida;
    valeLiberado = save.valeLiberado;
    bossValeLiberado = save.bossValeLiberado;
    bossValeDerrotado = save.bossValeDerrotado;
    bossValeDropColetado = save.bossValeDropColetado;
    bossRubraLiberado = save.bossRubraLiberado;
    bossRubraDerrotado = save.bossRubraDerrotado;
    bossRubraDropColetado = save.bossRubraDropColetado;
    bossFinalLiberado = save.bossFinalLiberado;
    bossFinalDerrotado = save.bossFinalDerrotado;
    jogoFinalizado = save.jogoFinalizado;
    finalEscolhido = save.finalEscolhido == null ? "" : save.finalEscolhido;
    armaBleyedNivel = save.armaBleyedNivel;
    corrupcaoBleyed = save.corrupcaoBleyed;
    florestaRubraLiberada = save.florestaRubraLiberada;
    laboratorioLiberado = save.laboratorioLiberado;

    normalizarEstadoAposCarregar();

    if (armaBleyedNivel > 0) {
        player.setArmaBleyedNivel(armaBleyedNivel);
        armaBleyedRecebida = true;
    }

    System.out.println("Save carregado no jogo. Slot: " + slot);
} else {
    System.out.println("Novo jogo no slot: " + slot);
}

ibere = new Npc("Iberê Akarum", 700, 880);

if (areaAtual == 1 || areaAtual == 3 || areaAtual == 5 || areaAtual == 7) {
    iniciarSistemaWaves(areaAtual);
} else if (areaAtual == 4 && !bossValeDerrotado) {
    boss = new Boss("Besouro-Rinoceronte Devastador", 900, 420, 800, 30, 0.75);
} else if (areaAtual == 6 && !bossRubraDerrotado) {
    boss = new Boss("Hagarár Corrompido", 860, 410, 1150, 36, 1.05);
} else if (areaAtual == 8 && !bossFinalDerrotado) {
    boss = new Boss("Feng Darkrus Mutado", 860, 410, 1750, 48, 0.9);
} else {
    inimigos.clear();
}
restaurarDropsPendentesAposCarregar();
criarRecursosIniciais();
aplicarRecursosColetadosDoSave();
        canvas.setFocusTraversable(true);
        canvas.setOnMouseClicked(this::atacarMouse);
        canvas.setOnKeyPressed(e -> {
            if (inventarioAberto) {
                controlarInventario(e.getCode());
                return;
            }
            if (e.getCode() == KeyCode.ESCAPE) {
                if (!gameOver && !escolhaFinalAberta && !jogoFinalizado) {
                    alternarPause();
                }
                return;
            }
            if (escolhaFinalAberta) {
                if (e.getCode() == KeyCode.DIGIT1) escolherFinal("CURA");
                if (e.getCode() == KeyCode.DIGIT2) escolherFinal("EXECUCAO");
                if (e.getCode() == KeyCode.DIGIT3 && corrupcaoBleyed >= 76) escolherFinal("HERDEIRO");
                return;
            }
            if (jogoFinalizado) {
                if (e.getCode() == KeyCode.M) {
                    try {
                        salvarJogo();
                        com.mycompany.tfi.App.setRoot("Menu");
                    } catch (Exception ex) {
                        mostrarMensagem("Erro ao voltar ao menu: " + ex.getMessage());
                    }
                }
                return;
            }
            if (gameOver) {
                if (e.getCode() == KeyCode.ENTER || e.getCode() == KeyCode.R) {
                    reiniciarDepoisDaMorte();
                } else if (e.getCode() == KeyCode.M) {
                    try {
                        com.mycompany.tfi.App.setRoot("Menu");
                    } catch (Exception ex) {
                        mostrarMensagem("Erro ao voltar ao menu: " + ex.getMessage());
                    }
                }
                return;
            }

            teclas.add(e.getCode());
            
            if (e.getCode() == KeyCode.I) {
                inventarioAberto = true;
                inventarioAba = 0;
                inventarioSelecionado = 0;
                teclas.clear();
                return;
            }
            if (e.getCode() == KeyCode.E) interagir();
            if (e.getCode() == KeyCode.C) criarLancaMadeira();
            if (e.getCode() == KeyCode.F) usarPoderBleyed();
            if (lojaAberta && e.getCode() == KeyCode.DIGIT1) comprarEspada();
        });
        canvas.setOnKeyReleased(e -> teclas.remove(e.getCode()));
canvas.sceneProperty().addListener((obs, oldScene, newScene) -> {
    if (newScene != null) {
        canvas.widthProperty().bind(newScene.widthProperty());
        canvas.heightProperty().bind(newScene.heightProperty());
        canvas.requestFocus();
    }
});
        AnimationTimer loop = new AnimationTimer() {
            @Override
            public void handle(long now) {
                update();
                render();
            }
        };
        loop.start();
    }
        // =========================
    // CRIAÇÃO DE RECURSOS / INIMIGOS
    // =========================


private void normalizarEstadoAposCarregar() {
    // Se o jogador já aceitou a primeira missão, a floresta precisa continuar liberada após carregar.
    florestaLiberada = missaoAceita || missaoConcluida || missaoEntregue || areaAtual > 0;

    if (missaoConcluida) ratosMortos = Math.max(ratosMortos, 3);
    if (missaoFlorestaConcluida) {
        caranguejosMortos = Math.max(caranguejosMortos, 1);
        morcegosMortos = Math.max(morcegosMortos, 1);
    }
    if (missaoValeConcluida) {
        javalisMortos = Math.max(javalisMortos, ALVO_JAVALIS);
        cobrasMortas = Math.max(cobrasMortas, ALVO_COBRAS);
        escorpioesMortos = Math.max(escorpioesMortos, ALVO_ESCORPIOES);
    }
    if (missaoRubraConcluida) {
        lobosMortos = Math.max(lobosMortos, ALVO_LOBOS);
        raizesMortas = Math.max(raizesMortas, ALVO_RAIZES);
        avesRubrasMortas = Math.max(avesRubrasMortas, ALVO_AVES_RUBRAS);
    }
    if (missaoLaboratorioConcluida) {
        experimentosMortos = Math.max(experimentosMortos, ALVO_EXPERIMENTOS);
        soldadosMortos = Math.max(soldadosMortos, ALVO_SOLDADOS);
        hibridosMortos = Math.max(hibridosMortos, ALVO_HIBRIDOS);
    }

    if (bossDropColetado) {
        bossDerrotado = true;
        valeLiberado = true;
        armaBleyedRecebida = true;
        armaBleyedNivel = Math.max(armaBleyedNivel, 1);
    }
    if (bossValeDropColetado) {
        bossValeDerrotado = true;
        florestaRubraLiberada = true;
        armaBleyedNivel = Math.max(armaBleyedNivel, 2);
    }
    if (bossRubraDropColetado) {
        bossRubraDerrotado = true;
        laboratorioLiberado = true;
        armaBleyedNivel = Math.max(armaBleyedNivel, 3);
    }

    if (armaBleyedNivel > 0) {
        armaBleyedRecebida = true;
    }

    if (corrupcaoBleyed < 0) corrupcaoBleyed = 0;
    if (corrupcaoBleyed > 100) corrupcaoBleyed = 100;

    if (bossFinalDerrotado && !jogoFinalizado) {
        escolhaFinalAberta = true;
        areaAtual = 8;
    }
}

private void restaurarDropsPendentesAposCarregar() {
    drops.clear();

    if (bossDerrotado && !bossDropColetado) {
        areaAtual = 2;
        boss = null;
        drops.add(new Drop("Blood Bleyed Puro", 800, 350));
        mostrarMensagem("Pegue o Blood Bleyed Puro do Louva-Deus Titã.");
        return;
    }

    if (bossValeDerrotado && !bossValeDropColetado) {
        areaAtual = 4;
        boss = null;
        drops.add(new Drop("Núcleo Colossal", 900, 420));
        mostrarMensagem("Pegue o Núcleo Colossal do Besouro-Rinoceronte.");
        return;
    }

    if (bossRubraDerrotado && !bossRubraDropColetado) {
        areaAtual = 6;
        boss = null;
        drops.add(new Drop("Coração Rubro", 860, 410));
        mostrarMensagem("Pegue o Coração Rubro de Hagarár.");
    }
}

private void criarRecursosIniciais() {
        recursos.clear();
        // Costa: recursos básicos para o começo do jogo
            recursos.add(new Recurso("madeira_1", "Madeira", 500, 900, Color.SADDLEBROWN));
            recursos.add(new Recurso("madeira_2", "Madeira", 620, 930, Color.SADDLEBROWN));
            recursos.add(new Recurso("madeira_3", "Madeira", 760, 870, Color.SADDLEBROWN));

            recursos.add(new Recurso("pedra_1", "Pedra", 980, 900, Color.DARKGRAY));
            recursos.add(new Recurso("pedra_2", "Pedra", 1100, 960, Color.DARKGRAY));
        
            recursos.add(new Recurso("metal_1", "Metal", 420, 980, Color.LIGHTGRAY));
    }
    private void criarInimigosFloresta() {
    inimigos.clear();
    inimigos.add(new Enemy("Rato Infectado", 950, 760, 40, 10, 1.2, "Couro"));
    inimigos.add(new Enemy("Rato Infectado", 1150, 820, 40, 10, 1.2, "Carne"));
    inimigos.add(new Enemy("Rato Infectado", 1320, 700, 40, 10, 1.2, "Blood Bleyed"));
    inimigos.add(new Enemy("Caranguejo Mutante", 1000, 980, 70, 14, 0.8, "Casco"));
    inimigos.add(new Enemy("Morcego Infectado", 1400, 880, 30, 8, 1.8, "Asa"));
}

private void criarInimigosVale() {
    inimigos.clear();

    // 10 Javalis Blindados
    inimigos.add(new Enemy("Javali Blindado", 520, 500, 120, 18, 1.0, "Placa Óssea"));
    inimigos.add(new Enemy("Javali Blindado", 680, 620, 120, 18, 1.0, "Placa Óssea"));
    inimigos.add(new Enemy("Javali Blindado", 840, 460, 120, 18, 1.0, "Placa Óssea"));
    inimigos.add(new Enemy("Javali Blindado", 1040, 720, 120, 18, 1.0, "Placa Óssea"));
    inimigos.add(new Enemy("Javali Blindado", 1240, 520, 120, 18, 1.0, "Placa Óssea"));
    inimigos.add(new Enemy("Javali Blindado", 1460, 680, 120, 18, 1.0, "Placa Óssea"));
    inimigos.add(new Enemy("Javali Blindado", 1660, 500, 120, 18, 1.0, "Placa Óssea"));
    inimigos.add(new Enemy("Javali Blindado", 620, 900, 120, 18, 1.0, "Placa Óssea"));
    inimigos.add(new Enemy("Javali Blindado", 980, 940, 120, 18, 1.0, "Placa Óssea"));
    inimigos.add(new Enemy("Javali Blindado", 1360, 960, 120, 18, 1.0, "Placa Óssea"));

    // 8 Cobras Gigantes
    inimigos.add(new Enemy("Cobra Gigante", 740, 320, 90, 25, 1.4, "Veneno"));
    inimigos.add(new Enemy("Cobra Gigante", 980, 300, 90, 25, 1.4, "Veneno"));
    inimigos.add(new Enemy("Cobra Gigante", 1200, 350, 90, 25, 1.4, "Veneno"));
    inimigos.add(new Enemy("Cobra Gigante", 1500, 330, 90, 25, 1.4, "Veneno"));
    inimigos.add(new Enemy("Cobra Gigante", 420, 760, 90, 25, 1.4, "Veneno"));
    inimigos.add(new Enemy("Cobra Gigante", 780, 820, 90, 25, 1.4, "Veneno"));
    inimigos.add(new Enemy("Cobra Gigante", 1180, 820, 90, 25, 1.4, "Veneno"));
    inimigos.add(new Enemy("Cobra Gigante", 1540, 840, 90, 25, 1.4, "Veneno"));

    // 6 Escorpiões Ácidos
    inimigos.add(new Enemy("Escorpião Ácido", 500, 260, 110, 20, 1.1, "Glândula Ácida"));
    inimigos.add(new Enemy("Escorpião Ácido", 900, 220, 110, 20, 1.1, "Glândula Ácida"));
    inimigos.add(new Enemy("Escorpião Ácido", 1300, 250, 110, 20, 1.1, "Glândula Ácida"));
    inimigos.add(new Enemy("Escorpião Ácido", 1680, 260, 110, 20, 1.1, "Glândula Ácida"));
    inimigos.add(new Enemy("Escorpião Ácido", 1120, 1030, 110, 20, 1.1, "Glândula Ácida"));
    inimigos.add(new Enemy("Escorpião Ácido", 1640, 1020, 110, 20, 1.1, "Glândula Ácida"));
}
private void criarInimigosFlorestaRubra() {
    inimigos.clear();

    // Missão Rubra: 8 Lobos Infectados
    inimigos.add(new Enemy("Lobo Infectado", 480, 500, 150, 26, 1.4, "Blood Bleyed"));
    inimigos.add(new Enemy("Lobo Infectado", 680, 650, 150, 26, 1.4, "Couro"));
    inimigos.add(new Enemy("Lobo Infectado", 920, 460, 150, 26, 1.4, "Blood Bleyed"));
    inimigos.add(new Enemy("Lobo Infectado", 1180, 690, 150, 26, 1.4, "Couro"));
    inimigos.add(new Enemy("Lobo Infectado", 1420, 520, 150, 26, 1.4, "Blood Bleyed"));
    inimigos.add(new Enemy("Lobo Infectado", 1620, 780, 150, 26, 1.4, "Couro"));
    inimigos.add(new Enemy("Lobo Infectado", 720, 940, 150, 26, 1.4, "Blood Bleyed"));
    inimigos.add(new Enemy("Lobo Infectado", 1320, 950, 150, 26, 1.4, "Couro"));

    // Missão Rubra: 5 Raízes Carnívoras
    inimigos.add(new Enemy("Raiz Carnívora", 560, 260, 180, 22, 0.45, "Blood Bleyed"));
    inimigos.add(new Enemy("Raiz Carnívora", 860, 240, 180, 22, 0.45, "Blood Bleyed"));
    inimigos.add(new Enemy("Raiz Carnívora", 1180, 300, 180, 22, 0.45, "Blood Bleyed"));
    inimigos.add(new Enemy("Raiz Carnívora", 1480, 260, 180, 22, 0.45, "Blood Bleyed"));
    inimigos.add(new Enemy("Raiz Carnívora", 1660, 980, 180, 22, 0.45, "Blood Bleyed"));

    // Missão Rubra: 6 Aves Rubras
    inimigos.add(new Enemy("Ave Rubra", 430, 780, 90, 18, 2.0, "Asa"));
    inimigos.add(new Enemy("Ave Rubra", 640, 830, 90, 18, 2.0, "Asa"));
    inimigos.add(new Enemy("Ave Rubra", 980, 780, 90, 18, 2.0, "Asa"));
    inimigos.add(new Enemy("Ave Rubra", 1240, 820, 90, 18, 2.0, "Asa"));
    inimigos.add(new Enemy("Ave Rubra", 1520, 720, 90, 18, 2.0, "Asa"));
    inimigos.add(new Enemy("Ave Rubra", 1760, 860, 90, 18, 2.0, "Asa"));
}

private void criarInimigosLaboratorio() {
    inimigos.clear();

    // Missão do Laboratório: 6 Experimentos Falhos
    inimigos.add(new Enemy("Experimento Falho", 520, 420, 170, 30, 1.0, "Blood Bleyed"));
    inimigos.add(new Enemy("Experimento Falho", 740, 640, 170, 30, 1.0, "Blood Bleyed"));
    inimigos.add(new Enemy("Experimento Falho", 980, 460, 170, 30, 1.0, "Blood Bleyed"));
    inimigos.add(new Enemy("Experimento Falho", 1220, 720, 170, 30, 1.0, "Blood Bleyed"));
    inimigos.add(new Enemy("Experimento Falho", 1460, 520, 170, 30, 1.0, "Blood Bleyed"));
    inimigos.add(new Enemy("Experimento Falho", 1620, 860, 170, 30, 1.0, "Blood Bleyed"));

    // Missão do Laboratório: 5 Soldados Infectados
    inimigos.add(new Enemy("Soldado Infectado", 620, 260, 210, 36, 0.9, "Metal"));
    inimigos.add(new Enemy("Soldado Infectado", 900, 300, 210, 36, 0.9, "Metal"));
    inimigos.add(new Enemy("Soldado Infectado", 1180, 300, 210, 36, 0.9, "Metal"));
    inimigos.add(new Enemy("Soldado Infectado", 1520, 300, 210, 36, 0.9, "Metal"));
    inimigos.add(new Enemy("Soldado Infectado", 1420, 980, 210, 36, 0.9, "Metal"));

    // Missão do Laboratório: 4 Híbridos Mutantes
    inimigos.add(new Enemy("Híbrido Mutante", 520, 920, 260, 44, 1.25, "Blood Bleyed"));
    inimigos.add(new Enemy("Híbrido Mutante", 880, 980, 260, 44, 1.25, "Blood Bleyed"));
    inimigos.add(new Enemy("Híbrido Mutante", 1260, 920, 260, 44, 1.25, "Blood Bleyed"));
    inimigos.add(new Enemy("Híbrido Mutante", 1680, 920, 260, 44, 1.25, "Blood Bleyed"));
}


private void iniciarSistemaWaves(int area) {
    areaDasWaves = area;
    waveAtual = calcularWaveAtual(area);
    cooldownProximaWave = 20;
    inimigos.clear();
}

private boolean areaUsaWaves() {
    return areaAtual == 1 || areaAtual == 3 || areaAtual == 5 || areaAtual == 7;
}

private void atualizarSistemaWaves() {
    if (!areaUsaWaves()) return;
    if (areaDasWaves != areaAtual) {
        iniciarSistemaWaves(areaAtual);
    }
    if (!inimigos.isEmpty()) return;
    if (missaoDaAreaConcluida(areaAtual)) return;
    if (cooldownProximaWave > 0) {
        cooldownProximaWave--;
        return;
    }
    criarProximaWave();
}

private boolean missaoDaAreaConcluida(int area) {
    if (area == 1) {
        if (!missaoFlorestaAceita) {
            return ratosMortos >= ALVO_RATOS;
        }
        return caranguejosMortos >= ALVO_CARANGUEJOS && morcegosMortos >= ALVO_MORCEGOS;
    }
    if (area == 3) {
        return javalisMortos >= ALVO_JAVALIS && cobrasMortas >= ALVO_COBRAS && escorpioesMortos >= ALVO_ESCORPIOES;
    }
    if (area == 5) {
        return lobosMortos >= ALVO_LOBOS && raizesMortas >= ALVO_RAIZES && avesRubrasMortas >= ALVO_AVES_RUBRAS;
    }
    if (area == 7) {
        return experimentosMortos >= ALVO_EXPERIMENTOS && soldadosMortos >= ALVO_SOLDADOS && hibridosMortos >= ALVO_HIBRIDOS;
    }
    return true;
}

private int calcularWaveAtual(int area) {
    if (area == 1) {
        if (ratosMortos < 3) return 0;
        if (caranguejosMortos < 1 || morcegosMortos < 1) return 1;
        return 2;
    }
    if (area == 3) {
        if (javalisMortos < 3) return 0;
        if (javalisMortos < ALVO_JAVALIS || cobrasMortas < 2) return 1;
        if (cobrasMortas < ALVO_COBRAS || escorpioesMortos < ALVO_ESCORPIOES) return 2;
        return 3;
    }
    if (area == 5) {
        if (lobosMortos < 3) return 0;
        if (lobosMortos < ALVO_LOBOS || raizesMortas < 2) return 1;
        if (raizesMortas < ALVO_RAIZES || avesRubrasMortas < ALVO_AVES_RUBRAS) return 2;
        return 3;
    }
    if (area == 7) {
        if (experimentosMortos < 2) return 0;
        if (experimentosMortos < ALVO_EXPERIMENTOS || soldadosMortos < 2) return 1;
        if (soldadosMortos < ALVO_SOLDADOS || hibridosMortos < ALVO_HIBRIDOS) return 2;
        return 3;
    }
    return 0;
}

private void criarProximaWave() {
    waveAtual++;
    if (areaAtual == 1) criarWaveFloresta(waveAtual);
    else if (areaAtual == 3) criarWaveVale(waveAtual);
    else if (areaAtual == 5) criarWaveRubra(waveAtual);
    else if (areaAtual == 7) criarWaveLaboratorio(waveAtual);

    if (!inimigos.isEmpty()) {
        mostrarMensagem("Wave " + waveAtual + " iniciada!");
    }
}

private void adicionarInimigoSeFaltar(int contadorAtual, int alvoDaWave, String tipo, double x, double y, int vida, int dano, double velocidade, String drop) {
    if (contadorAtual < alvoDaWave) {
        inimigos.add(new Enemy(tipo, x, y, vida, dano, velocidade, drop));
    }
}

private void criarWaveFloresta(int wave) {
    inimigos.clear();
    if (wave == 1) {
        adicionarInimigoSeFaltar(ratosMortos, 1, "Rato Infectado", 950, 760, 40, 10, 1.2, "Couro");
        adicionarInimigoSeFaltar(ratosMortos, 2, "Rato Infectado", 1150, 820, 40, 10, 1.2, "Carne");
        adicionarInimigoSeFaltar(ratosMortos, 3, "Rato Infectado", 1320, 700, 40, 10, 1.2, "Blood Bleyed");
    } else if (wave == 2 && missaoFlorestaAceita) {
        adicionarInimigoSeFaltar(caranguejosMortos, 1, "Caranguejo Mutante", 1000, 980, 70, 14, 0.8, "Casco");
        adicionarInimigoSeFaltar(morcegosMortos, 1, "Morcego Infectado", 1400, 880, 30, 8, 1.8, "Asa");
    }
}

private void criarWaveVale(int wave) {
    inimigos.clear();
    if (wave == 1) {
        adicionarInimigoSeFaltar(javalisMortos, 1, "Javali Blindado", 520, 500, 115, 16, 0.95, "Placa Óssea");
        adicionarInimigoSeFaltar(javalisMortos, 2, "Javali Blindado", 760, 620, 115, 16, 0.95, "Placa Óssea");
        adicionarInimigoSeFaltar(javalisMortos, 3, "Javali Blindado", 1040, 720, 115, 16, 0.95, "Placa Óssea");
    } else if (wave == 2) {
        adicionarInimigoSeFaltar(javalisMortos, 4, "Javali Blindado", 1240, 520, 115, 16, 0.95, "Placa Óssea");
        adicionarInimigoSeFaltar(javalisMortos, 5, "Javali Blindado", 1460, 680, 115, 16, 0.95, "Placa Óssea");
        adicionarInimigoSeFaltar(javalisMortos, 6, "Javali Blindado", 1660, 500, 115, 16, 0.95, "Placa Óssea");
        adicionarInimigoSeFaltar(cobrasMortas, 1, "Cobra Gigante", 740, 320, 85, 21, 1.3, "Veneno");
        adicionarInimigoSeFaltar(cobrasMortas, 2, "Cobra Gigante", 980, 300, 85, 21, 1.3, "Veneno");
    } else if (wave == 3) {
        adicionarInimigoSeFaltar(cobrasMortas, 3, "Cobra Gigante", 420, 760, 85, 21, 1.3, "Veneno");
        adicionarInimigoSeFaltar(cobrasMortas, 4, "Cobra Gigante", 1180, 820, 85, 21, 1.3, "Veneno");
        adicionarInimigoSeFaltar(escorpioesMortos, 1, "Escorpião Ácido", 500, 260, 105, 18, 1.0, "Glândula Ácida");
        adicionarInimigoSeFaltar(escorpioesMortos, 2, "Escorpião Ácido", 900, 220, 105, 18, 1.0, "Glândula Ácida");
        adicionarInimigoSeFaltar(escorpioesMortos, 3, "Escorpião Ácido", 1300, 250, 105, 18, 1.0, "Glândula Ácida");
    }
}

private void criarWaveRubra(int wave) {
    inimigos.clear();
    if (wave == 1) {
        adicionarInimigoSeFaltar(lobosMortos, 1, "Lobo Infectado", 480, 500, 135, 23, 1.25, "Blood Bleyed");
        adicionarInimigoSeFaltar(lobosMortos, 2, "Lobo Infectado", 720, 650, 135, 23, 1.25, "Couro");
        adicionarInimigoSeFaltar(lobosMortos, 3, "Lobo Infectado", 980, 460, 135, 23, 1.25, "Blood Bleyed");
    } else if (wave == 2) {
        adicionarInimigoSeFaltar(lobosMortos, 4, "Lobo Infectado", 1420, 520, 135, 23, 1.25, "Blood Bleyed");
        adicionarInimigoSeFaltar(lobosMortos, 5, "Lobo Infectado", 1620, 780, 135, 23, 1.25, "Couro");
        adicionarInimigoSeFaltar(raizesMortas, 1, "Raiz Carnívora", 560, 260, 165, 19, 0.40, "Blood Bleyed");
        adicionarInimigoSeFaltar(raizesMortas, 2, "Raiz Carnívora", 1180, 300, 165, 19, 0.40, "Blood Bleyed");
    } else if (wave == 3) {
        adicionarInimigoSeFaltar(raizesMortas, 3, "Raiz Carnívora", 1480, 260, 165, 19, 0.40, "Blood Bleyed");
        adicionarInimigoSeFaltar(avesRubrasMortas, 1, "Ave Rubra", 430, 780, 80, 16, 1.75, "Asa");
        adicionarInimigoSeFaltar(avesRubrasMortas, 2, "Ave Rubra", 800, 830, 80, 16, 1.75, "Asa");
        adicionarInimigoSeFaltar(avesRubrasMortas, 3, "Ave Rubra", 1240, 820, 80, 16, 1.75, "Asa");
        adicionarInimigoSeFaltar(avesRubrasMortas, 4, "Ave Rubra", 1640, 860, 80, 16, 1.75, "Asa");
    }
}

private void criarWaveLaboratorio(int wave) {
    inimigos.clear();
    if (wave == 1) {
        adicionarInimigoSeFaltar(experimentosMortos, 1, "Experimento Falho", 520, 420, 150, 26, 0.9, "Blood Bleyed");
        adicionarInimigoSeFaltar(experimentosMortos, 2, "Experimento Falho", 900, 560, 150, 26, 0.9, "Blood Bleyed");
    } else if (wave == 2) {
        adicionarInimigoSeFaltar(experimentosMortos, 3, "Experimento Falho", 1220, 720, 150, 26, 0.9, "Blood Bleyed");
        adicionarInimigoSeFaltar(experimentosMortos, 4, "Experimento Falho", 1620, 860, 150, 26, 0.9, "Blood Bleyed");
        adicionarInimigoSeFaltar(soldadosMortos, 1, "Soldado Infectado", 620, 260, 185, 31, 0.85, "Metal");
        adicionarInimigoSeFaltar(soldadosMortos, 2, "Soldado Infectado", 1180, 300, 185, 31, 0.85, "Metal");
    } else if (wave == 3) {
        adicionarInimigoSeFaltar(soldadosMortos, 3, "Soldado Infectado", 1520, 300, 185, 31, 0.85, "Metal");
        adicionarInimigoSeFaltar(hibridosMortos, 1, "Híbrido Mutante", 650, 920, 230, 38, 1.1, "Blood Bleyed");
        adicionarInimigoSeFaltar(hibridosMortos, 2, "Híbrido Mutante", 1420, 920, 230, 38, 1.1, "Blood Bleyed");
    }
}

    private void criarLancaMadeira() {
        if (dialogoAberto || lojaAberta || gameOver) return;
        if (player.temLancaMadeira()) {
            mostrarMensagem("Você já criou a Lança de Madeira.");
            return;
        }
        if (!player.podeCriarLancaMadeira()) {
            mostrarMensagem("Precisa de 3 Madeiras e 1 Pedra para criar a lança.");
            return;
        }
        player.criarLancaMadeira();
        mostrarMensagem("Lança de Madeira criada e equipada.");
    }
    private Recurso recursoPerto() {
        for (Recurso recurso : recursos) {
            if (recurso.isColetado()) continue;
            double px = player.getX() + player.getLargura() / 2;
            double py = player.getY() + player.getAltura() / 2;
            double rx = recurso.getX() + recurso.getLargura() / 2;
            double ry = recurso.getY() + recurso.getAltura() / 2;
            double dx = px - rx;
            double dy = py - ry;
            if (Math.sqrt(dx * dx + dy * dy) < 65) {
                return recurso;
            }
        }
        return null;
    }
    private void coletarRecurso(Recurso recurso) {
        recurso.coletar();
        SaveDAO.salvarRecursoColetado(SaveSession.getSlotAtual(), recurso.getId());
        switch (recurso.getTipo()) {
            case "Madeira":
                player.ganharMadeira(1);
                break;
            case "Pedra":
                player.ganharPedra(1);
                break;
            case "Metal":
                player.ganharMetal(1);
                break;
        }
        mostrarMensagem(recurso.getTipo() + " coletado.");
    }

    // =========================
    // LOOP DO JOGO
    // =========================

private void update() {
    if (gameOver || jogoPausado || escolhaFinalAberta || jogoFinalizado) {
        atualizarMensagem();
        atualizarOverlayBossDerrotado();
        return;
    }
    double vel = player.getVelocidade();
    double dx = 0;
    double dy = 0;
    if (!dialogoAberto && !lojaAberta && !inventarioAberto) {
        if (teclas.contains(KeyCode.W)) dy -= vel;
        if (teclas.contains(KeyCode.S)) dy += vel;
        if (teclas.contains(KeyCode.A)) dx -= vel;
        if (teclas.contains(KeyCode.D)) dx += vel;
        if (dx != 0 && dy != 0) {
            dx *= 0.70710678;
            dy *= 0.70710678;
        }
    }
    moverComColisao(dx, dy);
    if (areaAtual == 0) verificarPortalFloresta();
    verificarPortalBoss();
    verificarPortalVale();
    verificarPortalBossVale();
    verificarPortalFlorestaRubra();
    verificarPortalBossRubra();
    verificarPortalLaboratorio();
    verificarPortalFeng();
    verificarPortalRetornoIbere();
    atualizarSistemaWaves();
    if (areaAtual == 1) {
        for (Enemy inimigo : inimigos) {
            inimigo.seguir(player);
        }
        verificarDanoDosInimigos();
    }
    if (areaAtual == 3) {
        for (Enemy inimigo : inimigos) {
            inimigo.seguir(player);
        }
        verificarDanoDosInimigos();
    }
    if (areaAtual == 5) {
        for (Enemy inimigo : inimigos) {
            inimigo.seguir(player);
        }
        verificarDanoDosInimigos();
    }
    if (areaAtual == 7) {
        for (Enemy inimigo : inimigos) {
            inimigo.seguir(player);
        }
        verificarDanoDosInimigos();
    }
    if ((areaAtual == 2 || areaAtual == 4 || areaAtual == 6 || areaAtual == 8) && boss != null && !boss.isDerrotado()) {
        boss.seguir(player);
        verificarDanoDoBoss();
    }
    if (cooldownDano > 0) cooldownDano--;
    if (cooldownAtaque > 0) cooldownAtaque--;
    if (cooldownPoderBleyed > 0) cooldownPoderBleyed--;
    verificarColetaDrop();
    atualizarMensagem();
    atualizarOverlayBossDerrotado();
    atualizarCamera();
    if (player.estaMorto()) {
        gameOver = true;
    }
}

private void verificarDanoDosInimigos() {
    if (cooldownDano > 0) return;
    for (Enemy inimigo : inimigos) {
        boolean colidiu =
                player.getX() < inimigo.getX() + inimigo.getLargura()
                && player.getX() + player.getLargura() > inimigo.getX()
                && player.getY() < inimigo.getY() + inimigo.getAltura()
                && player.getY() + player.getAltura() > inimigo.getY();
        if (colidiu) {
            player.receberDano(inimigo.getDano());
            cooldownDano = COOLDOWN_DANO_FRAMES;
            mostrarMensagem("Você recebeu " + inimigo.getDano() + " de dano!");
            return;
        }
    }
}
        // =========================
    // INTERAÇÃO / MISSÕES
    // =========================

private void interagir() {
        if (areaAtual == 0) {
            Recurso recurso = recursoPerto();
            if (recurso != null) {
                coletarRecurso(recurso);
                return;
            }
        }
        if (areaAtual == 0 && estaPertoDoNpc(ibere)) {
           if (missaoValeConcluida && !missaoValeEntregue) {
    missaoValeEntregue = true;
    bossValeLiberado = true;
    player.ganharMoedas(150);
    player.ganharFragmentosBleyed(5);
    mostrarMensagem("Missão do Vale concluída! Boss do Vale liberado.");
    return;
}
if (armaBleyedRecebida && valeLiberado && !missaoValeAceita) {
    missaoValeAceita = true;
    mostrarMensagem("Nova missão: derrote " + ALVO_JAVALIS + " javalis, " + ALVO_COBRAS + " cobras e " + ALVO_ESCORPIOES + " escorpiões no Vale.");
    return;
}
if (bossValeDropColetado && armaBleyedNivel < 2) {
    armaBleyedNivel = 2;
    florestaRubraLiberada = true;
    player.receberGarraBleyed();
    mostrarMensagem("Iberê evoluiu sua arma: Garra Bleyed! Floresta Rubra liberada.");
    return;
}
if (missaoRubraConcluida && !missaoRubraEntregue) {
    missaoRubraEntregue = true;
    bossRubraLiberado = true;
    player.ganharMoedas(220);
    player.ganharFragmentosBleyed(8);
    mostrarMensagem("Missão Rubra concluída! Hagarár Corrompido foi localizado.");
    return;
}
if (florestaRubraLiberada && !missaoRubraAceita) {
    missaoRubraAceita = true;
    mostrarMensagem("Nova missão: derrote " + ALVO_LOBOS + " lobos, " + ALVO_RAIZES + " raízes e " + ALVO_AVES_RUBRAS + " aves rubras.");
    return;
}
if (bossRubraDropColetado && armaBleyedNivel < 3) {
    armaBleyedNivel = 3;
    laboratorioLiberado = true;
    player.receberPredadoraBleyed();
    mostrarMensagem("Iberê evoluiu sua arma: Predadora Bleyed! Laboratório liberado.");
    return;
}
if (missaoLaboratorioConcluida && !missaoLaboratorioEntregue) {
    missaoLaboratorioEntregue = true;
    bossFinalLiberado = true;
    player.ganharMoedas(300);
    player.ganharFragmentosBleyed(12);
    mostrarMensagem("Missão do Laboratório concluída! Feng Darkrus foi localizado.");
    return;
}
if (laboratorioLiberado && !missaoLaboratorioAceita) {
    missaoLaboratorioAceita = true;
    mostrarMensagem("Nova missão: derrote " + ALVO_EXPERIMENTOS + " experimentos, " + ALVO_SOLDADOS + " soldados e " + ALVO_HIBRIDOS + " híbridos no Laboratório.");
    return;
}
if (bossFinalDerrotado && !jogoFinalizado) {
    abrirEscolhaFinal();
    return;
}
if (jogoFinalizado) {
    mostrarMensagem("A história foi concluída. Pressione M para voltar ao menu.");
    return;
}
if (bossRubraDropColetado
        && !missaoLaboratorioAceita
        && !missaoLaboratorioConcluida
        && !missaoLaboratorioEntregue) {
    mostrarMensagem("Iberê: entre no Laboratório Escondido e descubra a verdade sobre Feng.");
    return;
}
if (bossValeDropColetado
        && !missaoRubraAceita
        && !missaoRubraConcluida
        && !missaoRubraEntregue) {
    mostrarMensagem("Iberê: siga para a Floresta Rubra. Talvez Hagarár ainda resista.");
    return;
}
           if (bossDropColetado && !armaBleyedRecebida) {
    armaBleyedRecebida = true;
    armaBleyedNivel = Math.max(armaBleyedNivel, 1);
    valeLiberado = true;
    player.receberLaminaBleyed();
    mostrarMensagem("Você recebeu a Lâmina Bleyed! O Vale dos Colossos foi liberado.");
    return;
}
if (missaoFlorestaConcluida && !missaoFlorestaEntregue) {
    missaoFlorestaEntregue = true;
    player.ganharMoedas(150);
    player.ganharFragmentosBleyed(2);
    mostrarMensagem("Recompensa: 150 moedas + 2 Blood Bleyed.");
    return;
}
if (missaoEntregue && !missaoFlorestaAceita) {
    missaoFlorestaAceita = true;
    mostrarMensagem("Nova missão: derrote 1 caranguejo e 1 morcego.");
    return;
}
if (missaoFlorestaEntregue && !bossLiberado) {
    bossLiberado = true;
    mostrarMensagem("Iberê: o Louva-Deus Titã está na clareira da floresta.");
    return;
}
if (missaoEntregue) {
    abrirLoja();
    dialogoAberto = false;
    return;
}
            dialogoAberto = !dialogoAberto;
            if (dialogoAberto) {
                if (!missaoAceita) {
                    missaoAceita = true;
                    florestaLiberada = true;
                    mostrarMensagem("Missão iniciada: mate " + ALVO_RATOS + " Ratos Infectados.");
                } else if (missaoConcluida && !missaoEntregue) {
                    missaoEntregue = true;
                    player.ganharMoedas(100);
                    player.ganharFragmentosBleyed(1);
                    mostrarMensagem("Recompensa: 100 moedas + 1 Fragmento Bleyed.");
                }
            }
        }
    }

private void comprarEspada() {
    if (player.temEspadaEnferrujada()) {
        mostrarMensagem("Você já possui essa espada.");
        return;
    }
    if (player.getMoedas() < 100) {
        mostrarMensagem("Moedas insuficientes.");
        return;
    }
    player.ganharMoedas(-100);
    player.comprarEspadaEnferrujada();
    mostrarMensagem("Espada Enferrujada equipada.");
}

    // =========================
    // COMBATE
    // =========================

private void atacarMouse(MouseEvent e) {
    if (areaAtual != 1 && areaAtual != 2 && areaAtual != 3 && areaAtual != 4 && areaAtual != 5 && areaAtual != 6 && areaAtual != 7 && areaAtual != 8) return;
    if (dialogoAberto || lojaAberta || inventarioAberto || gameOver || jogoPausado || escolhaFinalAberta || jogoFinalizado) return;

    if (cooldownAtaque > 0) {
        mostrarMensagem("Aguarde para atacar novamente.");
        return;
    }
    cooldownAtaque = COOLDOWN_ATAQUE_FRAMES;

    if ((areaAtual == 2 || areaAtual == 4 || areaAtual == 6 || areaAtual == 8) && boss != null && !boss.isDerrotado()) {
        double dx = player.getX() - boss.getX();
        double dy = player.getY() - boss.getY();
        double distancia = Math.sqrt(dx * dx + dy * dy);

        if (distancia > 130) {
            mostrarMensagem("Muito longe do boss.");
            return;
        }

        boss.receberDano(player.getDano());
        mostrarMensagem("-" + player.getDano() + " HP em " + boss.getNome() + ".");

        if (boss.isDerrotado()) {
            if (areaAtual == 2) {
                bossDerrotado = true;
                drops.add(new Drop("Blood Bleyed Puro", boss.getX(), boss.getY()));
                abrirTelaBossDerrotado("LOUVA-DEUS TITÃ", "Blood Bleyed Puro", "Volte ao Iberê para forjar a Lâmina Bleyed.");
                mostrarMensagem("Louva-Deus Titã derrotado! Pegue o núcleo.");
            } else if (areaAtual == 4) {
                bossValeDerrotado = true;
                drops.add(new Drop("Núcleo Colossal", boss.getX(), boss.getY()));
                abrirTelaBossDerrotado("BESOURO-RINOCERONTE DEVASTADOR", "Núcleo Colossal", "Volte ao Iberê para evoluir a arma Bleyed.");
                mostrarMensagem("Besouro-Rinoceronte derrotado! Pegue o Núcleo Colossal.");
            } else if (areaAtual == 6) {
                bossRubraDerrotado = true;
                drops.add(new Drop("Coração Rubro", boss.getX(), boss.getY()));
                abrirTelaBossDerrotado("HAGARÁR CORROMPIDO", "Coração Rubro", "Volte ao Iberê para desbloquear o Laboratório.");
                mostrarMensagem("Hagarár Corrompido foi derrotado! Pegue o Coração Rubro.");
            } else if (areaAtual == 8) {
                bossFinalDerrotado = true;
                abrirTelaBossDerrotado("FENG DARKRUS MUTADO", "Núcleo Bleyed exposto", "Escolha o destino da ilha.");
                abrirEscolhaFinal();
                mostrarMensagem("Feng Darkrus foi derrotado. Decida o destino do Núcleo Bleyed.");
            }
        }
        return;
    }

    Enemy alvo = null;
    double menorDistancia = 99999;

    for (Enemy inimigo : inimigos) {
        double dx = player.getX() - inimigo.getX();
        double dy = player.getY() - inimigo.getY();
        double distancia = Math.sqrt(dx * dx + dy * dy);

        if (distancia <= 85 && distancia < menorDistancia) {
            menorDistancia = distancia;
            alvo = inimigo;
        }
    }

    if (alvo == null) {
        mostrarMensagem("Muito longe para atacar.");
        return;
    }

    alvo.receberDano(player.getDano());
    mostrarMensagem("-" + player.getDano() + " HP em " + alvo.getTipo());

    if (alvo.estaMorto()) {
        registrarMorteInimigo(alvo);
        inimigos.remove(alvo);

        if (verificarConclusaoMissoes()) {
            return;
        }

        mostrarMensagem(alvo.getTipo() + " derrotado!");
    }
}
private void usarPoderBleyed() {
    if (dialogoAberto || lojaAberta || inventarioAberto || gameOver || jogoPausado || escolhaFinalAberta || jogoFinalizado) return;

    if (armaBleyedNivel <= 0) {
        mostrarMensagem("Você ainda não possui uma arma Bleyed.");
        return;
    }

    if (cooldownPoderBleyed > 0) {
        mostrarMensagem("O poder Bleyed ainda está recarregando.");
        return;
    }

    if (player.getFragmentosBleyed() <= 0) {
        mostrarMensagem("Você precisa de 1 Blood Bleyed para usar o poder.");
        return;
    }

    player.ganharFragmentosBleyed(-1);
    int corrupcaoGanha = armaBleyedNivel >= 3 ? 2 : 1;
    corrupcaoBleyed += corrupcaoGanha;
    if (corrupcaoBleyed > 100) corrupcaoBleyed = 100;

    int danoPoder;
    double alcance;
    if (armaBleyedNivel >= 3) {
        danoPoder = 70;
        alcance = 220;
    } else if (armaBleyedNivel == 2) {
        danoPoder = 50;
        alcance = 180;
    } else {
        danoPoder = 30;
        alcance = 145;
    }
    int atingidos = 0;

    List<Enemy> mortos = new ArrayList<>();
    for (Enemy inimigo : inimigos) {
        double dx = (player.getX() + player.getLargura() / 2) - (inimigo.getX() + inimigo.getLargura() / 2);
        double dy = (player.getY() + player.getAltura() / 2) - (inimigo.getY() + inimigo.getAltura() / 2);
        double distancia = Math.sqrt(dx * dx + dy * dy);

        if (distancia <= alcance) {
            inimigo.receberDano(danoPoder);
            atingidos++;
            if (inimigo.estaMorto()) {
                mortos.add(inimigo);
            }
        }
    }

    for (Enemy morto : mortos) {
        registrarMorteInimigo(morto);
        inimigos.remove(morto);
    }

    cooldownPoderBleyed = COOLDOWN_PODER_BLEYED_FRAMES;

    if (atingidos == 0) {
        mostrarMensagem("Poder Bleyed usado, mas nenhum inimigo foi atingido.");
    } else {
        mostrarMensagem("Poder Bleyed atingiu " + atingidos + " inimigo(s). Corrupção: " + corrupcaoBleyed + "/100");
    }

    verificarConclusaoMissoes();
}

private void registrarMorteInimigo(Enemy alvo) {
    drops.add(new Drop(alvo.getDropTipo(), alvo.getX(), alvo.getY()));

    if (alvo.getTipo().equals("Rato Infectado")) {
        ratosMortos++;
    } else if (alvo.getTipo().equals("Caranguejo Mutante")) {
        caranguejosMortos++;
    } else if (alvo.getTipo().equals("Morcego Infectado")) {
        morcegosMortos++;
    } else if (alvo.getTipo().equals("Javali Blindado")) {
        javalisMortos++;
    } else if (alvo.getTipo().equals("Cobra Gigante")) {
        cobrasMortas++;
    } else if (alvo.getTipo().equals("Escorpião Ácido")) {
        escorpioesMortos++;
    } else if (alvo.getTipo().equals("Lobo Infectado")) {
        lobosMortos++;
    } else if (alvo.getTipo().equals("Raiz Carnívora")) {
        raizesMortas++;
    } else if (alvo.getTipo().equals("Ave Rubra")) {
        avesRubrasMortas++;
    } else if (alvo.getTipo().equals("Experimento Falho")) {
        experimentosMortos++;
    } else if (alvo.getTipo().equals("Soldado Infectado")) {
        soldadosMortos++;
    } else if (alvo.getTipo().equals("Híbrido Mutante")) {
        hibridosMortos++;
    }
}

private boolean verificarConclusaoMissoes() {
    if (missaoFlorestaAceita
            && !missaoFlorestaConcluida
            && caranguejosMortos >= ALVO_CARANGUEJOS
            && morcegosMortos >= ALVO_MORCEGOS) {
        missaoFlorestaConcluida = true;
        inimigos.clear();
        mostrarMensagem("Missão da floresta concluída. Use o portal azul para voltar ao Iberê.");
        return true;
    }

    if (ratosMortos >= ALVO_RATOS && !missaoConcluida) {
        missaoConcluida = true;
        inimigos.clear();
        mostrarMensagem("Missão concluída. Use o portal azul para voltar ao Iberê.");
        return true;
    }

    if (missaoValeAceita
            && !missaoValeConcluida
            && javalisMortos >= ALVO_JAVALIS
            && cobrasMortas >= ALVO_COBRAS
            && escorpioesMortos >= ALVO_ESCORPIOES) {
        missaoValeConcluida = true;
        inimigos.clear();
        mostrarMensagem("Missão do Vale concluída. Use o portal azul para voltar ao Iberê.");
        return true;
    }

    if (missaoRubraAceita
            && !missaoRubraConcluida
            && lobosMortos >= ALVO_LOBOS
            && raizesMortas >= ALVO_RAIZES
            && avesRubrasMortas >= ALVO_AVES_RUBRAS) {
        missaoRubraConcluida = true;
        inimigos.clear();
        mostrarMensagem("Missão da Floresta Rubra concluída. Use o portal azul para voltar ao Iberê.");
        return true;
    }

    if (missaoLaboratorioAceita
            && !missaoLaboratorioConcluida
            && experimentosMortos >= ALVO_EXPERIMENTOS
            && soldadosMortos >= ALVO_SOLDADOS
            && hibridosMortos >= ALVO_HIBRIDOS) {
        missaoLaboratorioConcluida = true;
        inimigos.clear();
        mostrarMensagem("Missão do Laboratório concluída. Use o portal azul para voltar ao Iberê.");
        return true;
    }

    return false;
}


private boolean deveMostrarPortalRetornoIbere() {
    if (areaAtual == 1) {
        return (missaoConcluida && !missaoEntregue)
                || (missaoFlorestaConcluida && !missaoFlorestaEntregue);
    }
    if (areaAtual == 3) {
        return missaoValeConcluida && !missaoValeEntregue;
    }
    if (areaAtual == 5) {
        return missaoRubraConcluida && !missaoRubraEntregue;
    }
    if (areaAtual == 7) {
        return missaoLaboratorioConcluida && !missaoLaboratorioEntregue;
    }
    return false;
}

private void verificarPortalRetornoIbere() {
    if (!deveMostrarPortalRetornoIbere()) return;

    boolean entrou =
            player.getX() > 260 &&
            player.getX() < 390 &&
            player.getY() > 980 &&
            player.getY() < 1110;

    if (entrou) {
        areaAtual = 0;
        inimigos.clear();
        drops.clear();
        boss = null;
        areaDasWaves = -1;
        waveAtual = 0;
        cooldownProximaWave = 0;
        player.setPosicao(850, 820);
        cameraX = 0;
        cameraY = 0;
        mostrarMensagem("Você voltou para a aldeia Akarum. Fale com Iberê.");
    }
}

private void desenharPortalRetornoIbere() {
    if (!deveMostrarPortalRetornoIbere()) return;

    double portalRetornoX = 260;
    double portalRetornoY = 980;
    double portalRetornoLargura = 130;
    double portalRetornoAltura = 130;

    if (!desenharSpriteCentralizadoRetorno("portal_retorno",
            portalRetornoX - cameraX,
            portalRetornoY - cameraY,
            portalRetornoLargura,
            portalRetornoAltura,
            190,
            190)) {
        gc.setFill(Color.rgb(0, 191, 255));
        gc.fillRect(portalRetornoX - cameraX, portalRetornoY - cameraY, portalRetornoLargura, portalRetornoAltura);
        gc.setStroke(Color.WHITE);
        gc.strokeRect(portalRetornoX - cameraX, portalRetornoY - cameraY, portalRetornoLargura, portalRetornoAltura);
    }

    gc.setFill(Color.WHITE);
    gc.setFont(Font.font(14));
    gc.fillText("Voltar ao Iberê", 245 - cameraX, 970 - cameraY);
}

        // =========================
    // PORTAIS / ÁREAS
    // =========================

private void verificarPortalFloresta() {
        if (colideComArea(portalX, portalY, portalLargura, portalAltura)) {
            if (!florestaLiberada) {
                mostrarMensagem("Fale com Iberê antes de entrar na floresta.");
                player.mover(0, 6);
            } else if (!missaoEntregue) {
                areaAtual = 1;
                dialogoAberto = false;
                lojaAberta = false;
                player.setPosicao(1000, 950);
                iniciarSistemaWaves(1);
                mostrarMensagem("Você entrou na Floresta Sombria.");
} else {
    areaAtual = 1;
    dialogoAberto = false;
    lojaAberta = false;
    player.setPosicao(1000, 950);
    iniciarSistemaWaves(1);
    mostrarMensagem("Você entrou na Floresta Sombria.");
}
        }
    }
    private void verificarPortalBoss() {
    if (areaAtual != 1) return;
    if (!bossLiberado) return;

    if (bossDerrotado) {
        mostrarMensagem("O Louva-Deus Titã já foi derrotado.");
        return;
    }

    boolean entrouPortal =
            player.getX() > 1500 &&
            player.getX() < 1580 &&
            player.getY() > 650 &&
            player.getY() < 760;
    if (entrouPortal) {
        areaAtual = 2;
        player.setPosicao(400, 350);
        cameraX = 0;
        cameraY = 0;
        boss = new Boss("Louva-Deus Titã", 800, 350, 450, 22, 1.15);
        mostrarMensagem("Você entrou na Clareira do Titã.");
    }
}
    private boolean estaPertoDoNpc(Npc npc) {
        double px = player.getX() + player.getLargura() / 2;
        double py = player.getY() + player.getAltura() / 2;
        double nx = npc.getX() + npc.getLargura() / 2;
        double ny = npc.getY() + npc.getAltura() / 2;
        double dx = px - nx;
        double dy = py - ny;
        return Math.sqrt(dx * dx + dy * dy) < 90;
    }
    private boolean colideComArea(double x, double y, double largura, double altura) {
        return player.getX() < x + largura
                && player.getX() + player.getLargura() > x
                && player.getY() < y + altura
                && player.getY() + player.getAltura() > y;
    }
    private void moverComColisao(double dx, double dy) {
        player.mover(dx, 0);
        if (temColisao()) player.mover(-dx, 0);
        player.mover(0, dy);
        if (temColisao()) player.mover(0, -dy);
    }
    private boolean temColisao() {
        if (player.getX() < 0) return true;
        if (player.getY() < 0) return true;
        if (player.getX() + player.getLargura() > mundoLargura) return true;
        if (player.getY() + player.getAltura() > mundoAltura) return true;
        if (areaAtual == 0) {
            if (player.getY() + player.getAltura() > 1050) return true;
            return colideComArea(destrocoX, destrocoY, destrocoLargura, destrocoAltura);
        }
        return false;
    }
    private void mostrarMensagem(String texto) {
        mensagemTela = texto;
        tempoMensagem = 120;
    }
    private void atualizarMensagem() {
        if (tempoMensagem > 0) tempoMensagem--;
        else mensagemTela = "";
    }
    private void atualizarCamera() {
        cameraX = player.getX() + player.getLargura() / 2 - canvas.getWidth() / 2;
        cameraY = player.getY() + player.getAltura() / 2 - canvas.getHeight() / 2;
        if (cameraX < 0) cameraX = 0;
        if (cameraY < 0) cameraY = 0;

        double maxCameraX = Math.max(0, mundoLargura - canvas.getWidth());
        double maxCameraY = Math.max(0, mundoAltura - canvas.getHeight());

        if (cameraX > maxCameraX) cameraX = maxCameraX;
        if (cameraY > maxCameraY) cameraY = maxCameraY;
    }
        // =========================
    // RENDERIZAÇÃO
    // =========================

private void render() {
    gc.clearRect(0, 0, canvas.getWidth(), canvas.getHeight());
    if (areaAtual == 0) {
        desenharCosta();
        desenharPortalFloresta();
        desenharRecursos();
        desenharNpc();
        if (recursoPerto() != null) {
            desenharAvisoColeta();
        }
        if (estaPertoDoNpc(ibere)) {
            desenharAvisoInteracao();
        }
    }
if (areaAtual == 1) {
    desenharFloresta();
    desenharPortalRetornoIbere();
    desenharPortalBoss();
    desenharPortalVale();
    desenharInimigos();
}
    if (areaAtual == 2) {
        desenharClareiraBoss();
        if (boss != null && !boss.isDerrotado()) {
            desenharBoss();
        }
    }
    if (areaAtual == 3) {
        desenharVale();
        desenharPortalRetornoIbere();
        desenharPortalBossVale();
        desenharPortalFlorestaRubra();
        desenharInimigos();
    }
    if (areaAtual == 4) {
        desenharArenaBesouro();
        if (boss != null && !boss.isDerrotado()) {
            desenharBoss();
        }
    }
    if (areaAtual == 5) {
        desenharFlorestaRubra();
        desenharPortalRetornoIbere();
        desenharPortalBossRubra();
        desenharPortalLaboratorio();
        desenharInimigos();
    }
    if (areaAtual == 6) {
        desenharArenaHagarar();
        if (boss != null && !boss.isDerrotado()) {
            desenharBoss();
        }
    }
    if (areaAtual == 7) {
        desenharLaboratorioEscondido();
        desenharPortalRetornoIbere();
        desenharPortalFeng();
        desenharInimigos();
    }
    if (areaAtual == 8) {
        desenharArenaFeng();
        if (boss != null && !boss.isDerrotado()) {
            desenharBoss();
        }
    }
    desenharPlayer();
    if (!drops.isEmpty()) desenharDrops();
    desenharHUD();
    if (dialogoAberto) desenharDialogo();
    if (tempoMensagem > 0) desenharMensagemTela();
    if (telaBossDerrotadoAberta) desenharTelaBossDerrotado();
    if (inventarioAberto) desenharInventario();
    if (escolhaFinalAberta) desenharEscolhaFinal();
    if (jogoFinalizado) desenharTelaFinal();
    if (gameOver) desenharGameOver();
}
    private void desenharMapa() {
        if (areaAtual == 0) desenharCosta();
        else desenharFloresta();
    }

    private void carregarSprites() {
        carregarSprite("player", "player.png");
        carregarSprite("ibere", "ibere_akarum.png");

        carregarSprite("Rato Infectado", "rato_infectado.png");
        carregarSprite("Caranguejo Mutante", "caranguejo_mutante.png");
        carregarSprite("Morcego Infectado", "morcego_infectado.png");
        carregarSprite("Javali Blindado", "javali_blindado.png");
        carregarSprite("Cobra Gigante", "cobra_gigante.png");
        carregarSprite("Escorpião Ácido", "escorpiao_acido.png");
        carregarSprite("Lobo Infectado", "lobo_infectado.png");
        carregarSprite("Raiz Carnívora", "raiz_carnivora.png");
        carregarSprite("Ave Rubra", "ave_rubra.png");
        carregarSprite("Experimento Falho", "experimento_falho.png");
        carregarSprite("Soldado Infectado", "soldado_infectado.png");
        carregarSprite("Híbrido Mutante", "hibrido_mutante.png");

        carregarSprite("Louva-Deus Titã", "boss_louva_deus_tita.png");
        carregarSprite("Besouro-Rinoceronte Devastador", "boss_besouro_rinoceronte.png");
        carregarSprite("Hagarár Corrompido", "boss_hagarar_corrompido.png");
        carregarSprite("Feng Darkrus Mutado", "boss_feng_darkrus_mutado.png");

        carregarSprite("Madeira", "item_madeira.png");
        carregarSprite("Pedra", "item_pedra.png");
        carregarSprite("Metal", "item_metal.png");
        carregarSprite("Blood Bleyed", "item_blood_bleyed_impuro.png");
        carregarSprite("Blood Bleyed Puro", "item_blood_bleyed_puro.png");
        carregarSprite("Núcleo Colossal", "item_nucleo_colossal.png");
        carregarSprite("Coração Rubro", "item_coracao_rubro.png");
        carregarSprite("drop_generico", "item_drop_generico.png");

        carregarSprite("portal_floresta", "portal_floresta.png");
        carregarSprite("portal_retorno", "portal_retorno.png");
        carregarSprite("portal_boss", "portal_boss.png");
        carregarSprite("portal_vale", "portal_vale.png");
        carregarSprite("portal_rubra", "portal_rubra.png");
        carregarSprite("portal_laboratorio", "portal_laboratorio.png");
        carregarSprite("portal_feng", "portal_feng.png");

        carregarSprite("cenario_destroco_aviao", "cenario_destroco_aviao.png");
        carregarSprite("cenario_arvore_sombria", "cenario_arvore_sombria.png");
        carregarSprite("cenario_arvore_rubra", "cenario_arvore_rubra.png");
        carregarSprite("cenario_rocha_ossuda", "cenario_rocha_ossuda.png");
        carregarSprite("cenario_capsula_lab", "cenario_capsula_lab.png");
        carregarSprite("cenario_nucleo_bleyed", "cenario_nucleo_bleyed.png");

        carregarSprite("mapa_costa", "mapa_costa.png");
        carregarSprite("mapa_floresta", "mapa_floresta.png");
        carregarSprite("mapa_clareira_tita", "mapa_clareira_tita.png");
        carregarSprite("mapa_vale", "mapa_vale.png");
        carregarSprite("mapa_arena_besouro", "mapa_arena_besouro.png");
        carregarSprite("mapa_floresta_rubra", "mapa_floresta_rubra.png");
        carregarSprite("mapa_arena_hagarar", "mapa_arena_hagarar.png");
        carregarSprite("mapa_laboratorio", "mapa_laboratorio.png");
        carregarSprite("mapa_nucleo_bleyed", "mapa_nucleo_bleyed.png");
    }

    private void carregarSprite(String chave, String arquivo) {
        try (InputStream entrada = getClass().getResourceAsStream("/assets/" + arquivo)) {
            if (entrada != null) {
                sprites.put(chave, new Image(entrada));
            }
        } catch (Exception ex) {
            System.err.println("Erro ao carregar sprite " + arquivo + ": " + ex.getMessage());
        }
    }

    private boolean desenharSprite(String chave, double x, double y, double largura, double altura) {
        Image sprite = sprites.get(chave);
        if (sprite == null || sprite.isError()) return false;
        gc.setImageSmoothing(false);
        gc.drawImage(sprite, x, y, largura, altura);
        return true;
    }

    private double larguraCenarioMundo() {
        return Math.max(mundoLargura, canvas.getWidth());
    }

    private double alturaCenarioMundo() {
        return Math.max(mundoAltura, canvas.getHeight());
    }

    private boolean desenharMapaMundo(String chave) {
        return desenharSprite(chave, -cameraX, -cameraY, larguraCenarioMundo(), alturaCenarioMundo());
    }

    private boolean desenharSpriteCentralizadoRetorno(String chave, double x, double y, double hitLargura, double hitAltura, double larguraVisual, double alturaVisual) {
        double dx = x + hitLargura / 2 - larguraVisual / 2;
        double dy = y + hitAltura / 2 - alturaVisual / 2;
        return desenharSprite(chave, dx, dy, larguraVisual, alturaVisual);
    }

    private double larguraVisualInimigo(String tipo) {
        if (tipo.equals("Rato Infectado")) return 58;
        if (tipo.equals("Caranguejo Mutante")) return 76;
        if (tipo.equals("Morcego Infectado")) return 74;
        if (tipo.equals("Javali Blindado")) return 96;
        if (tipo.equals("Cobra Gigante")) return 104;
        if (tipo.equals("Escorpião Ácido")) return 96;
        if (tipo.equals("Lobo Infectado")) return 98;
        if (tipo.equals("Raiz Carnívora")) return 104;
        if (tipo.equals("Ave Rubra")) return 82;
        if (tipo.equals("Experimento Falho")) return 72;
        if (tipo.equals("Soldado Infectado")) return 66;
        if (tipo.equals("Híbrido Mutante")) return 110;
        return 70;
    }

    private double alturaVisualInimigo(String tipo) {
        if (tipo.equals("Rato Infectado")) return 46;
        if (tipo.equals("Caranguejo Mutante")) return 62;
        if (tipo.equals("Morcego Infectado")) return 62;
        if (tipo.equals("Javali Blindado")) return 78;
        if (tipo.equals("Cobra Gigante")) return 104;
        if (tipo.equals("Escorpião Ácido")) return 96;
        if (tipo.equals("Lobo Infectado")) return 82;
        if (tipo.equals("Raiz Carnívora")) return 104;
        if (tipo.equals("Ave Rubra")) return 92;
        if (tipo.equals("Experimento Falho")) return 86;
        if (tipo.equals("Soldado Infectado")) return 86;
        if (tipo.equals("Híbrido Mutante")) return 118;
        return 70;
    }

    private double larguraVisualBoss(String nome) {
        if (nome.equals("Louva-Deus Titã")) return 230;
        if (nome.equals("Besouro-Rinoceronte Devastador")) return 250;
        if (nome.equals("Hagarár Corrompido")) return 255;
        if (nome.equals("Feng Darkrus Mutado")) return 220;
        return 220;
    }

    private double alturaVisualBoss(String nome) {
        if (nome.equals("Louva-Deus Titã")) return 230;
        if (nome.equals("Besouro-Rinoceronte Devastador")) return 210;
        if (nome.equals("Hagarár Corrompido")) return 210;
        if (nome.equals("Feng Darkrus Mutado")) return 230;
        return 220;
    }

    private String spriteParaDrop(String tipo) {
        if (tipo == null) return "drop_generico";
        if (tipo.equals("Blood Bleyed Puro")) return "Blood Bleyed Puro";
        if (tipo.equals("Blood Bleyed")) return "Blood Bleyed";
        if (tipo.equals("Núcleo Colossal")) return "Núcleo Colossal";
        if (tipo.equals("Coração Rubro")) return "Coração Rubro";
        if (tipo.equals("Madeira")) return "Madeira";
        if (tipo.equals("Pedra")) return "Pedra";
        if (tipo.equals("Metal")) return "Metal";
        return "drop_generico";
    }
private void desenharCosta() {
        if (!desenharMapaMundo("mapa_costa")) {
            gc.setFill(Color.DARKGREEN);
            gc.fillRect(-cameraX, -cameraY, larguraCenarioMundo(), alturaCenarioMundo());
            gc.setFill(Color.SANDYBROWN);
            gc.fillRect(-cameraX, 850 - cameraY, larguraCenarioMundo(), Math.max(350, canvas.getHeight() - (850 - cameraY)));
            gc.setFill(Color.DARKBLUE);
            gc.fillRect(-cameraX, 1050 - cameraY, larguraCenarioMundo(), Math.max(150, canvas.getHeight() - (1050 - cameraY)));
        }
        if (!desenharSprite("cenario_destroco_aviao", destrocoX - 18 - cameraX, destrocoY - 34 - cameraY, 270, 130)) {
            gc.setFill(Color.GRAY);
            gc.fillRect(destrocoX - cameraX, destrocoY - cameraY, destrocoLargura, destrocoAltura);
        }
    }
private void desenharFloresta() {
        if (!desenharMapaMundo("mapa_floresta")) {
            gc.setFill(Color.rgb(10, 45, 20));
            gc.fillRect(-cameraX, -cameraY, larguraCenarioMundo(), alturaCenarioMundo());
            gc.setFill(Color.rgb(35, 20, 10));
            gc.fillRect(-cameraX, 900 - cameraY, larguraCenarioMundo(), Math.max(300, canvas.getHeight() - (900 - cameraY)));
        }
        desenharSprite("cenario_arvore_sombria", 210 - cameraX, 210 - cameraY, 96, 96);
        desenharSprite("cenario_arvore_sombria", 560 - cameraX, 110 - cameraY, 120, 120);
        desenharSprite("cenario_arvore_sombria", 1280 - cameraX, 230 - cameraY, 115, 115);
        desenharSprite("cenario_arvore_sombria", 1600 - cameraX, 820 - cameraY, 110, 110);
        desenharSprite("cenario_rocha_ossuda", 760 - cameraX, 980 - cameraY, 80, 80);
    }
private void desenharPortalFloresta() {
        if (!desenharSprite("portal_floresta", portalX - cameraX - 20, portalY - cameraY - 15, portalLargura + 40, portalAltura + 60)) {
            gc.setFill(Color.rgb(20, 80, 20));
            gc.fillRect(portalX - cameraX, portalY - cameraY, portalLargura, portalAltura);
        }
        gc.setFill(Color.WHITE);
        gc.setFont(Font.font(14));
        gc.fillText("Entrada da Floresta", portalX - cameraX + 25, portalY - cameraY - 8);
    }
private void desenharNpc() {
        if (!desenharSpriteCentralizadoRetorno("ibere", ibere.getX() - cameraX, ibere.getY() - cameraY, ibere.getLargura(), ibere.getAltura(), 58, 72)) {
            gc.setFill(Color.BROWN);
            gc.fillRect(ibere.getX() - cameraX, ibere.getY() - cameraY, ibere.getLargura(), ibere.getAltura());
        }
        gc.setFill(Color.WHITE);
        gc.setFont(Font.font(14));
        gc.fillText(ibere.getNome(), ibere.getX() - cameraX - 20, ibere.getY() - cameraY - 8);
    }
private void desenharRecursos() {
        if (areaAtual != 0) return;
        for (Recurso recurso : recursos) {
            if (recurso.isColetado()) continue;
            if (!desenharSprite(recurso.getTipo(), recurso.getX() - cameraX - 8, recurso.getY() - cameraY - 8, 50, 50)) {
                gc.setFill(recurso.getCor());
                gc.fillRect(recurso.getX() - cameraX, recurso.getY() - cameraY, recurso.getLargura(), recurso.getAltura());
            }
            gc.setFill(Color.WHITE);
            gc.setFont(Font.font(12));
            gc.fillText(recurso.getTipo(), recurso.getX() - cameraX - 5, recurso.getY() - cameraY - 6);
        }
    }

    private void desenharAvisoColeta() {
        gc.setFill(Color.WHITE);
        gc.setFont(Font.font(18));
        gc.fillText("Pressione E para coletar", canvas.getWidth() / 2 - 105, canvas.getHeight() - 110);
    }
private void desenharPlayer() {
        if (!desenharSpriteCentralizadoRetorno("player", player.getX() - cameraX, player.getY() - cameraY, player.getLargura(), player.getAltura(), 56, 64)) {
            gc.setFill(Color.LIMEGREEN);
            gc.fillRect(player.getX() - cameraX, player.getY() - cameraY, player.getLargura(), player.getAltura());
        }
    }
private void desenharInimigos() {
        for (Enemy inimigo : inimigos) {
            double larguraVisual = larguraVisualInimigo(inimigo.getTipo());
            double alturaVisual = alturaVisualInimigo(inimigo.getTipo());
            boolean temSprite = desenharSpriteCentralizadoRetorno(inimigo.getTipo(), inimigo.getX() - cameraX, inimigo.getY() - cameraY, inimigo.getLargura(), inimigo.getAltura(), larguraVisual, alturaVisual);
            if (!temSprite) {
                if (inimigo.getTipo().equals("Rato Infectado")) gc.setFill(Color.DARKRED);
                else if (inimigo.getTipo().equals("Caranguejo Mutante")) gc.setFill(Color.ORANGERED);
                else if (inimigo.getTipo().equals("Morcego Infectado")) gc.setFill(Color.PURPLE);
                else if (inimigo.getTipo().equals("Javali Blindado")) gc.setFill(Color.SADDLEBROWN);
                else if (inimigo.getTipo().equals("Cobra Gigante")) gc.setFill(Color.DARKSEAGREEN);
                else if (inimigo.getTipo().equals("Escorpião Ácido")) gc.setFill(Color.DARKORANGE);
                else if (inimigo.getTipo().equals("Lobo Infectado")) gc.setFill(Color.DARKRED);
                else if (inimigo.getTipo().equals("Raiz Carnívora")) gc.setFill(Color.FIREBRICK);
                else if (inimigo.getTipo().equals("Ave Rubra")) gc.setFill(Color.CRIMSON);
                else if (inimigo.getTipo().equals("Experimento Falho")) gc.setFill(Color.LIMEGREEN);
                else if (inimigo.getTipo().equals("Soldado Infectado")) gc.setFill(Color.GRAY);
                else if (inimigo.getTipo().equals("Híbrido Mutante")) gc.setFill(Color.DARKRED);
                else gc.setFill(Color.RED);
                gc.fillRect(inimigo.getX() - cameraX, inimigo.getY() - cameraY, inimigo.getLargura(), inimigo.getAltura());
            }
            gc.setFill(Color.WHITE);
            gc.setFont(Font.font(12));
            gc.fillText(inimigo.getTipo() + " HP: " + inimigo.getVida(), inimigo.getX() - cameraX - 25, inimigo.getY() - cameraY - 8);
        }
    }

        // =========================
    // HUD / UI DO CANVAS
    // =========================

private void desenharHUD() {
        double x = 12;
        double y = 12;
        double w = 360;
        double h = 275;

        gc.setFill(Color.rgb(0, 0, 0, 0.78));
        gc.fillRect(x, y, w, h);
        gc.setStroke(Color.rgb(160, 30, 30));
        gc.strokeRect(x, y, w, h);

        String areaNome;
        if (areaAtual == 0) {
            areaNome = "Costa";
        } else if (areaAtual == 1) {
            areaNome = "Floresta";
        } else if (areaAtual == 2) {
            areaNome = "Clareira do Titã";
        } else if (areaAtual == 3) {
            areaNome = "Vale dos Colossos";
        } else if (areaAtual == 4) {
            areaNome = "Arena do Besouro";
        } else if (areaAtual == 5) {
            areaNome = "Floresta Rubra";
        } else if (areaAtual == 6) {
            areaNome = "Arena de Hagarár";
        } else if (areaAtual == 7) {
            areaNome = "Laboratório Escondido";
        } else if (areaAtual == 8) {
            areaNome = "Núcleo Bleyed";
        } else {
            areaNome = "Desconhecida";
        }

        gc.setFill(Color.WHITE);
        gc.setFont(Font.font(18));
        gc.fillText("THE FORGOTTEN ISLAND", x + 18, y + 28);

        gc.setFont(Font.font(14));
        gc.setFill(Color.LIGHTGRAY);
        gc.fillText("Área: " + areaNome, x + 18, y + 52);

        desenharBarraHUD(x + 18, y + 68, 210, 16, player.getVida(), player.getVidaMaxima(), Color.DARKRED, Color.LIMEGREEN);
        gc.setFill(Color.WHITE);
        gc.setFont(Font.font(13));
        gc.fillText("HP " + player.getVida() + "/" + player.getVidaMaxima(), x + 236, y + 81);

        desenharBarraHUD(x + 18, y + 94, 210, 13, corrupcaoBleyed, 100, Color.rgb(45, 20, 60), Color.MEDIUMPURPLE);
        gc.setFill(Color.WHITE);
        gc.fillText("Corrupção " + corrupcaoBleyed + "/100", x + 236, y + 106);

        gc.setFont(Font.font(14));
        gc.setFill(Color.YELLOW);
        gc.fillText("Moedas: " + player.getMoedas(), x + 18, y + 132);
        gc.setFill(Color.CRIMSON);
        gc.fillText("Blood Bleyed: " + player.getFragmentosBleyed(), x + 150, y + 132);
        gc.setFill(Color.WHITE);
        gc.fillText("Dano: " + player.getDano(), x + 18, y + 155);
        gc.fillText("Defesa: " + player.getDefesa(), x + 150, y + 155);

        String nomeArma = "Nenhuma";
        if (armaBleyedNivel == 1) nomeArma = "Lâmina Bleyed";
        else if (armaBleyedNivel == 2) nomeArma = "Garra Bleyed";
        else if (armaBleyedNivel >= 3) nomeArma = "Predadora Bleyed";
        gc.setFill(Color.LIGHTGRAY);
        gc.fillText("Arma Bleyed: " + nomeArma, x + 18, y + 180);

        if (areaUsaWaves() && !missaoDaAreaConcluida(areaAtual)) {
            gc.setFill(Color.LIGHTGRAY);
            gc.fillText("Wave: " + Math.min(waveAtual + (inimigos.isEmpty() ? 1 : 0), 3) + "/3", x + 236, y + 180);
        }

        gc.setFill(Color.WHITE);
        gc.setFont(Font.font(13));
        if (!missaoEntregue) {
            gc.fillText("Missão Costa: Ratos " + ratosMortos + "/" + ALVO_RATOS, x + 18, y + 210);
        } else if (missaoFlorestaAceita && !missaoFlorestaEntregue) {
            gc.fillText("Missão Floresta: Caranguejo " + caranguejosMortos + "/1 | Morcego " + morcegosMortos + "/1", x + 18, y + 210);
        } else if (missaoValeAceita && !missaoValeEntregue) {
            gc.fillText("Vale: Javali " + javalisMortos + "/" + ALVO_JAVALIS + " | Cobra " + cobrasMortas + "/" + ALVO_COBRAS + " | Escorpião " + escorpioesMortos + "/" + ALVO_ESCORPIOES, x + 18, y + 210);
        } else if (missaoRubraAceita && !missaoRubraEntregue) {
            gc.fillText("Rubra: Lobo " + lobosMortos + "/" + ALVO_LOBOS + " | Raiz " + raizesMortas + "/" + ALVO_RAIZES + " | Ave " + avesRubrasMortas + "/" + ALVO_AVES_RUBRAS, x + 18, y + 210);
        } else if (missaoLaboratorioAceita && !missaoLaboratorioEntregue) {
            gc.fillText("Lab: Exp. " + experimentosMortos + "/" + ALVO_EXPERIMENTOS + " | Sold. " + soldadosMortos + "/" + ALVO_SOLDADOS + " | Híb. " + hibridosMortos + "/" + ALVO_HIBRIDOS, x + 18, y + 210);
        } else {
            gc.fillText("Objetivo: fale com Iberê ou explore a área liberada.", x + 18, y + 210);
        }

        gc.setFill(Color.GRAY);
        gc.setFont(Font.font(12));
        gc.fillText("WASD mover | Mouse atacar | E interagir/coletar | I inventário | ESC pausar", x + 18, y + 246);
        if (armaBleyedNivel > 0) {
            gc.fillText("F poder Bleyed", x + 18, y + 264);
        }
    }

    private void desenharBarraHUD(double x, double y, double w, double h, double valor, double maximo, Color fundo, Color frente) {
        double porcentagem = maximo <= 0 ? 0 : valor / maximo;
        if (porcentagem < 0) porcentagem = 0;
        if (porcentagem > 1) porcentagem = 1;
        gc.setFill(fundo);
        gc.fillRect(x, y, w, h);
        gc.setFill(frente);
        gc.fillRect(x, y, w * porcentagem, h);
        gc.setStroke(Color.WHITE);
        gc.strokeRect(x, y, w, h);
    }

    private void desenharAvisoInteracao() {
        gc.setFill(Color.WHITE);
        gc.setFont(Font.font(18));
        gc.fillText("Pressione E para falar", canvas.getWidth() / 2 - 95, canvas.getHeight() - 80);
    }
    private void desenharMensagemTela() {
        gc.setFill(Color.rgb(0, 0, 0, 0.75));
        gc.fillRect(canvas.getWidth() / 2 - 260, 40, 520, 50);
        gc.setStroke(Color.WHITE);
        gc.strokeRect(canvas.getWidth() / 2 - 260, 40, 520, 50);
        gc.setFill(Color.WHITE);
        gc.setFont(Font.font(18));
        gc.fillText(mensagemTela, canvas.getWidth() / 2 - 230, 72);
    }

private void abrirTelaBossDerrotado(String titulo, String item, String proximoPasso) {
    tituloBossDerrotado = titulo;
    itemBossDerrotado = item;
    proximoPassoBossDerrotado = proximoPasso;
    tempoTelaBossDerrotado = 240;
    telaBossDerrotadoAberta = true;
}

private void atualizarOverlayBossDerrotado() {
    if (!telaBossDerrotadoAberta) return;
    if (tempoTelaBossDerrotado > 0) {
        tempoTelaBossDerrotado--;
    } else {
        telaBossDerrotadoAberta = false;
    }
}

private void desenharTelaBossDerrotado() {
    double cx = canvas.getWidth() / 2;
    double y = 110;
    gc.setFill(Color.rgb(0, 0, 0, 0.84));
    gc.fillRect(cx - 360, y, 720, 230);
    gc.setStroke(Color.YELLOW);
    gc.strokeRect(cx - 360, y, 720, 230);

    gc.setFill(Color.YELLOW);
    gc.setFont(Font.font(32));
    gc.fillText("BOSS DERROTADO", cx - 155, y + 52);

    gc.setFill(Color.WHITE);
    gc.setFont(Font.font(24));
    gc.fillText(tituloBossDerrotado, cx - 210, y + 98);

    gc.setFont(Font.font(18));
    gc.setFill(Color.LIGHTGREEN);
    gc.fillText("Item liberado: " + itemBossDerrotado, cx - 220, y + 145);

    gc.setFill(Color.LIGHTGRAY);
    gc.fillText(proximoPassoBossDerrotado, cx - 220, y + 180);

    gc.setFill(Color.GRAY);
    gc.setFont(Font.font(13));
    gc.fillText("O aviso desaparece automaticamente.", cx - 105, y + 212);
}

private void abrirEscolhaFinal() {
    if (jogoFinalizado) return;
    escolhaFinalAberta = true;
    dialogoAberto = false;
    lojaAberta = false;
    inventarioAberto = false;
}

private void escolherFinal(String finalId) {
    if (!escolhaFinalAberta) return;
    if ("HERDEIRO".equals(finalId) && corrupcaoBleyed < 76) {
        mostrarMensagem("O Núcleo rejeita você. Corrupção insuficiente.");
        return;
    }
    finalEscolhido = finalId;
    jogoFinalizado = true;
    escolhaFinalAberta = false;
    salvarJogo();
}

private String getTituloFinal() {
    if ("CURA".equals(finalEscolhido)) return "FINAL — A CURA";
    if ("EXECUCAO".equals(finalEscolhido)) return "FINAL — EXECUÇÃO";
    if ("HERDEIRO".equals(finalEscolhido)) return "FINAL SECRETO — HERDEIRO DO BLEYED";
    return "FINAL";
}

private String[] getTextoFinal() {
    if ("CURA".equals(finalEscolhido)) {
        return new String[] {
            "Você usa os dados de Feng para criar uma cura parcial.",
            "Por um instante, Feng recupera a consciência e entende a destruição que causou.",
            "A Ilha Dravenor é colocada em quarentena permanente.",
            "Mesmo assim, algo ainda pulsa nas profundezas."
        };
    }
    if ("EXECUCAO".equals(finalEscolhido)) {
        return new String[] {
            "Você executa Feng e destrói o laboratório.",
            "Sem ele, ninguém consegue concluir uma cura definitiva.",
            "A ilha permanece contaminada.",
            "Na costa, um navio desconhecido se aproxima de Dravenor."
        };
    }
    if ("HERDEIRO".equals(finalEscolhido)) {
        return new String[] {
            "Você absorve o Núcleo Bleyed.",
            "As criaturas param de atacar e a ilha inteira fica em silêncio.",
            "Seus olhos brilham na escuridão enquanto barcos surgem no horizonte.",
            "O ciclo recomeça."
        };
    }
    return new String[] {"A história foi concluída."};
}

private void desenharEscolhaFinal() {
    gc.setFill(Color.rgb(0, 0, 0, 0.9));
    gc.fillRect(0, 0, canvas.getWidth(), canvas.getHeight());

    gc.setStroke(Color.CRIMSON);
    gc.strokeRect(180, 90, canvas.getWidth() - 360, canvas.getHeight() - 180);

    gc.setFill(Color.WHITE);
    gc.setFont(Font.font(34));
    gc.fillText("O DESTINO DO BLEYED", 240, 160);

    gc.setFont(Font.font(19));
    gc.fillText("Feng caiu. O Núcleo Bleyed ainda pulsa diante de você.", 240, 215);
    gc.fillText("Escolha o final da campanha:", 240, 250);

    gc.setFont(Font.font(22));
    gc.setFill(Color.LIGHTGREEN);
    gc.fillText("[1] Curar Feng e tentar criar uma cura parcial", 260, 330);

    gc.setFill(Color.ORANGERED);
    gc.fillText("[2] Matar Feng e destruir o laboratório", 260, 385);

    if (corrupcaoBleyed >= 76) {
        gc.setFill(Color.MEDIUMPURPLE);
        gc.fillText("[3] Absorver o Núcleo Bleyed", 260, 440);
    } else {
        gc.setFill(Color.GRAY);
        gc.fillText("[3] Final secreto bloqueado — Corrupção " + corrupcaoBleyed + "/76", 260, 440);
    }

    gc.setFill(Color.LIGHTGRAY);
    gc.setFont(Font.font(16));
    gc.fillText("A escolha será salva automaticamente.", 260, 510);
}

private void desenharTelaFinal() {
    gc.setFill(Color.rgb(0, 0, 0, 0.92));
    gc.fillRect(0, 0, canvas.getWidth(), canvas.getHeight());

    gc.setStroke(Color.WHITE);
    gc.strokeRect(160, 80, canvas.getWidth() - 320, canvas.getHeight() - 160);

    gc.setFill(Color.WHITE);
    gc.setFont(Font.font(36));
    gc.fillText(getTituloFinal(), 220, 155);

    gc.setFont(Font.font(20));
    String[] linhas = getTextoFinal();
    double y = 235;
    for (String linha : linhas) {
        gc.fillText(linha, 220, y);
        y += 42;
    }

    gc.setFont(Font.font(17));
    gc.setFill(Color.LIGHTGRAY);
    gc.fillText("Corrupção final: " + corrupcaoBleyed + "/100", 220, y + 35);
    gc.fillText("Pressione M para voltar ao menu.", 220, y + 80);
}

    private void desenharDialogo() {
        gc.setFill(Color.rgb(0, 0, 0, 0.85));
        gc.fillRect(120, canvas.getHeight() - 180, canvas.getWidth() - 240, 130);
        gc.setStroke(Color.WHITE);
        gc.strokeRect(120, canvas.getHeight() - 180, canvas.getWidth() - 240, 130);
        gc.setFill(Color.WHITE);
        gc.setFont(Font.font(20));
        if (!missaoAceita) {
            gc.fillText("Iberê: Precisamos limpar a floresta.", 150, canvas.getHeight() - 125);
            gc.fillText("Mate 3 Ratos Infectados.", 150, canvas.getHeight() - 95);
        } else if (!missaoConcluida) {
            gc.fillText("Iberê: Continue caçando.", 150, canvas.getHeight() - 125);
            gc.fillText("Ratos derrotados: " + ratosMortos + "/3", 150, canvas.getHeight() - 95);
        } else if (!missaoEntregue) {
            gc.fillText("Iberê: Você conseguiu, caçador.", 150, canvas.getHeight() - 125);
            gc.fillText("Receba sua recompensa.", 150, canvas.getHeight() - 95);
        } else {
            gc.fillText("Iberê: Posso vender equipamentos agora.", 150, canvas.getHeight() - 125);
            gc.fillText("Pressione E novamente para abrir/fechar a loja.", 150, canvas.getHeight() - 95);
        }
        gc.setFont(Font.font(15));
        gc.fillText("Pressione E para fechar", 150, canvas.getHeight() - 65);
    }
    private void desenharLoja() {
        gc.setFill(Color.rgb(0, 0, 0, 0.9));
        gc.fillRect(250, 100, 700, 500);
        gc.setStroke(Color.WHITE);
        gc.strokeRect(250, 100, 700, 500);
        gc.setFill(Color.WHITE);
        gc.setFont(Font.font(24));
        gc.fillText("Loja do Iberê", 300, 150);
        gc.setFont(Font.font(18));
        gc.fillText("[1] Espada Enferrujada - 100 moedas", 300, 220);
        gc.fillText("Dano: 20", 320, 250);
        gc.fillText("Pressione 1 para comprar", 300, 320);
        gc.fillText("Pressione E para fechar", 300, 370);
    }
    private void desenharGameOver() {
        gc.setFill(Color.rgb(0, 0, 0, 0.9));
        gc.fillRect(0, 0, canvas.getWidth(), canvas.getHeight());

        double cx = canvas.getWidth() / 2;
        double cy = canvas.getHeight() / 2;
        gc.setStroke(Color.DARKRED);
        gc.strokeRect(cx - 310, cy - 170, 620, 310);

        gc.setFill(Color.RED);
        gc.setFont(Font.font(54));
        gc.fillText("VOCÊ MORREU", cx - 185, cy - 80);

        gc.setFill(Color.LIGHTGRAY);
        gc.setFont(Font.font(20));
        gc.fillText("A ilha consumiu mais uma vítima do Bleyed.", cx - 215, cy - 25);

        gc.setFill(Color.WHITE);
        gc.setFont(Font.font(18));
        gc.fillText("ENTER ou R  —  voltar para a costa com vida cheia", cx - 235, cy + 45);
        gc.fillText("M  —  voltar ao menu sem salvar a morte", cx - 235, cy + 82);

        gc.setFill(Color.GRAY);
        gc.setFont(Font.font(14));
        gc.fillText("Dica: salve antes de entrar em arenas de boss.", cx - 155, cy + 130);
    }

    private void reiniciarDepoisDaMorte() {
    gameOver = false;
    areaAtual = 0;
    dialogoAberto = false;
    lojaAberta = false;
    escolhaFinalAberta = false;
    inventarioAberto = false;
    teclas.clear();
    inimigos.clear();
    drops.clear();
    boss = null;
    areaDasWaves = -1;
    waveAtual = 0;
    cooldownProximaWave = 0;
    cooldownDano = 0;
    cooldownAtaque = 0;
    cooldownPoderBleyed = 0;
    player.setPosicao(850, 820);
    player.curarTotal();
    atualizarCamera();
    mostrarMensagem("Você voltou para a costa.");
}
private void desenharDrops() {
        for (Drop drop : drops) {
            String spriteDrop = spriteParaDrop(drop.getTipo());
            if (!desenharSprite(spriteDrop, drop.getX() - cameraX - 12, drop.getY() - cameraY - 12, 44, 44)) {
                gc.setFill(Color.RED);
                gc.fillOval(drop.getX() - cameraX, drop.getY() - cameraY, drop.getLargura(), drop.getAltura());
            }
            gc.setFill(Color.WHITE);
            gc.fillText(drop.getTipo(), drop.getX() - cameraX - 25, drop.getY() - cameraY - 10);
        }
    }

    private void verificarColetaDrop() {
    if (drops.isEmpty()) return;

    for (int i = drops.size() - 1; i >= 0; i--) {
        Drop drop = drops.get(i);
        boolean colidiu =
                player.getX() < drop.getX() + drop.getLargura()
                && player.getX() + player.getLargura() > drop.getX()
                && player.getY() < drop.getY() + drop.getAltura()
                && player.getY() + player.getAltura() > drop.getY();

        if (colidiu) {
            aplicarDrop(drop);
            drops.remove(i);
            return;
        }
    }
}

private void aplicarDrop(Drop drop) {
    String mensagem = drop.getTipo() + " coletado.";

    switch (drop.getTipo()) {
        case "Blood Bleyed":
            player.ganharFragmentosBleyed(1);
            break;
        case "Blood Bleyed Puro":
            bossDropColetado = true;
            player.ganharFragmentosBleyed(5);
            areaAtual = 0;
            player.setPosicao(850, 820);
            mensagem = "Blood Bleyed Puro coletado. Volte para Iberê.";
            break;
        case "Couro":
            player.ganharCouro(1);
            break;
        case "Carne":
            player.ganharCarne(1);
            break;
        case "Casco":
            player.ganharCasco(1);
            break;
        case "Asa":
            player.ganharAsa(1);
            break;
        case "Metal":
            player.ganharMetal(1);
            break;
        case "Placa Óssea":
            player.ganharCouroGrosso(1);
            break;
        case "Veneno":
            player.ganharVeneno(1);
            break;
        case "Glândula Ácida":
            player.ganharGlandulaAcida(1);
            break;
        case "Núcleo Colossal":
            bossValeDropColetado = true;
            player.ganharFragmentosBleyed(8);
            player.ganharChifreColossal(1);
            areaAtual = 0;
            player.setPosicao(850, 820);
            mensagem = "Núcleo Colossal coletado. Volte para Iberê.";
            break;
        case "Coração Rubro":
            bossRubraDropColetado = true;
            player.ganharFragmentosBleyed(10);
            player.ganharCoracaoRubro(1);
            areaAtual = 0;
            player.setPosicao(850, 820);
            mensagem = "Coração Rubro coletado. Volte para Iberê.";
            break;
        default:
            break;
    }

    mostrarMensagem(mensagem);
}

private void controlarInventario(KeyCode tecla) {
    if (tecla == KeyCode.I || tecla == KeyCode.ESCAPE) {
        inventarioAberto = false;
        teclas.clear();
        return;
    }

    if (tecla == KeyCode.A || tecla == KeyCode.LEFT) {
        inventarioAba--;
        if (inventarioAba < 0) inventarioAba = INVENTARIO_ABAS.length - 1;
        inventarioSelecionado = 0;
        return;
    }

    if (tecla == KeyCode.D || tecla == KeyCode.RIGHT) {
        inventarioAba++;
        if (inventarioAba >= INVENTARIO_ABAS.length) inventarioAba = 0;
        inventarioSelecionado = 0;
        return;
    }

    List<ItemInventario> itens = getItensInventario();
    if (tecla == KeyCode.W || tecla == KeyCode.UP) {
        inventarioSelecionado--;
        if (inventarioSelecionado < 0) inventarioSelecionado = Math.max(0, itens.size() - 1);
        return;
    }

    if (tecla == KeyCode.S || tecla == KeyCode.DOWN) {
        inventarioSelecionado++;
        if (inventarioSelecionado >= itens.size()) inventarioSelecionado = 0;
        return;
    }

    if (tecla == KeyCode.ENTER || tecla == KeyCode.E || tecla == KeyCode.SPACE) {
        usarItemSelecionado();
    }
}

private List<ItemInventario> getItensInventario() {
    List<ItemInventario> itens = new ArrayList<>();

    if (inventarioAba == 0) {
        itens.add(new ItemInventario("Poção de Vida", player.getPocoesVida(), "Cura 45 pontos de HP.", "USAR_POCAO"));
        itens.add(new ItemInventario("Carne", player.getCarne(), "Restaura 18 pontos de HP. Útil fora de combate.", "USAR_CARNE"));
        itens.add(new ItemInventario("Blood Bleyed", player.getFragmentosBleyed(), "Energia mutante usada no poder especial com a tecla F.", "INFO"));
    } else if (inventarioAba == 1) {
        itens.add(new ItemInventario("Madeira", player.getMadeira(), "Material básico para crafting.", "INFO"));
        itens.add(new ItemInventario("Pedra", player.getPedra(), "Material usado em ferramentas simples.", "INFO"));
        itens.add(new ItemInventario("Metal", player.getMetal(), "Material usado em armas e melhorias.", "INFO"));
        itens.add(new ItemInventario("Couro", player.getCouro(), "Material comum de criaturas.", "INFO"));
        itens.add(new ItemInventario("Casco", player.getCasco(), "Material resistente de caranguejos mutantes.", "INFO"));
        itens.add(new ItemInventario("Asa", player.getAsa(), "Material coletado de morcegos infectados.", "INFO"));
        itens.add(new ItemInventario("Placa Óssea", player.getCouroGrosso(), "Material dos Javalis Blindados.", "INFO"));
        itens.add(new ItemInventario("Veneno", player.getVeneno(), "Material das Cobras Gigantes.", "INFO"));
        itens.add(new ItemInventario("Glândula Ácida", player.getGlandulaAcida(), "Material dos Escorpiões Ácidos.", "INFO"));
        itens.add(new ItemInventario("Chifre Colossal", player.getChifreColossal(), "Troféu do Besouro-Rinoceronte.", "INFO"));
        itens.add(new ItemInventario("Coração Rubro", player.getCoracaoRubro(), "Troféu de Hagarár Corrompido.", "INFO"));
    } else if (inventarioAba == 2) {
        if (player.temLancaMadeira()) itens.add(new ItemInventario("Lança de Madeira", 1, "Arma inicial. Dano +5.", "EQUIPAR_LANCA"));
        if (player.temEspadaEnferrujada()) itens.add(new ItemInventario("Espada Enferrujada", 1, "Arma simples comprada na loja. Dano +10.", "EQUIPAR_ESPADA"));
        if (player.temArmaBleyed()) itens.add(new ItemInventario(nomeArmaBleyed(), 1, "Arma viva forjada com Blood Bleyed. Enter para equipar.", "EQUIPAR_BLEYED"));
        if (player.temCapaceteCouro()) itens.add(new ItemInventario("Capacete de Couro", 1, "Capacete. Defesa +1, Vida +10.", "EQUIPAR_CAPACETE"));
        if (player.temPeitoralSimples()) itens.add(new ItemInventario("Peitoral Simples", 1, "Armadura. Defesa +3, Vida +20.", "EQUIPAR_PEITORAL"));
        if (player.temBotasCacador()) itens.add(new ItemInventario("Botas de Caçador", 1, "Botas. Velocidade +0.5.", "EQUIPAR_BOTAS"));
        if (itens.isEmpty()) itens.add(new ItemInventario("Nenhum equipamento", 0, "Compre, crie ou desbloqueie equipamentos para usar aqui.", "INFO"));
    } else {
        itens.add(new ItemInventario("Arma Bleyed", armaBleyedNivel, "Nível atual da arma Bleyed.", "INFO"));
        itens.add(new ItemInventario("Corrupção", corrupcaoBleyed, "Aumenta quando você usa o poder Bleyed.", "INFO"));
        itens.add(new ItemInventario("Moedas", player.getMoedas(), "Usadas na loja do Iberê.", "INFO"));
        itens.add(new ItemInventario("Área Atual", areaAtual, "Progresso atual da exploração.", "INFO"));
    }

    if (inventarioSelecionado >= itens.size()) inventarioSelecionado = Math.max(0, itens.size() - 1);
    return itens;
}

private String nomeArmaBleyed() {
    if (armaBleyedNivel >= 3) return "Predadora Bleyed";
    if (armaBleyedNivel == 2) return "Garra Bleyed";
    if (armaBleyedNivel == 1) return "Lâmina Bleyed";
    return "Arma Bleyed";
}

private void usarItemSelecionado() {
    List<ItemInventario> itens = getItensInventario();
    if (itens.isEmpty()) return;
    ItemInventario item = itens.get(inventarioSelecionado);

    switch (item.acao) {
        case "USAR_POCAO":
            if (player.usarPocaoVida()) mostrarMensagem("Poção usada. HP recuperado.");
            else mostrarMensagem("Você não pode usar poção agora.");
            break;
        case "USAR_CARNE":
            if (player.usarCarne()) mostrarMensagem("Carne consumida. HP recuperado.");
            else mostrarMensagem("Você não pode comer carne agora.");
            break;
        case "EQUIPAR_LANCA":
            if (player.equiparLancaMadeira()) mostrarMensagem("Lança de Madeira equipada.");
            break;
        case "EQUIPAR_ESPADA":
            if (player.equiparEspadaEnferrujada()) mostrarMensagem("Espada Enferrujada equipada.");
            break;
        case "EQUIPAR_BLEYED":
            if (player.equiparArmaBleyedAtual()) mostrarMensagem(nomeArmaBleyed() + " equipada.");
            break;
        case "EQUIPAR_CAPACETE":
            if (player.equiparCapaceteCouro()) mostrarMensagem("Capacete de Couro equipado.");
            break;
        case "EQUIPAR_PEITORAL":
            if (player.equiparPeitoralSimples()) mostrarMensagem("Peitoral Simples equipado.");
            break;
        case "EQUIPAR_BOTAS":
            if (player.equiparBotasCacador()) mostrarMensagem("Botas de Caçador equipadas.");
            break;
        default:
            mostrarMensagem("Item informativo. Não há ação direta.");
            break;
    }
}

private void desenharInventario() {
    double painelX = 120;
    double painelY = 50;
    double painelW = canvas.getWidth() - 240;
    double painelH = canvas.getHeight() - 100;
    if (painelW < 880) painelW = 880;
    if (painelH < 560) painelH = 560;

    gc.setFill(Color.rgb(0, 0, 0, 0.82));
    gc.fillRect(0, 0, canvas.getWidth(), canvas.getHeight());

    gc.setFill(Color.rgb(8, 10, 15, 0.98));
    gc.fillRoundRect(painelX, painelY, painelW, painelH, 26, 26);
    gc.setStroke(Color.rgb(165, 48, 48));
    gc.setLineWidth(3);
    gc.strokeRoundRect(painelX, painelY, painelW, painelH, 26, 26);

    gc.setFill(Color.rgb(32, 8, 8, 0.95));
    gc.fillRoundRect(painelX + 10, painelY + 10, painelW - 20, 62, 18, 18);
    gc.setFill(Color.WHITE);
    gc.setFont(Font.font(31));
    gc.fillText("INVENTÁRIO", painelX + 28, painelY + 49);
    gc.setFill(Color.rgb(220, 220, 220));
    gc.setFont(Font.font(14));
    gc.fillText("Itens, equipamentos e recursos coletados na ilha", painelX + 30, painelY + 68);

    double tabX = painelX + 28;
    double tabY = painelY + 90;
    double tw = 150;
    gc.setFont(Font.font(16));
    for (int i = 0; i < INVENTARIO_ABAS.length; i++) {
        double tx = tabX + i * (tw + 10);
        if (i == inventarioAba) {
            gc.setFill(Color.rgb(124, 26, 26));
            gc.fillRoundRect(tx, tabY, tw, 38, 16, 16);
            gc.setStroke(Color.WHITE);
        } else {
            gc.setFill(Color.rgb(28, 31, 38));
            gc.fillRoundRect(tx, tabY, tw, 38, 16, 16);
            gc.setStroke(Color.rgb(85, 90, 105));
        }
        gc.setLineWidth(2);
        gc.strokeRoundRect(tx, tabY, tw, 38, 16, 16);
        gc.setFill(Color.WHITE);
        gc.fillText(INVENTARIO_ABAS[i], tx + 18, tabY + 25);
    }

    double colunaEsquerdaX = painelX + 26;
    double colunaEsquerdaY = painelY + 145;
    double colunaEsquerdaW = painelW * 0.46;
    double colunaEsquerdaH = painelH - 220;

    gc.setFill(Color.rgb(16, 19, 27, 0.96));
    gc.fillRoundRect(colunaEsquerdaX, colunaEsquerdaY, colunaEsquerdaW, colunaEsquerdaH, 22, 22);
    gc.setStroke(Color.rgb(72, 78, 92));
    gc.setLineWidth(2);
    gc.strokeRoundRect(colunaEsquerdaX, colunaEsquerdaY, colunaEsquerdaW, colunaEsquerdaH, 22, 22);

    gc.setFill(Color.rgb(160, 165, 180));
    gc.setFont(Font.font(18));
    gc.fillText("LISTA DE ITENS", colunaEsquerdaX + 18, colunaEsquerdaY + 28);

    List<ItemInventario> itens = getItensInventario();
    double listaX = colunaEsquerdaX + 18;
    double listaY = colunaEsquerdaY + 58;
    double linhaH = 40;
    gc.setFont(Font.font(17));

    if (itens.isEmpty()) {
        gc.setFill(Color.GRAY);
        gc.fillText("Nenhum item disponível nesta aba.", listaX, listaY + 18);
    }

    for (int i = 0; i < itens.size(); i++) {
        ItemInventario item = itens.get(i);
        double y = listaY + i * linhaH;
        boolean selecionadoLinha = i == inventarioSelecionado;

        gc.setFill(selecionadoLinha ? Color.rgb(105, 28, 28, 0.95) : Color.rgb(23, 26, 34, 0.92));
        gc.fillRoundRect(listaX - 8, y - 24, colunaEsquerdaW - 28, 31, 12, 12);
        gc.setStroke(selecionadoLinha ? Color.WHITE : Color.rgb(70, 76, 88));
        gc.setLineWidth(selecionadoLinha ? 2.2 : 1.2);
        gc.strokeRoundRect(listaX - 8, y - 24, colunaEsquerdaW - 28, 31, 12, 12);

        gc.setFill(item.quantidade > 0 ? Color.WHITE : Color.GRAY);
        String qtd = item.quantidade > 1 || inventarioAba != 2 ? " x" + item.quantidade : "";
        gc.fillText(item.nome + qtd, listaX + 10, y - 2);
    }

    double colunaDireitaX = painelX + painelW - 430;
    double cardY = painelY + 145;
    double cardW = 400;

    gc.setFill(Color.rgb(16, 19, 27, 0.96));
    gc.fillRoundRect(colunaDireitaX, cardY, cardW, 225, 22, 22);
    gc.setStroke(Color.rgb(72, 78, 92));
    gc.setLineWidth(2);
    gc.strokeRoundRect(colunaDireitaX, cardY, cardW, 225, 22, 22);

    ItemInventario selecionado = itens.isEmpty() ? null : itens.get(inventarioSelecionado);
    gc.setFill(Color.rgb(160, 165, 180));
    gc.setFont(Font.font(18));
    gc.fillText("DETALHES", colunaDireitaX + 18, cardY + 28);

    gc.setFill(Color.WHITE);
    gc.setFont(Font.font(23));
    gc.fillText(selecionado == null ? "Vazio" : selecionado.nome, colunaDireitaX + 18, cardY + 62);

    gc.setFont(Font.font(16));
    gc.setFill(Color.LIGHTGRAY);
    if (selecionado != null) {
        desenharTextoQuebrado(selecionado.descricao, colunaDireitaX + 18, cardY + 102, cardW - 36, 24);
    } else {
        gc.fillText("Selecione um item para ver a descrição.", colunaDireitaX + 18, cardY + 102);
    }

    double statusY = cardY + 214;
    double statusH = 140;
    gc.setFill(Color.rgb(16, 19, 27, 0.96));
    gc.fillRoundRect(colunaDireitaX, statusY, cardW, statusH, 22, 22);
    gc.setStroke(Color.rgb(72, 78, 92));
    gc.strokeRoundRect(colunaDireitaX, statusY, cardW, statusH, 22, 22);

    gc.setFill(Color.rgb(160, 165, 180));
    gc.setFont(Font.font(18));
    gc.fillText("STATUS DO CAÇADOR", colunaDireitaX + 18, statusY + 28);

    desenharBarraInterface(colunaDireitaX + 18, statusY + 44, 215, 14,
            (double) player.getVida() / Math.max(1, player.getVidaMaxima()),
            Color.rgb(180, 36, 36), Color.rgb(70, 16, 16));
    gc.setFill(Color.WHITE);
    gc.setFont(Font.font(14));
    gc.fillText("HP: " + player.getVida() + "/" + player.getVidaMaxima(), colunaDireitaX + 246, statusY + 56);

    gc.setFill(Color.WHITE);
    gc.fillText("Dano: " + player.getDano(), colunaDireitaX + 18, statusY + 82);
    gc.fillText("Defesa: " + player.getDefesa(), colunaDireitaX + 150, statusY + 82);
    gc.fillText("Moedas: " + player.getMoedas(), colunaDireitaX + 270, statusY + 82);
    gc.fillText("Blood Bleyed: " + player.getFragmentosBleyed(), colunaDireitaX + 18, statusY + 106);
    gc.fillText("Arma: " + player.getArmaEquipada(), colunaDireitaX + 18, statusY + 128);

    double rodapeY = painelY + painelH - 52;
    gc.setFill(Color.rgb(22, 24, 30, 0.96));
    gc.fillRoundRect(painelX + 24, rodapeY, painelW - 48, 34, 16, 16);
    gc.setStroke(Color.rgb(72, 78, 92));
    gc.strokeRoundRect(painelX + 24, rodapeY, painelW - 48, 34, 16, 16);
    gc.setFill(Color.rgb(210, 210, 210));
    gc.setFont(Font.font(14));
    gc.fillText("A/D ou ←/→ muda aba  •  W/S ou ↑/↓ seleciona  •  ENTER/E usa ou equipa  •  I/ESC fecha", painelX + 38, rodapeY + 22);
}

private void desenharTextoQuebrado(String texto, double x, double y, double larguraMaxima, double alturaLinha) {
    String[] palavras = texto.split(" ");
    String linha = "";
    double atualY = y;
    for (String palavra : palavras) {
        String teste = linha.isEmpty() ? palavra : linha + " " + palavra;
        if (teste.length() * 8.5 > larguraMaxima) {
            gc.fillText(linha, x, atualY);
            linha = palavra;
            atualY += alturaLinha;
        } else {
            linha = teste;
        }
    }
    if (!linha.isEmpty()) gc.fillText(linha, x, atualY);
}


private void desenharBarraInterface(double x, double y, double largura, double altura, double proporcao, Color corFrente, Color corFundo) {
    if (proporcao < 0) proporcao = 0;
    if (proporcao > 1) proporcao = 1;
    gc.setFill(corFundo);
    gc.fillRoundRect(x, y, largura, altura, 10, 10);
    gc.setFill(corFrente);
    gc.fillRoundRect(x, y, largura * proporcao, altura, 10, 10);
    gc.setStroke(Color.rgb(210, 210, 210, 0.75));
    gc.setLineWidth(1.2);
    gc.strokeRoundRect(x, y, largura, altura, 10, 10);
}

private static class ItemInventario {
    String nome;
    int quantidade;
    String descricao;
    String acao;

    ItemInventario(String nome, int quantidade, String descricao, String acao) {
        this.nome = nome;
        this.quantidade = quantidade;
        this.descricao = descricao;
        this.acao = acao;
    }
}

    // =========================
    // LOJA FXML
    // =========================

private void abrirLoja() {
    lojaAberta = true;
    lojaPanel.setVisible(true);
    lojaPanel.setManaged(true);
    atualizarLojaUI("Escolha uma opção.");
}

@FXML

private void fecharLoja() {
    lojaAberta = false;
    lojaPanel.setVisible(false);
    lojaPanel.setManaged(false);
    canvas.requestFocus();
}

private void atualizarLojaUI(String status) {
    lojaMoedasLabel.setText("Moedas: " + player.getMoedas());
    lojaStatusLabel.setText(status);
}

@FXML

private void comprarMadeira() {
    if (player.getMoedas() < 5) {
        atualizarLojaUI("Moedas insuficientes.");
        return;
    }
    player.ganharMoedas(-5);
    player.ganharMadeira(1);
    atualizarLojaUI("Você comprou 1 Madeira.");
}

@FXML

private void comprarPedra() {
    if (player.getMoedas() < 8) {
        atualizarLojaUI("Moedas insuficientes.");
        return;
    }
    player.ganharMoedas(-8);
    player.ganharPedra(1);
    atualizarLojaUI("Você comprou 1 Pedra.");
}

@FXML

private void comprarMetal() {
    if (player.getMoedas() < 20) {
        atualizarLojaUI("Moedas insuficientes.");
        return;
    }
    player.ganharMoedas(-20);
    player.ganharMetal(1);
    atualizarLojaUI("Você comprou 1 Metal.");
}

@FXML

private void comprarPocao() {
    if (player.getMoedas() < 30) {
        atualizarLojaUI("Moedas insuficientes.");
        return;
    }
    player.ganharMoedas(-30);
    player.ganharPocaoVida(1);
    atualizarLojaUI("Poção comprada e guardada no inventário.");
}

@FXML

private void venderBloodBleyed() {
    if (player.getFragmentosBleyed() <= 0) {
        atualizarLojaUI("Você não tem Blood Bleyed para vender.");
        return;
    }
    player.ganharFragmentosBleyed(-1);
    player.ganharMoedas(25);
    atualizarLojaUI("Você vendeu 1 Blood Bleyed.");
}

@FXML

private void comprarEspadaFXML() {
    comprarEspada();
    atualizarLojaUI("Tentativa de compra da espada feita.");
}

@FXML

private void comprarCapaceteCouro() {
    if (player.temCapaceteCouro()) {
        atualizarLojaUI("Você já possui esse capacete.");
        return;
    }
    if (player.getMoedas() < 40) {
        atualizarLojaUI("Moedas insuficientes.");
        return;
    }
    player.ganharMoedas(-40);
    player.comprarCapaceteCouro();
    atualizarLojaUI("Capacete comprado e equipado.");
}

@FXML

private void comprarPeitoralSimples() {
    if (player.temPeitoralSimples()) {
        atualizarLojaUI("Você já possui esse peitoral.");
        return;
    }
    if (player.getMoedas() < 70) {
        atualizarLojaUI("Moedas insuficientes.");
        return;
    }
    player.ganharMoedas(-70);
    player.comprarPeitoralSimples();
    atualizarLojaUI("Peitoral comprado e equipado.");
}

@FXML

private void comprarBotasCacador() {
    if (player.temBotasCacador()) {
        atualizarLojaUI("Você já possui essas botas.");
        return;
    }
    if (player.getMoedas() < 50) {
        atualizarLojaUI("Moedas insuficientes.");
        return;
    }
    player.ganharMoedas(-50);
    player.comprarBotasCacador();
    atualizarLojaUI("Botas compradas e equipadas.");
}

private void verificarDanoDoBoss() {
    if (cooldownDano > 0) return;
    boolean colidiu =
            player.getX() < boss.getX() + boss.getLargura()
            && player.getX() + player.getLargura() > boss.getX()
            && player.getY() < boss.getY() + boss.getAltura()
            && player.getY() + player.getAltura() > boss.getY();
    if (colidiu) {
        player.receberDano(boss.getDano());
        cooldownDano = COOLDOWN_DANO_FRAMES;
        mostrarMensagem(boss.getNome() + " causou " + boss.getDano() + " de dano!");
    }
}
private void desenharClareiraBoss() {
        if (!desenharSprite("mapa_clareira_tita", 0, 0, canvas.getWidth(), canvas.getHeight())) {
            gc.setFill(Color.DARKOLIVEGREEN);
            gc.fillRect(0, 0, canvas.getWidth(), canvas.getHeight());
        }
        gc.setFill(Color.LIGHTGRAY);
        gc.setFont(Font.font(18));
        gc.fillText("Clareira do Titã", 20, 40);
    }
private void desenharBoss() {
        double larguraVisual = larguraVisualBoss(boss.getNome());
        double alturaVisual = alturaVisualBoss(boss.getNome());
        if (!desenharSpriteCentralizadoRetorno(boss.getNome(), boss.getX() - cameraX, boss.getY() - cameraY, boss.getLargura(), boss.getAltura(), larguraVisual, alturaVisual)) {
            gc.setFill(Color.LIMEGREEN);
            gc.fillRect(boss.getX() - cameraX, boss.getY() - cameraY, boss.getLargura(), boss.getAltura());
        }
        gc.setFill(Color.RED);
        gc.fillRect(390, 30, 500, 22);
        double porcentagemVida = (double) boss.getVida() / boss.getVidaMaxima();
        gc.setFill(Color.LIME);
        gc.fillRect(390, 30, 500 * porcentagemVida, 22);
        gc.setStroke(Color.WHITE);
        gc.strokeRect(390, 30, 500, 22);
        gc.setFill(Color.WHITE);
        gc.setFont(Font.font(18));
        gc.fillText(boss.getNome() + " HP: " + boss.getVida() + "/" + boss.getVidaMaxima(), 430, 25);
    }
private void desenharPortalBoss() {
        if (!bossLiberado) return;
        if (!desenharSprite("portal_boss", 1470 - cameraX, 620 - cameraY, 150, 180)) {
            gc.setFill(Color.YELLOW);
            gc.fillRect(1500 - cameraX, 650 - cameraY, 80, 110);
        }
        gc.setFill(Color.WHITE);
        gc.setFont(Font.font(14));
        gc.fillText("Clareira do Titã", 1480 - cameraX, 640 - cameraY);
    }


private void verificarPortalVale() {
    if (areaAtual != 1) return;
    if (!valeLiberado) return;

    boolean entrou =
            player.getX() > 1700 &&
            player.getX() < 1800 &&
            player.getY() > 120 &&
            player.getY() < 260;

    if (entrou) {
        areaAtual = 3;
        player.setPosicao(300, 500);
        cameraX = 0;
        cameraY = 0;
        iniciarSistemaWaves(3);
        mostrarMensagem("Você entrou no Vale dos Colossos.");
    }
}

private void verificarPortalBossVale() {
    if (areaAtual != 3) return;
    if (!bossValeLiberado) return;

    if (bossValeDerrotado) {
        mostrarMensagem("O Besouro-Rinoceronte já foi derrotado.");
        return;
    }

    boolean entrou =
            player.getX() > 1740 &&
            player.getX() < 1840 &&
            player.getY() > 900 &&
            player.getY() < 1030;

    if (entrou) {
        areaAtual = 4;
        player.setPosicao(360, 360);
        cameraX = 0;
        cameraY = 0;
        boss = new Boss("Besouro-Rinoceronte Devastador", 900, 420, 800, 30, 0.75);
        mostrarMensagem("Você entrou na arena do Besouro-Rinoceronte.");
    }
}
private void desenharVale() {
        if (!desenharMapaMundo("mapa_vale")) {
            gc.setFill(Color.DARKSLATEGRAY);
            gc.fillRect(-cameraX, -cameraY, larguraCenarioMundo(), alturaCenarioMundo());
            gc.setFill(Color.DARKOLIVEGREEN);
            gc.fillRect(-cameraX, 850 - cameraY, larguraCenarioMundo(), Math.max(350, canvas.getHeight() - (850 - cameraY)));
            gc.setFill(Color.GRAY);
            gc.fillOval(250 - cameraX, 180 - cameraY, 180, 120);
            gc.fillOval(1350 - cameraX, 180 - cameraY, 220, 150);
            gc.fillOval(760 - cameraX, 1010 - cameraY, 260, 120);
        }
        desenharSprite("cenario_rocha_ossuda", 280 - cameraX, 190 - cameraY, 110, 110);
        desenharSprite("cenario_rocha_ossuda", 1390 - cameraX, 205 - cameraY, 120, 120);
        desenharSprite("cenario_rocha_ossuda", 835 - cameraX, 1005 - cameraY, 120, 120);
    }
private void desenharPortalVale() {
        if (!valeLiberado) return;
        if (!desenharSprite("portal_vale", 1678 - cameraX, 92 - cameraY, 145, 190)) {
            gc.setFill(Color.ORANGE);
            gc.fillRect(1700 - cameraX, 120 - cameraY, 100, 140);
        }
        gc.setFill(Color.WHITE);
        gc.setFont(Font.font(14));
        gc.fillText("Vale", 1725 - cameraX, 110 - cameraY);
    }
private void desenharPortalBossVale() {
        if (!bossValeLiberado || bossValeDerrotado) return;
        if (!desenharSprite("portal_boss", 1716 - cameraX, 875 - cameraY, 150, 180)) {
            gc.setFill(Color.DARKRED);
            gc.fillRect(1740 - cameraX, 900 - cameraY, 100, 130);
        }
        gc.setFill(Color.WHITE);
        gc.setFont(Font.font(14));
        gc.fillText("Arena do Besouro", 1710 - cameraX, 890 - cameraY);
    }
private void desenharArenaBesouro() {
        if (!desenharSprite("mapa_arena_besouro", 0, 0, canvas.getWidth(), canvas.getHeight())) {
            gc.setFill(Color.rgb(45, 35, 25));
            gc.fillRect(0, 0, canvas.getWidth(), canvas.getHeight());
            gc.setFill(Color.rgb(80, 65, 40));
            gc.fillOval(250, 130, 760, 470);
        }
        desenharSprite("cenario_rocha_ossuda", 265, 120, 120, 120);
        desenharSprite("cenario_rocha_ossuda", 900, 470, 130, 130);
        gc.setFill(Color.WHITE);
        gc.setFont(Font.font(18));
        gc.fillText("Arena do Besouro-Rinoceronte", 20, 40);
    }


private void verificarPortalFlorestaRubra() {
    if (areaAtual != 3) return;
    if (!florestaRubraLiberada) return;

    boolean entrou =
            player.getX() > 80 &&
            player.getX() < 190 &&
            player.getY() > 900 &&
            player.getY() < 1030;

    if (entrou) {
        areaAtual = 5;
        player.setPosicao(420, 540);
        cameraX = 0;
        cameraY = 0;
        iniciarSistemaWaves(5);
        mostrarMensagem("Você entrou na Floresta Rubra.");
    }
}
private void desenharPortalFlorestaRubra() {
        if (!florestaRubraLiberada) return;
        if (!desenharSprite("portal_rubra", 58 - cameraX, 875 - cameraY, 155, 180)) {
            gc.setFill(Color.CRIMSON);
            gc.fillRect(80 - cameraX, 900 - cameraY, 110, 130);
        }
        gc.setFill(Color.WHITE);
        gc.setFont(Font.font(14));
        gc.fillText("Floresta Rubra", 55 - cameraX, 890 - cameraY);
    }
private void desenharFlorestaRubra() {
        if (!desenharMapaMundo("mapa_floresta_rubra")) {
            gc.setFill(Color.rgb(55, 5, 10));
            gc.fillRect(-cameraX, -cameraY, larguraCenarioMundo(), alturaCenarioMundo());
            gc.setFill(Color.rgb(90, 10, 15));
            gc.fillRect(-cameraX, 850 - cameraY, larguraCenarioMundo(), Math.max(350, canvas.getHeight() - (850 - cameraY)));
            gc.setFill(Color.rgb(35, 0, 5));
            gc.fillOval(260 - cameraX, 190 - cameraY, 230, 150);
            gc.fillOval(1220 - cameraX, 230 - cameraY, 260, 170);
            gc.fillOval(880 - cameraX, 930 - cameraY, 310, 130);
        }
        desenharSprite("cenario_arvore_rubra", 300 - cameraX, 170 - cameraY, 120, 120);
        desenharSprite("cenario_arvore_rubra", 1300 - cameraX, 210 - cameraY, 130, 130);
        desenharSprite("cenario_arvore_rubra", 970 - cameraX, 890 - cameraY, 125, 125);
        gc.setFill(Color.WHITE);
        gc.setFont(Font.font(18));
        gc.fillText("Floresta Rubra", 20, 40);
    }


private void verificarPortalBossRubra() {
    if (areaAtual != 5) return;
    if (!bossRubraLiberado) return;

    if (bossRubraDerrotado) {
        mostrarMensagem("Hagarár Corrompido já foi derrotado.");
        return;
    }

    boolean entrou =
            player.getX() > 1720 &&
            player.getX() < 1840 &&
            player.getY() > 120 &&
            player.getY() < 260;

    if (entrou) {
        areaAtual = 6;
        player.setPosicao(360, 360);
        cameraX = 0;
        cameraY = 0;
        boss = new Boss("Hagarár Corrompido", 860, 410, 1150, 36, 1.05);
        mostrarMensagem("Você entrou na arena de Hagarár Corrompido.");
    }
}
private void desenharPortalBossRubra() {
        if (!bossRubraLiberado || bossRubraDerrotado) return;
        if (!desenharSprite("portal_rubra", 1698 - cameraX, 92 - cameraY, 170, 190)) {
            gc.setFill(Color.rgb(0, 0, 0));
            gc.fillRect(1720 - cameraX, 120 - cameraY, 120, 140);
            gc.setStroke(Color.CRIMSON);
            gc.strokeRect(1720 - cameraX, 120 - cameraY, 120, 140);
        }
        gc.setFill(Color.WHITE);
        gc.setFont(Font.font(14));
        gc.fillText("Arena de Hagarár", 1690 - cameraX, 110 - cameraY);
    }
private void desenharArenaHagarar() {
        if (!desenharSprite("mapa_arena_hagarar", 0, 0, canvas.getWidth(), canvas.getHeight())) {
            gc.setFill(Color.rgb(25, 0, 5));
            gc.fillRect(0, 0, canvas.getWidth(), canvas.getHeight());
            gc.setFill(Color.rgb(75, 5, 10));
            gc.fillOval(240, 110, 820, 520);
            gc.setFill(Color.rgb(15, 0, 0));
            gc.fillOval(320, 190, 160, 90);
            gc.fillOval(820, 460, 220, 110);
        }
        desenharSprite("cenario_arvore_rubra", 300, 155, 135, 135);
        gc.setFill(Color.WHITE);
        gc.setFont(Font.font(18));
        gc.fillText("Arena de Hagarár Corrompido", 20, 40);
    }


private void verificarPortalLaboratorio() {
    if (areaAtual != 5) return;
    if (!laboratorioLiberado) return;

    boolean entrou =
            player.getX() > 80 &&
            player.getX() < 210 &&
            player.getY() > 80 &&
            player.getY() < 230;

    if (entrou) {
        areaAtual = 7;
        player.setPosicao(420, 520);
        cameraX = 0;
        cameraY = 0;
        iniciarSistemaWaves(7);
        mostrarMensagem("Você entrou no Laboratório Escondido.");
    }
}
private void desenharPortalLaboratorio() {
        if (!laboratorioLiberado) return;
        if (!desenharSprite("portal_laboratorio", 55 - cameraX, 55 - cameraY, 180, 205)) {
            gc.setFill(Color.rgb(35, 35, 45));
            gc.fillRect(80 - cameraX, 80 - cameraY, 130, 150);
            gc.setStroke(Color.rgb(120, 180, 220));
            gc.strokeRect(80 - cameraX, 80 - cameraY, 130, 150);
        }
        gc.setFill(Color.WHITE);
        gc.setFont(Font.font(14));
        gc.fillText("Laboratório", 82 - cameraX, 70 - cameraY);
    }
private void desenharLaboratorioEscondido() {
        if (!desenharMapaMundo("mapa_laboratorio")) {
            gc.setFill(Color.rgb(20, 22, 28));
            gc.fillRect(-cameraX, -cameraY, larguraCenarioMundo(), alturaCenarioMundo());
            gc.setFill(Color.rgb(45, 50, 60));
            gc.fillRect(180 - cameraX, 160 - cameraY, 1540, 850);
            gc.setFill(Color.rgb(70, 80, 90));
            gc.fillRect(260 - cameraX, 260 - cameraY, 320, 120);
            gc.fillRect(760 - cameraX, 210 - cameraY, 440, 130);
            gc.fillRect(1260 - cameraX, 620 - cameraY, 300, 160);
            gc.setFill(Color.rgb(110, 10, 20));
            gc.fillOval(610 - cameraX, 700 - cameraY, 160, 90);
            gc.fillOval(1110 - cameraX, 430 - cameraY, 210, 100);
        }
        desenharSprite("cenario_capsula_lab", 290 - cameraX, 205 - cameraY, 95, 95);
        desenharSprite("cenario_capsula_lab", 820 - cameraX, 165 - cameraY, 100, 100);
        desenharSprite("cenario_capsula_lab", 1305 - cameraX, 560 - cameraY, 105, 105);
        desenharSprite("cenario_nucleo_bleyed", 640 - cameraX, 680 - cameraY, 80, 80);
        desenharSprite("cenario_nucleo_bleyed", 1170 - cameraX, 408 - cameraY, 90, 90);
        gc.setFill(Color.WHITE);
        gc.setFont(Font.font(18));
        gc.fillText("Laboratório Escondido", 20, 40);
        gc.setFont(Font.font(14));
        gc.fillText("A estrutura abandonada da Helix respira como se ainda estivesse viva.", 20, 65);
    }


private void verificarPortalFeng() {
    if (areaAtual != 7) return;
    if (!bossFinalLiberado) return;

    if (bossFinalDerrotado) {
        mostrarMensagem("Feng Darkrus já foi derrotado.");
        return;
    }

    boolean entrou =
            player.getX() > 1720 &&
            player.getX() < 1860 &&
            player.getY() > 500 &&
            player.getY() < 670;

    if (entrou) {
        areaAtual = 8;
        player.setPosicao(360, 360);
        cameraX = 0;
        cameraY = 0;
        boss = new Boss("Feng Darkrus Mutado", 860, 410, 1750, 48, 0.9);
        mostrarMensagem("Você entrou no Núcleo Bleyed. Feng está à sua espera.");
    }
}
private void desenharPortalFeng() {
        if (!bossFinalLiberado || bossFinalDerrotado) return;
        if (!desenharSprite("portal_feng", 1696 - cameraX, 468 - cameraY, 190, 225)) {
            gc.setFill(Color.rgb(90, 0, 20));
            gc.fillRect(1720 - cameraX, 500 - cameraY, 140, 170);
            gc.setStroke(Color.CRIMSON);
            gc.strokeRect(1720 - cameraX, 500 - cameraY, 140, 170);
        }
        gc.setFill(Color.WHITE);
        gc.setFont(Font.font(14));
        gc.fillText("Núcleo Bleyed", 1710 - cameraX, 490 - cameraY);
    }
private void desenharArenaFeng() {
        if (!desenharSprite("mapa_nucleo_bleyed", 0, 0, canvas.getWidth(), canvas.getHeight())) {
            gc.setFill(Color.rgb(10, 0, 5));
            gc.fillRect(0, 0, canvas.getWidth(), canvas.getHeight());
            gc.setFill(Color.rgb(55, 0, 20));
            gc.fillOval(230, 95, 850, 540);
            gc.setFill(Color.rgb(95, 0, 35));
            gc.fillOval(420, 210, 170, 100);
            gc.fillOval(760, 370, 260, 140);
            gc.fillOval(560, 510, 180, 90);
        }
        desenharSprite("cenario_nucleo_bleyed", 535, 360, 160, 160);
        desenharSprite("cenario_capsula_lab", 820, 120, 120, 120);
        desenharSprite("cenario_capsula_lab", 340, 455, 110, 110);
        gc.setFill(Color.WHITE);
        gc.setFont(Font.font(18));
        gc.fillText("Núcleo Bleyed", 20, 40);
        gc.setFont(Font.font(14));
        gc.fillText("Feng Darkrus mutado protege o coração vivo da ilha.", 20, 65);
    }


private boolean jogoPausado = false;

private void alternarPause() {
    jogoPausado = !jogoPausado;

    pausePanel.setVisible(jogoPausado);
    pausePanel.setManaged(jogoPausado);

    if (!jogoPausado) {
        canvas.requestFocus();
    }
}

@FXML
private void continuarJogo() {
    jogoPausado = false;
    pausePanel.setVisible(false);
    pausePanel.setManaged(false);
    canvas.requestFocus();
}

@FXML
private void abrirOpcoes() {
    mostrarMensagem("Opções ainda não implementadas.");
}

@FXML
private void salvarJogo() {

    SaveData save = new SaveData();

    save.slot = SaveSession.getSlotAtual();
    save.nomeJogador = "Caçador";

    save.areaAtual = areaAtual;
    save.playerX = player.getX();
    save.playerY = player.getY();

    save.vida = player.getVida();
    save.moedas = player.getMoedas();

    save.madeira = player.getMadeira();
    save.pedra = player.getPedra();
    save.metal = player.getMetal();

    save.couro = player.getCouro();
    save.carne = player.getCarne();
    save.casco = player.getCasco();
    save.asa = player.getAsa();
    save.couroGrosso = player.getCouroGrosso();
    save.veneno = player.getVeneno();
    save.glandulaAcida = player.getGlandulaAcida();
    save.chifreColossal = player.getChifreColossal();
    save.coracaoRubro = player.getCoracaoRubro();

    save.pocoesVida = player.getPocoesVida();
    save.fragmentosBleyed = player.getFragmentosBleyed();
    save.ratosMortos = ratosMortos;
    save.caranguejosMortos = caranguejosMortos;
    save.morcegosMortos = morcegosMortos;
    save.javalisMortos = javalisMortos;
    save.cobrasMortas = cobrasMortas;
    save.escorpioesMortos = escorpioesMortos;
    save.lobosMortos = lobosMortos;
    save.raizesMortas = raizesMortas;
    save.avesRubrasMortas = avesRubrasMortas;
    save.experimentosMortos = experimentosMortos;
    save.soldadosMortos = soldadosMortos;
    save.hibridosMortos = hibridosMortos;

    save.missaoAceita = missaoAceita;
    save.missaoConcluida = missaoConcluida;
    save.missaoEntregue = missaoEntregue;

    save.missaoFlorestaAceita = missaoFlorestaAceita;
    save.missaoFlorestaConcluida = missaoFlorestaConcluida;
    save.missaoFlorestaEntregue = missaoFlorestaEntregue;

    save.missaoValeAceita = missaoValeAceita;
    save.missaoValeConcluida = missaoValeConcluida;
    save.missaoValeEntregue = missaoValeEntregue;

    save.missaoRubraAceita = missaoRubraAceita;
    save.missaoRubraConcluida = missaoRubraConcluida;
    save.missaoRubraEntregue = missaoRubraEntregue;

    save.missaoLaboratorioAceita = missaoLaboratorioAceita;
    save.missaoLaboratorioConcluida = missaoLaboratorioConcluida;
    save.missaoLaboratorioEntregue = missaoLaboratorioEntregue;

    save.bossLiberado = bossLiberado;
    save.bossDerrotado = bossDerrotado;
    save.bossDropColetado = bossDropColetado;

    save.armaBleyedRecebida = armaBleyedRecebida;
    save.valeLiberado = valeLiberado;
    save.bossValeLiberado = bossValeLiberado;
    save.bossValeDerrotado = bossValeDerrotado;
    save.bossValeDropColetado = bossValeDropColetado;
    save.bossRubraLiberado = bossRubraLiberado;
    save.bossRubraDerrotado = bossRubraDerrotado;
    save.bossRubraDropColetado = bossRubraDropColetado;
    save.bossFinalLiberado = bossFinalLiberado;
    save.bossFinalDerrotado = bossFinalDerrotado;
    save.jogoFinalizado = jogoFinalizado;
    save.finalEscolhido = finalEscolhido;
    save.armaBleyedNivel = armaBleyedNivel;
    save.corrupcaoBleyed = corrupcaoBleyed;
    save.florestaRubraLiberada = florestaRubraLiberada;
    save.laboratorioLiberado = laboratorioLiberado;

    save.temLancaMadeira = player.temLancaMadeira();
    save.temEspadaEnferrujada = player.temEspadaEnferrujada();
    save.temCapaceteCouro = player.temCapaceteCouro();
    save.temPeitoralSimples = player.temPeitoralSimples();
    save.temBotasCacador = player.temBotasCacador();

    System.out.println("SALVANDO...");
System.out.println("X: " + player.getX());
System.out.println("Y: " + player.getY());
    SaveDAO.salvarJogo(save);

    mostrarMensagem("Jogo salvo.");


}

@FXML
private void sairESalvar() {
    salvarJogo();

    try {
        com.mycompany.tfi.App.setRoot("Menu");
    } catch (Exception e) {
        e.printStackTrace();
    }
}

@FXML
private void sairSemSalvar() {
    try {
        com.mycompany.tfi.App.setRoot("Menu");
    } catch (Exception e) {
        e.printStackTrace();
    }
}
private void aplicarRecursosColetadosDoSave() {

    Set<String> coletados = SaveDAO.carregarRecursosColetados(SaveSession.getSlotAtual());

    for (Recurso recurso : recursos) {
        if (coletados.contains(recurso.getId())) {
            recurso.coletar();
        }
    }
}
}
