import java.time.Duration;
import java.time.Instant;
import java.util.ArrayList;

import model.ComponenteEspacial;
import model.NivelAlerta;
import model.PropulsaoEletrica;
import model.PropulsaoQuimica;
import model.Sensor;
import model.SensorPressao;
import model.SensorRadiacao;
import model.SensorTemperatura;

public class Missao {
    public final String nome;
    public final Instant inicioMissao;

    private PropulsaoQuimica propulsorSolido;
    private PropulsaoEletrica propulsorEletrico;

    private ArrayList<SensorTemperatura> termometros = new ArrayList<SensorTemperatura>();
    private ArrayList<SensorPressao> barometros = new ArrayList<SensorPressao>();
    private ArrayList<SensorRadiacao> dosimetros = new ArrayList<SensorRadiacao>();

    public Missao(String nome) {
        this.nome = nome;
        inicioMissao = Instant.now();
    }

    public Duration tempoDeMissao() {
        return Duration.between(inicioMissao, Instant.now());
    }

    public void registrarTermometros(int quantidade) {
        for (int i = 0; i < quantidade; i++) {
            termometros.add(new SensorTemperatura("TERM" + termometros.size()));
        }
    }

    public void registrarBarometros(int quantidade) {
        for (int i = 0; i < quantidade; i++) {
            barometros.add(new SensorPressao("PRES" + barometros.size()));
        }
    }

    public void registrarDosimetros(int quantidade) {
        for (int i = 0; i < quantidade; i++) {
            dosimetros.add(new SensorRadiacao("RAD" + dosimetros.size()));
        }
    }

    private <S, T extends ComponenteEspacial & Sensor<S>> void iterarSensores(Iterable<T> iter,
            boolean somenteAlertas) {
        for (T sensor : iter) {
            S lido = sensor.lerSensor();
            NivelAlerta alerta = sensor.getAlerta(lido);
            if (somenteAlertas && alerta.compareTo(NivelAlerta.NORMAL) <= 0) {
                continue;
            }
            System.out.println(sensor.id + ": " + lido.toString() + " " + sensor.unidade());
            if (alerta.compareTo(NivelAlerta.NORMAL) > 0) {
                System.out.println("Valor anormal: " + alerta.toString());
            }
        }
    }

    public void ligarSensores() {
        for (SensorPressao sensorPressao : barometros) {
            sensorPressao.ligar();
        }
        for (SensorRadiacao sensorRadiacao : dosimetros) {
            sensorRadiacao.ligar();
        }
        for (SensorTemperatura sensorTemperatura : termometros) {
            sensorTemperatura.ligar();
        }
    }

    public void desligarSensores() {
        for (SensorPressao sensorPressao : barometros) {
            sensorPressao.desligar();
        }
        for (SensorRadiacao sensorRadiacao : dosimetros) {
            sensorRadiacao.desligar();
        }
        for (SensorTemperatura sensorTemperatura : termometros) {
            sensorTemperatura.desligar();
        }
    }

    public void listarSensores(boolean somenteAlertas) {
        System.out.println("Termômetros:");
        iterarSensores(termometros, somenteAlertas);
        System.out.println("Barômetros:");
        iterarSensores(barometros, somenteAlertas);
        System.out.println("Dosímetros:");
        iterarSensores(dosimetros, somenteAlertas);
    }
}
