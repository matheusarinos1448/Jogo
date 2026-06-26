package entity;

public class Player {

    private double x = 600;
    private double y = 300;

    private double largura = 32;
    private double altura = 32;

    private double velocidadeBase = 2.1;
    private double velocidade = 2.1;

    private int vidaBase = 110;
    private int vidaMaxima = 110;
    private int vida = 110;

    private int danoBase = 10;
    private int dano = 10;
    private int defesa = 0;

    private int moedas = 0;
    private int fragmentosBleyed = 0;

    private int madeira = 0;
    private int pedra = 0;
    private int metal = 0;
    private int couro = 0;
    private int carne = 0;
    private int casco = 0;
    private int asa = 0;
    private int couroGrosso = 0;
    private int veneno = 0;
    private int glandulaAcida = 0;
    private int chifreColossal = 0;
    private int coracaoRubro = 0;
    private int pocoesVida = 0;

    private int armaBleyedNivel = 0;

    private boolean temEspadaEnferrujada = false;
    private boolean temLancaMadeira = false;
    private boolean temCapaceteCouro = false;
    private boolean temPeitoralSimples = false;
    private boolean temBotasCacador = false;

    private Equipamento arma;
    private Equipamento capacete;
    private Equipamento peitoral;
    private Equipamento calca;
    private Equipamento botas;

    private String direcao = "baixo";

    public void mover(double dx, double dy) {
        x += dx;
        y += dy;

        if (dy < 0) direcao = "cima";
        else if (dy > 0) direcao = "baixo";
        else if (dx < 0) direcao = "esquerda";
        else if (dx > 0) direcao = "direita";
    }

    public void setPosicao(double x, double y) {
        this.x = x;
        this.y = y;
    }

    public void receberDano(int danoRecebido) {
        int danoFinal = danoRecebido - defesa;
        if (danoFinal < 1) danoFinal = 1;

        vida -= danoFinal;
        if (vida < 0) vida = 0;
    }

    public boolean estaMorto() {
        return vida <= 0;
    }

    public void curarTotal() {
        vida = vidaMaxima;
    }

    public void curar(int quantidade) {
        if (quantidade <= 0) return;
        vida += quantidade;
        if (vida > vidaMaxima) vida = vidaMaxima;
    }

    public boolean usarPocaoVida() {
        if (pocoesVida <= 0) return false;
        if (vida >= vidaMaxima) return false;
        pocoesVida--;
        curar(45);
        return true;
    }

    public boolean usarCarne() {
        if (carne <= 0) return false;
        if (vida >= vidaMaxima) return false;
        carne--;
        curar(18);
        return true;
    }

    public void ganharMoedas(int quantidade) {
        moedas += quantidade;
        if (moedas < 0) moedas = 0;
    }

    public void ganharFragmentosBleyed(int quantidade) {
        fragmentosBleyed += quantidade;
        if (fragmentosBleyed < 0) fragmentosBleyed = 0;
    }

    public void ganharMadeira(int quantidade) { madeira += quantidade; if (madeira < 0) madeira = 0; }
    public void ganharPedra(int quantidade) { pedra += quantidade; if (pedra < 0) pedra = 0; }
    public void ganharMetal(int quantidade) { metal += quantidade; if (metal < 0) metal = 0; }
    public void ganharCouro(int quantidade) { couro += quantidade; if (couro < 0) couro = 0; }
    public void ganharCarne(int quantidade) { carne += quantidade; if (carne < 0) carne = 0; }
    public void ganharCasco(int quantidade) { casco += quantidade; if (casco < 0) casco = 0; }
    public void ganharAsa(int quantidade) { asa += quantidade; if (asa < 0) asa = 0; }
    public void ganharCouroGrosso(int qtd) { couroGrosso += qtd; if (couroGrosso < 0) couroGrosso = 0; }
    public void ganharVeneno(int qtd) { veneno += qtd; if (veneno < 0) veneno = 0; }
    public void ganharGlandulaAcida(int qtd) { glandulaAcida += qtd; if (glandulaAcida < 0) glandulaAcida = 0; }
    public void ganharChifreColossal(int qtd) { chifreColossal += qtd; if (chifreColossal < 0) chifreColossal = 0; }
    public void ganharCoracaoRubro(int qtd) { coracaoRubro += qtd; if (coracaoRubro < 0) coracaoRubro = 0; }
    public void ganharPocaoVida(int qtd) { pocoesVida += qtd; if (pocoesVida < 0) pocoesVida = 0; }

    public boolean podeCriarLancaMadeira() {
        return madeira >= 3 && pedra >= 1 && !temLancaMadeira;
    }

