package entity;

public class Equipamento {

    private String nome;
    private String slot;
    private int bonusDano;
    private int bonusDefesa;
    private int bonusVida;
    private double bonusVelocidade;

    public Equipamento(String nome, String slot, int bonusDano, int bonusDefesa, int bonusVida, double bonusVelocidade) {
        this.nome = nome;
        this.slot = slot;
        this.bonusDano = bonusDano;
        this.bonusDefesa = bonusDefesa;
        this.bonusVida = bonusVida;
        this.bonusVelocidade = bonusVelocidade;
    }

    public String getNome() { return nome; }
    public String getSlot() { return slot; }
    public int getBonusDano() { return bonusDano; }
    public int getBonusDefesa() { return bonusDefesa; }
    public int getBonusVida() { return bonusVida; }
    public double getBonusVelocidade() { return bonusVelocidade; }
}