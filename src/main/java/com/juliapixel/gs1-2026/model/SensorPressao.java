package model;

public class SensorPressao extends ComponenteEspacial implements Sensor<Double> {
    public SensorPressao(String id) {
        super(id);
    }

    @Override
    public void setLigado(boolean isLigado) {
        this.consumoW = isLigado ? 0.005 : 0.0;
        super.setLigado(isLigado);
    }

    /** Retorna a pressão em atmosferas (atm) */
    @Override
    public Double lerValor() {
        if (isLigado()) {
            return Math.random() * 0.1 + 0.95;
        } else {
            return Double.NaN;
        }
    }

    @Override
    public NivelAlerta getAlerta(Double valor) {
        double diff = Math.abs(1.0 - valor);
        if (diff > 0.2) {
            return NivelAlerta.CRITICO;
        } else if (diff > 0.1) {
            return NivelAlerta.ALERTA;
        } else if (diff > 0.04) {
            return NivelAlerta.ATENCAO;
        } else {
            return NivelAlerta.NORMAL;
        }
    }

    @Override
    public String unidade() {
        return "atm";
    }

    @Override
    public boolean verificarFuncionamento() {
        return isLigado() && !Double.isNaN(lerValor());
    }

    @Override
    public String retornarTipo() {
        return "Sensor de Pressão";
    }

    @Override
    public String diagnosticar() {
        return retornarTipo() + " " + id + " - " + getStatus();
    }
}
