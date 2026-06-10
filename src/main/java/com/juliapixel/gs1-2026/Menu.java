import java.util.Optional;

public enum Menu {
    SENSORES(1),
    PROPULSAO(2),
    DADOS(3),
    ALERTAS(4),
    SAIR(5);

    private final int opcao;

    private Menu(int opcao) {
        this.opcao = opcao;
    }

    public static Optional<Menu> fromInt(int value) {
        for (Menu menu : Menu.values()) {
            if (menu.opcao == value) {
                return Optional.of(menu);
            }
        }
        return Optional.empty();
    }

    @Override
    public String toString() {
        switch (this) {
            case ALERTAS:
                return "Alertas";
            case DADOS:
                return "Dados";
            case PROPULSAO:
                return "Propulsão";
            case SENSORES:
                return "Sensores";
            case SAIR:
                return "Sair";
            default:
                return "Menu inválido";
        }
    }

    public String hint() {
        return String.format("%d. %s", this.opcao, this.toString());
    }
}
