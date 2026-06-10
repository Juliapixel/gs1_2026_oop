package model;

public class DadosMissao {
    /** Capacidade em litros (L) */
    private final double capacidadeCombustivel;
    private double combustivelDisponivel;
    private String coordenadas;
    private String codigoAcesso;
    private String trajetoria;
    private int numeroTripulantes;

    public DadosMissao(double capacidadeCombustivel) {
        if (capacidadeCombustivel <= 0.0) {
            throw new IllegalArgumentException("A capacidade de combustível deve ser positiva.");
        }
        this.capacidadeCombustivel = capacidadeCombustivel;
        this.combustivelDisponivel = capacidadeCombustivel;
        this.coordenadas = "0.0000, 0.0000, 0.0000";
        this.codigoAcesso = "GS2026";
        this.trajetoria = "Órbita terrestre baixa";
        this.numeroTripulantes = 3;
    }

    public double getCombustivelDisponivel() {
        return combustivelDisponivel;
    }

    public double getCapacidadeCombustivel() {
        return capacidadeCombustivel;
    }

    public double getPercentualCombustivel() {
        return (combustivelDisponivel / capacidadeCombustivel) * 100.0;
    }

    public void setCombustivelDisponivel(double combustivelDisponivel) {
        if (combustivelDisponivel < 0.0 || combustivelDisponivel > capacidadeCombustivel) {
            throw new IllegalArgumentException("Combustível deve ficar entre 0 e a capacidade máxima.");
        }
        this.combustivelDisponivel = combustivelDisponivel;
    }

    public String getAlertaCombustivel() {
        if (getPercentualCombustivel() < 10.0) {
            return "CRÍTICO: combustível abaixo de 10%.";
        }
        if (getPercentualCombustivel() < 20.0) {
            return "ALERTA: combustível abaixo de 20%.";
        }
        return "Combustível em nível seguro.";
    }

    public String getCoordenadas(String codigoAcesso) {
        validarCodigo(codigoAcesso);
        return coordenadas;
    }

    public void setCoordenadas(String coordenadas, String codigoAcesso) {
        validarCodigo(codigoAcesso);
        if (coordenadas == null || coordenadas.isBlank()) {
            throw new IllegalArgumentException("Coordenadas não podem ficar vazias.");
        }
        this.coordenadas = coordenadas;
    }

    public void alterarCodigoAcesso(String codigoAtual, String novoCodigo) {
        validarCodigo(codigoAtual);
        if (novoCodigo == null || novoCodigo.length() < 4) {
            throw new IllegalArgumentException("Novo código deve ter pelo menos 4 caracteres.");
        }
        this.codigoAcesso = novoCodigo;
    }

    public String getTrajetoria() {
        return trajetoria;
    }

    public void setTrajetoria(String trajetoria) {
        if (trajetoria == null || trajetoria.isBlank()) {
            throw new IllegalArgumentException("Trajetória não pode ficar vazia.");
        }
        this.trajetoria = trajetoria;
    }

    public int getNumeroTripulantes() {
        return numeroTripulantes;
    }

    public void setNumeroTripulantes(int numeroTripulantes) {
        if (numeroTripulantes < 0) {
            throw new IllegalArgumentException("Número de tripulantes não pode ser negativo.");
        }
        this.numeroTripulantes = numeroTripulantes;
    }

    private void validarCodigo(String codigoAcesso) {
        if (!this.codigoAcesso.equals(codigoAcesso)) {
            throw new SecurityException("Código de acesso inválido para dados restritos.");
        }
    }
}
