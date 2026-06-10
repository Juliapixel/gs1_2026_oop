package model;

public interface Sensor<T> {
    public T lerSensor();

    public NivelAlerta getAlerta(T valor);

    public String unidade();
}
