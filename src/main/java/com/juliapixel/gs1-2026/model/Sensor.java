package model;

public interface Sensor<T> {
    public T lerValor();

    public boolean verificarFuncionamento();

    public String retornarTipo();

    public default T lerSensor() {
        return lerValor();
    }

    public NivelAlerta getAlerta(T valor);

    public String unidade();
}
