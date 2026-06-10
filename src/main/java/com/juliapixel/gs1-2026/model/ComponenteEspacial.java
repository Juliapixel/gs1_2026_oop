package model;

public abstract class ComponenteEspacial {
    protected double consumoW;
    protected boolean isLigado;
    protected String status;
    protected double temperatura;
    /**
     * Identificador único desse ComponenteEspacial
     */
    public final String id;
    protected String nome;

    public ComponenteEspacial(String id) {
        this(id, id);
    }

    public ComponenteEspacial(String id, String nome) {
        this.id = id;
        this.nome = nome;
        this.isLigado = false;
        this.consumoW = 0.0;
        this.status = "Desligado";
        this.temperatura = 293.15;
    }

    public double getConsumoW() {
        return this.consumoW;
    }

    public boolean isLigado() {
        return this.isLigado;
    }

    public void setLigado(boolean isLigado) {
        this.isLigado = isLigado;
        this.status = isLigado ? "Ligado" : "Desligado";
    }

    public void ligar() {
        this.setLigado(true);
    }

    public void desligar() {
        this.setLigado(false);
    }

    public String getNome() {
        return nome;
    }

    public String getStatus() {
        return status;
    }

    public double getTemperatura() {
        return temperatura;
    }

    public abstract String diagnosticar();
}
