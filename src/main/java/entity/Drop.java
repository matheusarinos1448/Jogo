package entity;

public class Drop {

    private double x;
    private double y;

    private double largura = 18;
    private double altura = 18;

    private String tipo;

    public Drop(String tipo, double x, double y) {
        this.tipo = tipo;
        this.x = x;
        this.y = y;
    }

    public double getX() { return x; }

    public double getY() { return y; }

    public double getLargura() { return largura; }

    public double getAltura() { return altura; }

    public String getTipo() { return tipo; }
}