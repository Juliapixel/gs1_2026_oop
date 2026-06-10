package model;

public abstract class ComponenteEspacial {
    protected double consumoW;
    protected boolean isLigado;
    /**
     * Identificador único desse ComponenteEspacial
     */
    public final String id;

    public ComponenteEspacial(String id) {
        this.id = id;
        this.isLigado = false;
        this.consumoW = 0.0;
    }

    public double getConsumoW() {
        return this.consumoW;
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
}
