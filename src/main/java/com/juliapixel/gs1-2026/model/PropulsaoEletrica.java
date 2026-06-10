package model;

public class PropulsaoEletrica extends SistemaPropulsao {
    public PropulsaoEletrica(double cargaDisponivelKwh) {
        super();
        this.deltaV = cargaDisponivelKwh * 1000.0;
    }
}
