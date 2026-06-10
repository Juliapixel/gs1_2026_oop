package model;

public abstract class SistemaPropulsao {
    /**
     * Medida do impulso restante disponível para este sistema de propulsão
     * em metros por segundo (m/s)
     */
    protected double deltaV;
    /**
     * Valor que representa a potência do SistemaPropulsao, sendo 1.0
     * a potência máxima suportada
     */
    protected double potencia;
    protected double empuxoAtual;
    protected String nome;
    private boolean isLigado;

    SistemaPropulsao(String nome) {
        this.nome = nome;
        potencia = 0.0;
        deltaV = 0.0;
        empuxoAtual = 0.0;
    }

    public boolean isLigado() {
        return this.isLigado;
    }

    public void setLigado(boolean isLigado) {
        this.isLigado = isLigado;
    }

    public void ligar() {
        this.setLigado(true);
    }

    public void desligar() {
        this.setLigado(false);
        this.potencia = 0.0;
        this.empuxoAtual = 0.0;
    }

    public double getPotencia() {
        return potencia;
    }

    public void setPotencia(double potencia) {
        if (potencia < 0.0 || potencia > 1.0) {
            throw new IllegalArgumentException("Potência deve ficar entre 0% e 100%.");
        }
        this.potencia = potencia;
    }

    public double getDeltaV() {
        return deltaV;
    }

    public double getEmpuxoAtual() {
        return empuxoAtual;
    }

    public String getNome() {
        return nome;
    }

    protected void prepararAceleracao(double percentualPotencia) {
        if (!isLigado()) {
            throw new IllegalStateException("Ligue o sistema de propulsão antes de acelerar.");
        }
        if (percentualPotencia < 0.0 || percentualPotencia > 100.0) {
            throw new IllegalArgumentException("Potência deve ficar entre 0 e 100.");
        }
        setPotencia(percentualPotencia / 100.0);
    }

    public abstract double acelerar(double percentualPotencia);

    public abstract double calcularEmpuxo();
}
