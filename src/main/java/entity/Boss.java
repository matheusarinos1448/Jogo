package entity;

public class Boss {

    private static final double MULTIPLICADOR_VELOCIDADE = 0.80;

    private String nome;
    private double x;
    private double y;
    private double largura = 90;
    private double altura = 90;

    private int vida;
    private int vidaMaxima;
    private int dano;
    private double velocidade;

    private boolean derrotado = false;

    public Boss(String nome, double x, double y, int vida, int dano, double velocidade) {
        this.nome = nome;
        this.x = x;
        this.y = y;
        this.vida = vida;
        this.vidaMaxima = vida;
        this.dano = dano;
        this.velocidade = velocidade;
    }

    public void seguir(Player player) {
        double dx = player.getX() - x;
        double dy = player.getY() - y;
        double distancia = Math.sqrt(dx * dx + dy * dy);

        if (distancia > 1) {
            x += (dx / distancia) * velocidade * MULTIPLICADOR_VELOCIDADE;
            y += (dy / distancia) * velocidade * MULTIPLICADOR_VELOCIDADE;
        }
    }

    public void receberDano(int danoRecebido) {
        vida -= danoRecebido;
        if (vida <= 0) {
            vida = 0;
            derrotado = true;
        }
    }

    public String getNome() { return nome; }
    public double getX() { return x; }
    public double getY() { return y; }
    public double getLargura() { return largura; }
    public double getAltura() { return altura; }
    public int getVida() { return vida; }
    public int getVidaMaxima() { return vidaMaxima; }
    public int getDano() { return dano; }
    public boolean isDerrotado() { return derrotado; }
}