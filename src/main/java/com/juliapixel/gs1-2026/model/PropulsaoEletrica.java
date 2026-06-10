package model;

public class PropulsaoEletrica extends SistemaPropulsao {
    private double cargaDisponivelKwh;
    private final double eficienciaIonica;

    public PropulsaoEletrica(double cargaDisponivelKwh) {
        super("Propulsão Elétrica");
        if (cargaDisponivelKwh < 0.0) {
            throw new IllegalArgumentException("Carga elétrica não pode ser negativa.");
        }
        this.cargaDisponivelKwh = cargaDisponivelKwh;
        this.eficienciaIonica = 0.94;
        this.deltaV = cargaDisponivelKwh * 1000.0;
    }

    @Override
    public double acelerar(double percentualPotencia) {
        super.prepararAceleracao(percentualPotencia);
        double consumo = potencia * 3.5;
        cargaDisponivelKwh = Math.max(0.0, cargaDisponivelKwh - consumo);
        deltaV = Math.max(0.0, deltaV - potencia * 18.0);
        empuxoAtual = calcularEmpuxo();
        return empuxoAtual;
    }

    @Override
    public double calcularEmpuxo() {
        return cargaDisponivelKwh > 0.0 ? potencia * 850.0 * eficienciaIonica : 0.0;
    }

    public double getCargaDisponivelKwh() {
        return cargaDisponivelKwh;
    }
}
