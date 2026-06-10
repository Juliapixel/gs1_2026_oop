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
    private boolean isLigado;

    SistemaPropulsao() {
        potencia = 0.0;
        deltaV = 0.0;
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
    }

    public double getPotencia() {
        return potencia;
    }

    public void setPotencia(double potencia) {
        this.potencia = Math.clamp(potencia, 0.0, 1.0);
    }

    public double getDeltaV() {
        return deltaV;
    }

}
