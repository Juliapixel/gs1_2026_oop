import java.time.Duration;
import java.time.Instant;
import java.util.ArrayList;

import model.ComponenteEspacial;
import model.DadosMissao;
import model.NivelAlerta;
import model.PropulsaoEletrica;
import model.PropulsaoQuimica;
import model.Sensor;
import model.SensorPressao;
import model.SensorRadiacao;
import model.SensorTemperatura;

public class Missao {
    public final String nome;
    private String senha;
    public final Instant inicioMissao;
    private DadosMissao dadosMissao;

    private PropulsaoQuimica propulsorSolido;
    private PropulsaoEletrica propulsorEletrico;

    private ArrayList<SensorTemperatura> termometros = new ArrayList<SensorTemperatura>();
    private ArrayList<SensorPressao> barometros = new ArrayList<SensorPressao>();
    private ArrayList<SensorRadiacao> dosimetros = new ArrayList<SensorRadiacao>();

    public Missao(String nome) {
        this.nome = nome;
        this.senha = "GS2026";
        inicioMissao = Instant.now();
        dadosMissao = new DadosMissao(1000.0);
        propulsorSolido = new PropulsaoQuimica(120.0);
        propulsorEletrico = new PropulsaoEletrica(500.0);
    }

    public Missao(String nome, String senha) {
        this.nome = nome;
        this.senha = senha;
        inicioMissao = Instant.now();
        dadosMissao = new DadosMissao(1000.0);
        propulsorSolido = new PropulsaoQuimica(120.0);
        propulsorEletrico = new PropulsaoEletrica(500.0);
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
            System.out.println(sensor.id + ": " + lido.toString() + " " + sensor.unidade()
                    + " | Funcionando: " + (sensor.verificarFuncionamento() ? "sim" : "não"));
            if (alerta.compareTo(NivelAlerta.NORMAL) > 0) {
                System.out.println(">>> " + alerta.toString().toUpperCase() + ": valor fora do limite esperado.");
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

    public void controlarPropulsao(String tipo, double potencia) {
        if ("quimica".equalsIgnoreCase(tipo)) {
            propulsorSolido.ligar();
            double empuxo = propulsorSolido.acelerar(potencia);
            System.out.format("Propulsão química acelerada a %.1f%%. Empuxo: %.2f N%n", potencia, empuxo);
            return;
        }
        if ("eletrica".equalsIgnoreCase(tipo)) {
            propulsorEletrico.ligar();
            double empuxo = propulsorEletrico.acelerar(potencia);
            System.out.format("Propulsão elétrica acelerada a %.1f%%. Empuxo: %.2f N%n", potencia, empuxo);
            return;
        }
        throw new IllegalArgumentException("Tipo de propulsão inválido.");
    }

    public void desligarPropulsao() {
        propulsorSolido.desligar();
        propulsorEletrico.desligar();
        System.out.println("Motores desligados.");
    }

    public DadosMissao getDadosMissao() {
        return dadosMissao;
    }

    public String getSenha() {
        return senha;
    }

    public void exibirDadosPublicos() {
        System.out.println("Missão " + nome);
        System.out.format("Combustível: %.1f/%.1f L (%.1f%%)%n",
                dadosMissao.getCombustivelDisponivel(),
                dadosMissao.getCapacidadeCombustivel(),
                dadosMissao.getPercentualCombustivel());
        System.out.println(dadosMissao.getAlertaCombustivel());
        System.out.println("Trajetória: " + dadosMissao.getTrajetoria());
        System.out.println("Tripulantes: " + dadosMissao.getNumeroTripulantes());
    }

    public void exibirStatusCompleto() {
        Duration duracao = tempoDeMissao();
        System.out.println("===== STATUS COMPLETO =====");
        System.out.println("Missão: " + nome);
        System.out.format("Duração: %02d:%02d:%02d%n", duracao.toHoursPart(), duracao.toMinutesPart(),
                duracao.toSecondsPart());
        exibirDadosPublicos();
        System.out.format("%s | ligado: %s | potência: %.1f%% | empuxo: %.2f N | delta-V: %.2f m/s%n",
                propulsorSolido.getNome(), propulsorSolido.isLigado() ? "sim" : "não",
                propulsorSolido.getPotencia() * 100.0, propulsorSolido.getEmpuxoAtual(),
                propulsorSolido.getDeltaV());
        System.out.format("%s | ligado: %s | potência: %.1f%% | empuxo: %.2f N | delta-V: %.2f m/s%n",
                propulsorEletrico.getNome(), propulsorEletrico.isLigado() ? "sim" : "não",
                propulsorEletrico.getPotencia() * 100.0, propulsorEletrico.getEmpuxoAtual(),
                propulsorEletrico.getDeltaV());
    }
}