    public void criarLancaMadeira() {
        if (!podeCriarLancaMadeira()) return;
        madeira -= 3;
        pedra -= 1;
        temLancaMadeira = true;
        equiparLancaMadeira();
    }

    public void comprarEspadaEnferrujada() {
        temEspadaEnferrujada = true;
        equiparEspadaEnferrujada();
    }

    public void comprarCapaceteCouro() {
        temCapaceteCouro = true;
        equiparCapaceteCouro();
    }

    public void comprarPeitoralSimples() {
        temPeitoralSimples = true;
        equiparPeitoralSimples();
    }

    public void comprarBotasCacador() {
        temBotasCacador = true;
        equiparBotasCacador();
    }

    public boolean equiparLancaMadeira() {
        if (!temLancaMadeira) return false;
        arma = new Equipamento("Lança de Madeira", "Arma", 5, 0, 0, 0);
        recalcularAtributos();
        return true;
    }

    public boolean equiparEspadaEnferrujada() {
        if (!temEspadaEnferrujada) return false;
        arma = new Equipamento("Espada Enferrujada", "Arma", 10, 0, 0, 0);
        recalcularAtributos();
        return true;
    }

    public boolean equiparArmaBleyedAtual() {
        if (armaBleyedNivel >= 3) {
            arma = new Equipamento("Predadora Bleyed", "Arma", 52, 10, 20, 0);
        } else if (armaBleyedNivel == 2) {
            arma = new Equipamento("Garra Bleyed", "Arma", 36, 7, 0, 0);
        } else if (armaBleyedNivel == 1) {
            arma = new Equipamento("Lâmina Bleyed", "Arma", 23, 4, 0, 0);
        } else {
            return false;
        }
        recalcularAtributos();
        return true;
    }

    public boolean equiparCapaceteCouro() {
        if (!temCapaceteCouro) return false;
        capacete = new Equipamento("Capacete de Couro", "Capacete", 0, 1, 10, 0);
        recalcularAtributos();
        return true;
    }

    public boolean equiparPeitoralSimples() {
        if (!temPeitoralSimples) return false;
        peitoral = new Equipamento("Peitoral Simples", "Peitoral", 0, 3, 20, 0);
        recalcularAtributos();
        return true;
    }

    public boolean equiparBotasCacador() {
        if (!temBotasCacador) return false;
        botas = new Equipamento("Botas de Caçador", "Botas", 0, 0, 0, 0.5);
        recalcularAtributos();
        return true;
    }

    private void recalcularAtributos() {
        dano = danoBase;
        defesa = 0;
        vidaMaxima = vidaBase;
        velocidade = velocidadeBase;

        aplicarBonus(arma);
        aplicarBonus(capacete);
        aplicarBonus(peitoral);
        aplicarBonus(calca);
        aplicarBonus(botas);

        if (vida > vidaMaxima) vida = vidaMaxima;
    }

    private void aplicarBonus(Equipamento equipamento) {
        if (equipamento == null) return;
        dano += equipamento.getBonusDano();
        defesa += equipamento.getBonusDefesa();
        vidaMaxima += equipamento.getBonusVida();
        velocidade += equipamento.getBonusVelocidade();
    }

    public void receberLaminaBleyed() {
        armaBleyedNivel = Math.max(armaBleyedNivel, 1);
        equiparArmaBleyedAtual();
    }

    public void receberGarraBleyed() {
        armaBleyedNivel = 2;
        equiparArmaBleyedAtual();
    }

    public void receberPredadoraBleyed() {
        armaBleyedNivel = 3;
        equiparArmaBleyedAtual();
    }

    public int getArmaBleyedNivel() { return armaBleyedNivel; }

    public void setArmaBleyedNivel(int armaBleyedNivel) {
        this.armaBleyedNivel = armaBleyedNivel;
        if (armaBleyedNivel > 0) {
            equiparArmaBleyedAtual();
        } else {
            recalcularAtributos();
        }
    }

    public String nomeEquipamento(Equipamento equipamento) {
        if (equipamento == null) return "Vazio";
        return equipamento.getNome();
    }

    public boolean temEspadaEnferrujada() { return temEspadaEnferrujada; }
    public boolean temLancaMadeira() { return temLancaMadeira; }
    public boolean temCapaceteCouro() { return temCapaceteCouro; }
    public boolean temPeitoralSimples() { return temPeitoralSimples; }
    public boolean temBotasCacador() { return temBotasCacador; }
    public boolean temArmaBleyed() { return armaBleyedNivel > 0; }
    public boolean temGarraBleyed() { return armaBleyedNivel >= 2; }
    public boolean temPredadoraBleyed() { return armaBleyedNivel >= 3; }

