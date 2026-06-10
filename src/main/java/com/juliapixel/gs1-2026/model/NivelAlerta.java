package model;

public enum NivelAlerta {
    NORMAL,
    ATENCAO,
    ALERTA,
    CRITICO;

    @Override
    public String toString() {
        switch (this) {
            case ALERTA:
                return "Alerta";
            case ATENCAO:
                return "Atenção";
            case CRITICO:
                return "Crítico";
            case NORMAL:
                return "Normal";
            default:
                return "";
        }

    }
}
