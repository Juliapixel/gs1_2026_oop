import java.io.InputStream;
import java.time.Duration;
import java.util.Optional;
import java.util.Scanner;

public class SistemaMonitoramento {
    static Menu escolherMenu(Scanner stream) {
        System.out.println("===== OPÇÕES =====");
        Menu.values();
        for (Menu menu : Menu.values()) {
            System.out.println(menu.hint());
        }
        while (true) {
            System.out.print("Escolha uma opção: ");
            int opt = stream.nextInt();
            Optional<Menu> menu = Menu.fromInt(opt);
            if (menu.isPresent()) {
                return menu.get();
            } else {
                System.out.println("Opção inválida, tente novamente.");
            }
        }
    }

    public static void main(String[] args) {
        Scanner stdin = new Scanner(System.in);
        Missao missao = new Missao("Artemis LXVII");
        missao.registrarTermometros(3);
        missao.registrarDosimetros(2);
        missao.registrarBarometros(6);

        outer: while (true) {
            Menu menu = SistemaMonitoramento.escolherMenu(stdin);
            switch (menu) {
                case Menu.SENSORES:
                    missao.ligarSensores();
                    missao.listarSensores(false);
                    missao.desligarSensores();
                    break;
                case Menu.PROPULSAO:
                    break;
                case Menu.DADOS:
                    Duration duracao = missao.tempoDeMissao();
                    System.out.println("Missão " + missao.nome);
                    System.out.format("Duração da missão: %d:%d:%d\n", duracao.toHoursPart(), duracao.toMinutesPart(),
                            duracao.toSecondsPart());
                    break;
                case Menu.ALERTAS:
                    missao.ligarSensores();
                    missao.listarSensores(true);
                    missao.desligarSensores();

                    break;
                default:
                    break outer;
            }
        }
        stdin.close();
    }
}