    public void restaurarEquipamentos(
            boolean temLancaMadeira,
            boolean temEspadaEnferrujada,
            boolean temCapaceteCouro,
            boolean temPeitoralSimples,
            boolean temBotasCacador,
            boolean armaBleyedRecebida
    ) {
        this.temLancaMadeira = temLancaMadeira;
        this.temEspadaEnferrujada = temEspadaEnferrujada;
        this.temCapaceteCouro = temCapaceteCouro;
        this.temPeitoralSimples = temPeitoralSimples;
        this.temBotasCacador = temBotasCacador;

        arma = null;
        capacete = null;
        peitoral = null;
        calca = null;
        botas = null;

        if (temLancaMadeira) equiparLancaMadeira();
        if (temEspadaEnferrujada) equiparEspadaEnferrujada();
        if (armaBleyedRecebida || armaBleyedNivel > 0) {
            armaBleyedNivel = Math.max(armaBleyedNivel, 1);
            equiparArmaBleyedAtual();
        }
        if (temCapaceteCouro) equiparCapaceteCouro();
        if (temPeitoralSimples) equiparPeitoralSimples();
        if (temBotasCacador) equiparBotasCacador();
        recalcularAtributos();
    }

    public String getArmaEquipada() { return nomeEquipamento(arma); }
    public String getCapaceteEquipado() { return nomeEquipamento(capacete); }
    public String getPeitoralEquipado() { return nomeEquipamento(peitoral); }
    public String getCalcaEquipada() { return nomeEquipamento(calca); }
    public String getBotasEquipadas() { return nomeEquipamento(botas); }

    public double getX() { return x; }
    public double getY() { return y; }
    public double getLargura() { return largura; }
    public double getAltura() { return altura; }
    public double getVelocidade() { return velocidade; }
    public int getVidaMaxima() { return vidaMaxima; }
    public int getVida() { return vida; }
    public int getDano() { return dano; }
    public int getDefesa() { return defesa; }
    public int getMoedas() { return moedas; }
    public int getFragmentosBleyed() { return fragmentosBleyed; }
    public int getMadeira() { return madeira; }
    public int getPedra() { return pedra; }
    public int getMetal() { return metal; }
    public int getCouro() { return couro; }
    public int getCarne() { return carne; }
    public int getCasco() { return casco; }
    public int getAsa() { return asa; }
    public String getDirecao() { return direcao; }
    public int getCouroGrosso() { return couroGrosso; }
    public int getVeneno() { return veneno; }
    public int getGlandulaAcida() { return glandulaAcida; }
    public int getChifreColossal() { return chifreColossal; }
    public int getCoracaoRubro() { return coracaoRubro; }
    public int getPocoesVida() { return pocoesVida; }

    public void setVida(int vida) { this.vida = vida; if (this.vida > vidaMaxima) this.vida = vidaMaxima; if (this.vida < 0) this.vida = 0; }
    public void setMoedas(int moedas) { this.moedas = moedas; if (this.moedas < 0) this.moedas = 0; }
    public void setFragmentosBleyed(int fragmentosBleyed) { this.fragmentosBleyed = fragmentosBleyed; if (this.fragmentosBleyed < 0) this.fragmentosBleyed = 0; }
    public void setMadeira(int madeira) { this.madeira = Math.max(0, madeira); }
    public void setPedra(int pedra) { this.pedra = Math.max(0, pedra); }
    public void setMetal(int metal) { this.metal = Math.max(0, metal); }
    public void setCouro(int couro) { this.couro = Math.max(0, couro); }
    public void setCarne(int carne) { this.carne = Math.max(0, carne); }
    public void setCasco(int casco) { this.casco = Math.max(0, casco); }
    public void setAsa(int asa) { this.asa = Math.max(0, asa); }
    public void setCouroGrosso(int couroGrosso) { this.couroGrosso = Math.max(0, couroGrosso); }
    public void setVeneno(int veneno) { this.veneno = Math.max(0, veneno); }
    public void setGlandulaAcida(int glandulaAcida) { this.glandulaAcida = Math.max(0, glandulaAcida); }
    public void setChifreColossal(int chifreColossal) { this.chifreColossal = Math.max(0, chifreColossal); }
    public void setCoracaoRubro(int coracaoRubro) { this.coracaoRubro = Math.max(0, coracaoRubro); }
    public void setPocoesVida(int pocoesVida) { this.pocoesVida = Math.max(0, pocoesVida); }
}
