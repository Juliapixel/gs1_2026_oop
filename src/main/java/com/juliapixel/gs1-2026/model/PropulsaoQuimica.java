package model;

public class PropulsaoQuimica extends SistemaPropulsao {
    private double litrosPropelente;
    private final double eficienciaQueima;

    public PropulsaoQuimica(double litrosPropelente) {
        super("Propulsão Química");
        if (litrosPropelente < 0.0) {
            throw new IllegalArgumentException("Propelente não pode ser negativo.");
        }
        this.litrosPropelente = litrosPropelente;
        this.eficienciaQueima = 0.82;
        this.deltaV = litrosPropelente * 10000.0;
    }

    @Override
    public double acelerar(double percentualPotencia) {
        super.prepararAceleracao(percentualPotencia);
        double consumo = potencia * 12.0;
        litrosPropelente = Math.max(0.0, litrosPropelente - consumo);
        deltaV = Math.max(0.0, deltaV - potencia * 80.0);
        empuxoAtual = calcularEmpuxo();
        return empuxoAtual;
    }

    @Override
    public double calcularEmpuxo() {
        return litrosPropelente > 0.0 ? potencia * 5000.0 * eficienciaQueima : 0.0;
    }

    public double getLitrosPropelente() {
        return litrosPropelente;
    }
}
