import java.time.Duration;
import java.util.Optional;
import java.util.Scanner;

public class SistemaMonitoramento {
    static Menu escolherMenu(Scanner stream) {
        System.out.println("===== OPÇÕES =====");
        for (Menu menu : Menu.values()) {
            System.out.println(menu.hint());
        }
        while (true) {
            System.out.print("Escolha uma opção: ");
            int opt = lerInteiro(stream);
            Optional<Menu> menu = Menu.fromInt(opt);
            if (menu.isPresent()) {
                return menu.get();
            } else {
                System.out.println("Opção inválida, tente novamente.");
            }
        }
    }

    private static int lerInteiro(Scanner stream) {
        while (!stream.hasNextInt()) {
            System.out.print("Digite um número válido: ");
            stream.next();
        }
        int valor = stream.nextInt();
        stream.nextLine();
        return valor;
    }

    private static double lerDouble(Scanner stream) {
        while (!stream.hasNextDouble()) {
            System.out.print("Digite um número válido: ");
            stream.next();
        }
        double valor = stream.nextDouble();
        stream.nextLine();
        return valor;
    }

    private static void controlarPropulsao(Scanner stdin, Missao missao) {
        System.out.println("1. Propulsão química");
        System.out.println("2. Propulsão elétrica");
        System.out.println("3. Desligar motores");
        System.out.print("Escolha: ");
        int opcao = lerInteiro(stdin);
        if (opcao == 3) {
            missao.desligarPropulsao();
            return;
        }
        System.out.print("Potência desejada (0-100): ");
        double potencia = lerDouble(stdin);
        String tipo = opcao == 1 ? "quimica" : "eletrica";
        missao.controlarPropulsao(tipo, potencia);
    }

    private static void gerenciarDados(Scanner stdin, Missao missao) {
        missao.exibirDadosPublicos();
        System.out.println("1. Atualizar combustível");
        System.out.println("2. Atualizar coordenadas protegidas");
        System.out.println("3. Ver coordenadas protegidas");
        System.out.println("4. Atualizar trajetória");
        System.out.println("5. Atualizar tripulantes");
        System.out.println("6. Voltar");
        System.out.print("Escolha: ");
        int opcao = lerInteiro(stdin);

        switch (opcao) {
            case 1:
                System.out.print("Novo combustível disponível (L): ");
                missao.getDadosMissao().setCombustivelDisponivel(lerDouble(stdin));
                System.out.println(missao.getDadosMissao().getAlertaCombustivel());
                break;
            case 2:
                System.out.print("Código de acesso: ");
                String codigoAtualizar = stdin.nextLine();
                System.out.print("Novas coordenadas: ");
                String coordenadas = stdin.nextLine();
                missao.getDadosMissao().setCoordenadas(coordenadas, codigoAtualizar);
                System.out.println("Coordenadas atualizadas.");
                break;
            case 3:
                System.out.print("Código de acesso: ");
                String codigoVer = stdin.nextLine();
                System.out.println("Coordenadas: " + missao.getDadosMissao().getCoordenadas(codigoVer));
                break;
            case 4:
                System.out.print("Nova trajetória: ");
                missao.getDadosMissao().setTrajetoria(stdin.nextLine());
                System.out.println("Trajetória atualizada.");
                break;
            case 5:
                System.out.print("Número de tripulantes: ");
                missao.getDadosMissao().setNumeroTripulantes(lerInteiro(stdin));
                System.out.println("Tripulação atualizada.");
                break;
            default:
                break;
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
                    try {
                        controlarPropulsao(stdin, missao);
                    } catch (IllegalArgumentException | IllegalStateException error) {
                        System.out.println("Erro: " + error.getMessage());
                    }
                    break;
                case Menu.DADOS:
                    Duration duracao = missao.tempoDeMissao();
                    System.out.println("Missão " + missao.nome);
                    System.out.format("Duração da missão: %d:%d:%d\n", duracao.toHoursPart(), duracao.toMinutesPart(),
                            duracao.toSecondsPart());
                    try {
                        gerenciarDados(stdin, missao);
                    } catch (IllegalArgumentException | SecurityException error) {
                        System.out.println("Erro: " + error.getMessage());
                    }
                    break;
                case Menu.ALERTAS:
                    System.out.println("===== ALERTAS AUTOMÁTICOS =====");
                    System.out.println(missao.getDadosMissao().getAlertaCombustivel());
                    missao.ligarSensores();
                    missao.listarSensores(true);
                    missao.desligarSensores();

                    break;
                case Menu.STATUS:
                    missao.exibirStatusCompleto();
                    break;
                default:
                    break outer;
            }
        }
        stdin.close();
    }
}
