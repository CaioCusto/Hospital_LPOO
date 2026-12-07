/* import java.util.Scanner;

public class Menu {

    private Scanner scanner;
    private HospitalControlador hospital;

    private CadastroService cadastroService;
    private TriagemService triagemService;
    private AtendimentoService atendimentoService;

    private Atendimento atendimentoAtual;

    public Menu() {

        scanner = new Scanner(System.in);

        hospital = new HospitalControlador();

        cadastroService =
                new CadastroService(
                        hospital,
                        scanner
                );

        triagemService =
                new TriagemService(
                        hospital,
                        scanner
                );

        atendimentoService =
                new AtendimentoService(
                        hospital,
                        scanner
                );

        atendimentoAtual = null;
    }

    public void iniciar() {

        int opcao;

        do {

            exibirMenu();

            opcao = scanner.nextInt();
            scanner.nextLine();

            executarOpcao(opcao);

        } while (opcao != 0);

        scanner.close();

        System.out.println(
                "\nSistema encerrado."
        );
    }

    private void exibirMenu() {

        System.out.println("\n");
        System.out.println("========================================");
        System.out.println("       SISTEMA DE GESTÃO HOSPITALAR");
        System.out.println("========================================");
        System.out.println();
        System.out.println("  1 - Registrar paciente");
        System.out.println("  2 - Registrar médico");
        System.out.println("  3 - Registrar recepcionista");
        System.out.println("  4 - Registrar gerente");
        System.out.println();
        System.out.println("  5 - Realizar triagem");
        System.out.println("  6 - Colocar paciente na fila");
        System.out.println("  7 - Chamar próximo paciente");
        System.out.println("  8 - Exibir fila");
        System.out.println();
        System.out.println("  9 - Listar pacientes");
        System.out.println(" 10 - Listar médicos");
        System.out.println();
        System.out.println("  0 - Sair");
        System.out.println();
        System.out.println("========================================");

        System.out.print("Escolha uma opção: ");
    }

    private void executarOpcao(int opcao) {

        switch (opcao) {

            case 1:
                cadastroService.cadastrarPaciente();
                break;

            case 2:
                cadastroService.cadastrarMedico();
                break;

            case 3:
                cadastroService.cadastrarRecepcionista();
                break;

            case 4:
                cadastroService.cadastrarGerente();
                break;

            case 5:
                atendimentoAtual =
                        triagemService.realizarTriagem();
                break;

            case 6:
                atendimentoService
                        .colocarNaFila(atendimentoAtual);

                atendimentoAtual = null;
                break;

            case 7:
                atendimentoService
                        .chamarProximoPaciente();
                break;

            case 8:
                atendimentoService
                        .exibirFila();
                break;

            case 9:
                listarPacientes();
                break;

            case 10:
                listarMedicos();
                break;

            case 0:
                break;

            default:
                System.out.println(
                        "\nOpção inválida!"
                );
        }
    }

    private void listarPacientes() {

        System.out.println("\n========================================");
        System.out.println("             PACIENTES");
        System.out.println("========================================");

        if (hospital.getPacientes().isEmpty()) {
            System.out.println(
                    "Nenhum paciente cadastrado."
            );
            return;
        }

        for (Paciente paciente :
                hospital.getPacientes()) {

            System.out.println(
                    "Nome: " + paciente.getNome()
            );

            System.out.println(
                    "CPF: " + paciente.getCpf()
            );

            System.out.println(
                    "Idade: " + paciente.getIdade()
            );

            System.out.println("----------------------------------------");
        }
    }

    private void listarMedicos() {

        System.out.println("\n========================================");
        System.out.println("               MÉDICOS");
        System.out.println("========================================");

        if (hospital.getMedicos().isEmpty()) {
            System.out.println(
                    "Nenhum médico cadastrado."
            );
            return;
        }

        for (Medico medico :
                hospital.getMedicos()) {

            System.out.println(
                    "Nome: " + medico.getNome()
            );

            System.out.println(
                    "CRM: " + medico.getCrm()
            );

            System.out.println(
                    "Especialidade: "
                            + medico.getEspecialidade()
            );

            System.out.println("----------------------------------------");
        }
    }
} */