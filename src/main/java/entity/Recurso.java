package entity;

import javafx.scene.paint.Color;

public class Recurso {

    private String tipo;
    private double x;
    private double y;
    private double largura = 34;
    private double altura = 34;
    private Color cor;
    private boolean coletado = false;
    private String id;
    
    public Recurso(String id, String tipo, double x, double y, Color cor) {
        this.id = id;
        this.tipo = tipo;
        this.x = x;
        this.y = y;
        this.cor = cor;
}
    public String getId() {
    return id;
}

    public String getTipo() { return tipo; }
    public double getX() { return x; }
    public double getY() { return y; }
    public double getLargura() { return largura; }
    public double getAltura() { return altura; }
    public Color getCor() { return cor; }
    public boolean isColetado() { return coletado; }

    public void coletar() {
        coletado = true;
    }
}
