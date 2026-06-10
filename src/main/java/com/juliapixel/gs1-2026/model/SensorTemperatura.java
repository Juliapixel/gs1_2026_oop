package model;

public class SensorTemperatura extends ComponenteEspacial implements Sensor<Double> {
    public SensorTemperatura(String id) {
        super(id);
    }

    @Override
    public void setLigado(boolean isLigado) {
        this.consumoW = isLigado ? 0.01 : 0.0;
        super.setLigado(isLigado);
    }

    /** Retorna a temperatura em Kelvin */
    @Override
    public Double lerValor() {
        if (isLigado()) {
            return Math.random() * 10.0 + 295;
        } else {
            return Double.NaN;
        }
    }

    @Override
    public NivelAlerta getAlerta(Double valor) {
        double tempCelsius = valor - 273.15;

        if (tempCelsius > 35.0 || tempCelsius < 10.0) {
            return NivelAlerta.CRITICO;
        } else if (tempCelsius > 30.0 || tempCelsius < 13.0) {
            return NivelAlerta.ALERTA;
        } else if (tempCelsius > 25.0 || tempCelsius < 17.0) {
            return NivelAlerta.ATENCAO;
        } else {
            return NivelAlerta.NORMAL;
        }
    }

    @Override
    public String unidade() {
        return "K";
    }

    @Override
    public boolean verificarFuncionamento() {
        return isLigado() && !Double.isNaN(lerValor());
    }

    @Override
    public String retornarTipo() {
        return "Sensor de Temperatura";
    }

    @Override
    public String diagnosticar() {
        return retornarTipo() + " " + id + " - " + getStatus();
    }
}
