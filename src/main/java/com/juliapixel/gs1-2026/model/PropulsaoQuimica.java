package model;

public class PropulsaoQuimica extends SistemaPropulsao {
    public PropulsaoQuimica(double litrosPropelente) {
        super();
        this.deltaV = litrosPropelente * 10000.0;
    }
}
