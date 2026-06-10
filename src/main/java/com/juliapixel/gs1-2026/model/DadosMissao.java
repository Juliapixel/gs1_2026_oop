package model;

public class DadosMissao {
    /** Capacidade em litros (L) */
    private final double capacidadeCombustivel;

    private double combustivelDisponivel;

    public DadosMissao(double capacidadeCombustivel) {
        this.capacidadeCombustivel = capacidadeCombustivel;
        this.combustivelDisponivel = capacidadeCombustivel;
    }

    public double getCombustivelDisponivel() {
        return combustivelDisponivel;
    }

    public double getCapacidadeCombustivel() {
        return capacidadeCombustivel;
    }
}
