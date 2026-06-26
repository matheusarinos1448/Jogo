package entity;

public class Enemy {

    private static final double MULTIPLICADOR_VELOCIDADE = 0.80;

    private String tipo;

    private double x;
    private double y;

    private double largura;
    private double altura;

    private double velocidade;
    private int vida;
    private int vidaMaxima;
    private int dano;

    private String dropTipo;

    public Enemy(String tipo, double x, double y, int vida, int dano, double velocidade, String dropTipo) {
        this.tipo = tipo;
        this.x = x;
        this.y = y;
        this.vida = vida;
        this.vidaMaxima = vida;
        this.dano = dano;
        this.velocidade = velocidade;
        this.dropTipo = dropTipo;

        this.largura = 28;
        this.altura = 28;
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

    public void receberDano(int dano) {
        vida -= dano;
        if (vida < 0) vida = 0;
    }

    public boolean estaMorto() {
        return vida <= 0;
    }

    public String getTipo() { return tipo; }
    public String getDropTipo() { return dropTipo; }
    public int getDano() { return dano; }
    public int getVidaMaxima() { return vidaMaxima; }

    public double getX() { return x; }
    public double getY() { return y; }
    public double getLargura() { return largura; }
    public double getAltura() { return altura; }
    public double getVelocidade() { return velocidade; }
    public int getVida() { return vida; }

    public void setPosicao(double x, double y) {
        this.x = x;
        this.y = y;
    }
}