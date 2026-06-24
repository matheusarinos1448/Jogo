package entity;

public class Npc {

    private double x;
    private double y;

    private final double largura = 32;
    private final double altura = 48;

    private String nome;

    public Npc(String nome, double x, double y) {
        this.nome = nome;
        this.x = x;
        this.y = y;
    }

    public double getX() { return x; }

    public double getY() { return y; }

    public double getLargura() { return largura; }

    public double getAltura() { return altura; }

    public String getNome() { return nome; }
}