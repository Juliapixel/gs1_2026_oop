package model;

public class SensorRadiacao extends ComponenteEspacial implements Sensor<Double> {
    public SensorRadiacao(String id) {
        super(id);
    }

    @Override
    public void setLigado(boolean isLigado) {
        this.consumoW = isLigado ? 0.1 : 0.0;
        super.setLigado(isLigado);
    }

    /** Retorna a dose de radiação em microSieverts (uSv) por hora */
    @Override
    public Double lerValor() {
        if (isLigado()) {
            return Math.random() * 70.0 + 30.0;
        } else {
            return Double.NaN;
        }
    }

    @Override
    public NivelAlerta getAlerta(Double valor) {
        if (valor > 30000.0) {
            return NivelAlerta.CRITICO;
        } else if (valor > 5000.0) {
            return NivelAlerta.ALERTA;
        } else if (valor > 100.0) {
            return NivelAlerta.ATENCAO;
        } else {
            return NivelAlerta.NORMAL;
        }
    }

    @Override
    public String unidade() {
        return "uSv/h";
    }

    @Override
    public boolean verificarFuncionamento() {
        return isLigado() && !Double.isNaN(lerValor());
    }

    @Override
    public String retornarTipo() {
        return "Sensor de Radiação";
    }

    @Override
    public String diagnosticar() {
        return retornarTipo() + " " + id + " - " + getStatus();
    }
}
