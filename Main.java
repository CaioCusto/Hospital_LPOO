import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        // CONTROLADOR DO HOSPITAL

        HospitalControlador hospital = new HospitalControlador();

        // PACIENTES

        Paciente paciente1 = new Paciente(
                "Joao Silva",
                "111.111.111-11",
                'M',
                35,
                175,
                78.5,
                "Nenhuma",
                "Unimed");

        Paciente paciente2 = new Paciente(
                "Maria Santos",
                "222.222.222-22",
                'F',
                42,
                162,
                65.0,
                "Camarao",
                "PlanServ");

        Paciente paciente3 = new Paciente(
                "Carlos Oliveira",
                "333.333.333-33",
                'M',
                28,
                180,
                82.0,
                "Nenhuma",
                "SUS");

        Paciente paciente4 = new Paciente(
                "Ana Souza",
                "444.444.444-44",
                'F',
                56,
                168,
                72.0,
                "Dipirona",
                "Bradesco Saude");

        Paciente paciente5 = new Paciente(
                "Pedro Santos",
                "555.555.555-55",
                'M',
                19,
                172,
                68.0,
                "Nenhuma",
                "Particular");

        // MEDICOS

        Medico medico1 = new Medico(
                "Roberto Almeida",
                "666.666.666-66",
                'M',
                45,
                "MED001",
                "roberto",
                "123",
                "Cardiologia",
                "CRM12345");

        Medico medico2 = new Medico(
                "Ana Costa",
                "777.777.777-77",
                'F',
                38,
                "MED002",
                "ana",
                "123",
                "Clinica Geral",
                "CRM67890");

        Medico medico3 = new Medico(
                "Fernanda Lima",
                "888.888.888-88",
                'F',
                41,
                "MED003",
                "fernanda",
                "123",
                "Pediatria",
                "CRM54321");

        // RECEPCIONISTAS

        Recepcionista recepcionista1 = new Recepcionista(
                "Juliana Souza",
                "999.999.999-99",
                'F',
                30,
                "REC001",
                "juliana",
                "123");

        Recepcionista recepcionista2 = new Recepcionista(
                "Lucas Ferreira",
                "101.101.101-10",
                'M',
                27,
                "REC002",
                "lucas",
                "123");

        // GERENTE

        Gerente gerente1 = new Gerente(
                "Marcos Ferreira",
                "202.202.202-20",
                'M',
                50,
                "GER001",
                "marcos",
                "123",
                "Administrativo");

        // TRIAGENS

        Triagem triagem1 = new Triagem(
                "14/9",
                "Dor intensa no peito",
                37.2,
                94,
                NivelUrgencia.EMERGENCIA);

        Triagem triagem2 = new Triagem(
                "13/8",
                "Falta de ar",
                38.1,
                95,
                NivelUrgencia.MUITO_URGENTE);

        Triagem triagem3 = new Triagem(
                "12/8",
                "Febre e dor de cabeca",
                38.5,
                97,
                NivelUrgencia.URGENTE);

        Triagem triagem4 = new Triagem(
                "12/8",
                "Dor abdominal leve",
                37.0,
                98,
                NivelUrgencia.POUCO_URGENTE);

        Triagem triagem5 = new Triagem(
                "12/7",
                "Dor de garganta leve",
                36.8,
                99,
                NivelUrgencia.NAO_URGENTE);

        // ATENDIMENTOS

        Atendimento atendimento1 = new Atendimento(paciente1, triagem1);

        Atendimento atendimento2 = new Atendimento(paciente2, triagem2);

        Atendimento atendimento3 = new Atendimento(paciente3, triagem3);

        Atendimento atendimento4 = new Atendimento(paciente4, triagem4);

        Atendimento atendimento5 = new Atendimento(paciente5, triagem5);

        // COLOCANDO OS ATENDIMENTOS NA FILA

        hospital.darEntradaPaciente(atendimento1);
        hospital.darEntradaPaciente(atendimento2);
        hospital.darEntradaPaciente(atendimento3);
        hospital.darEntradaPaciente(atendimento4);
        hospital.darEntradaPaciente(atendimento5);

        // CONTROLE DOS ATENDIMENTOS DOS MEDICOS

        Atendimento atendimentoMedico1 = null;
        Atendimento atendimentoMedico2 = null;
        Atendimento atendimentoMedico3 = null;

        // MENU PRINCIPAL

        int opcao;

        do {

            System.out.println();
            System.out.println("========================================");
            System.out.println("       SISTEMA DE GESTAO HOSPITALAR");
            System.out.println("========================================");
            System.out.println();
            System.out.println("1 - Exibir pacientes");
            System.out.println("2 - Exibir medicos");
            System.out.println("3 - Exibir funcionarios");
            System.out.println("4 - Exibir fila de prioridade");
            System.out.println("5 - Chamar proximo paciente");
            System.out.println("6 - Concluir atendimento");
            System.out.println("7 - Exibir dados de um paciente");
            System.out.println("0 - Sair");
            System.out.println();
            System.out.print("Escolha uma opcao: ");

            opcao = scanner.nextInt();
            scanner.nextLine();

            // OPCOES DO MENU

            switch (opcao) {

                // EXIBIR PACIENTES

                case 1:

                    System.out.println();
                    System.out.println("========== PACIENTES ==========");

                    System.out.println(
                            "1 - " + paciente1.getNome());

                    System.out.println(
                            "2 - " + paciente2.getNome());

                    System.out.println(
                            "3 - " + paciente3.getNome());

                    System.out.println(
                            "4 - " + paciente4.getNome());

                    System.out.println(
                            "5 - " + paciente5.getNome());

                    break;

                // EXIBIR MEDICOS

                case 2:

                    System.out.println();
                    System.out.println("========== MEDICOS ==========");

                    System.out.println(
                            "1 - " + medico1.getNome()
                                    + " | "
                                    + medico1.getEspecialidade());

                    System.out.println(
                            "2 - " + medico2.getNome()
                                    + " | "
                                    + medico2.getEspecialidade());

                    System.out.println(
                            "3 - " + medico3.getNome()
                                    + " | "
                                    + medico3.getEspecialidade());

                    break;

                // EXIBIR FUNCIONARIOS

                case 3:

                    System.out.println();
                    System.out.println("========== FUNCIONARIOS ==========");

                    System.out.println(
                            "Recepcionista: "
                                    + recepcionista1.getNome());

                    System.out.println(
                            "Recepcionista: "
                                    + recepcionista2.getNome());

                    System.out.println(
                            "Gerente: "
                                    + gerente1.getNome());

                    break;

                // EXIBIR FILA

                case 4:

                    System.out.println();
                    System.out.println(
                            "====== FILA DE PRIORIDADE ======");

                    hospital.getFila().exibirFila();

                    break;

                // CHAMAR PROXIMO PACIENTE

                case 5:

                    System.out.println();
                    System.out.println(
                            "===== CHAMAR PROXIMO PACIENTE =====");

                    System.out.println();
                    System.out.println("Medicos disponiveis:");

                    System.out.println(
                            "1 - " + medico1.getNome()
                                    + " | "
                                    + medico1.getEspecialidade());

                    System.out.println(
                            "2 - " + medico2.getNome()
                                    + " | "
                                    + medico2.getEspecialidade());

                    System.out.println(
                            "3 - " + medico3.getNome()
                                    + " | "
                                    + medico3.getEspecialidade());

                    System.out.print(
                            "\nEscolha o medico: ");

                    int escolhaMedico = scanner.nextInt();

                    scanner.nextLine();

                    Medico medicoSelecionado = null;

                    boolean medicoOcupado = false;

                    switch (escolhaMedico) {

                        case 1:

                            medicoSelecionado = medico1;

                            if (atendimentoMedico1 != null) {

                                medicoOcupado = true;

                            }

                            break;

                        case 2:

                            medicoSelecionado = medico2;

                            if (atendimentoMedico2 != null) {

                                medicoOcupado = true;

                            }

                            break;

                        case 3:

                            medicoSelecionado = medico3;

                            if (atendimentoMedico3 != null) {

                                medicoOcupado = true;

                            }

                            break;

                        default:

                            System.out.println(
                                    "Medico invalido.");

                            break;
                    }

                    if (medicoOcupado) {

                        System.out.println();
                        System.out.println(
                                "Este medico ainda possui "
                                        + "um atendimento em andamento.");

                        break;
                    }

                    if (medicoSelecionado != null) {

                        System.out.print(
                                "Digite a chave de autorizacao: ");

                        String chave = scanner.nextLine();

                        try {

                            Atendimento atendimento = hospital.chamarProximoPaciente(
                                    medicoSelecionado,
                                    chave);

                            System.out.println();

                            System.out.println(
                                    "Paciente chamado com sucesso!");

                            System.out.println(
                                    "Paciente: "
                                            + atendimento
                                                    .getPaciente()
                                                    .getNome());

                            System.out.println(
                                    "Medico: "
                                            + atendimento
                                                    .getMedico()
                                                    .getNome());

                            System.out.println(
                                    "Especialidade: "
                                            + atendimento
                                                    .getMedico()
                                                    .getEspecialidade());

                            System.out.println(
                                    "Prioridade: "
                                            + atendimento
                                                    .getTriagem()
                                                    .getNivelUrgencia());

                            System.out.println(
                                    "Status: "
                                            + atendimento.getStatus());

                            // =========================
                            // GUARDAR ATENDIMENTO ATUAL
                            // =========================

                            switch (escolhaMedico) {

                                case 1:

                                    atendimentoMedico1 = atendimento;

                                    break;

                                case 2:

                                    atendimentoMedico2 = atendimento;

                                    break;

                                case 3:

                                    atendimentoMedico3 = atendimento;

                                    break;
                            }

                        } catch (AcessoNegadoException e) {

                            System.out.println();

                            System.out.println(
                                    e.getMessage());

                        } catch (FilaVaziaException e) {

                            System.out.println();

                            System.out.println(
                                    e.getMessage());
                        }
                    }

                    break;

                // CONCLUIR ATENDIMENTO

                case 6:

                    System.out.println();
                    System.out.println(
                            "===== CONCLUIR ATENDIMENTO =====");

                    System.out.println();
                    System.out.println(
                            "1 - " + medico1.getNome());

                    System.out.println(
                            "2 - " + medico2.getNome());

                    System.out.println(
                            "3 - " + medico3.getNome());

                    System.out.print(
                            "\nEscolha o medico: ");

                    int escolhaMedicoConclusao = scanner.nextInt();

                    scanner.nextLine();

                    Atendimento atendimentoParaConcluir = null;

                    switch (escolhaMedicoConclusao) {

                        case 1:

                            atendimentoParaConcluir = atendimentoMedico1;

                            break;

                        case 2:

                            atendimentoParaConcluir = atendimentoMedico2;

                            break;

                        case 3:

                            atendimentoParaConcluir = atendimentoMedico3;

                            break;

                        default:

                            System.out.println(
                                    "Medico invalido.");

                            break;
                    }

                    if (atendimentoParaConcluir == null) {

                        System.out.println();

                        System.out.println(
                                "Este medico nao possui "
                                        + "atendimento em andamento.");

                        break;
                    }

                    // =========================
                    // ALTERAR STATUS
                    // =========================

                    atendimentoParaConcluir.setStatus(
                            StatusAtendimento.ATENDIDO);

                    System.out.println();

                    System.out.println(
                            "Atendimento concluido com sucesso!");

                    System.out.println(
                            "Paciente: "
                                    + atendimentoParaConcluir
                                            .getPaciente()
                                            .getNome());

                    System.out.println(
                            "Medico: "
                                    + atendimentoParaConcluir
                                            .getMedico()
                                            .getNome());

                    System.out.println(
                            "Status: "
                                    + atendimentoParaConcluir
                                            .getStatus());

                    // =========================
                    // LIBERAR O MEDICO
                    // =========================

                    switch (escolhaMedicoConclusao) {

                        case 1:

                            atendimentoMedico1 = null;

                            break;

                        case 2:

                            atendimentoMedico2 = null;

                            break;

                        case 3:

                            atendimentoMedico3 = null;

                            break;
                    }

                    break;

                // DADOS DO PACIENTE

                case 7:

                    System.out.println();
                    System.out.println(
                            "===== DADOS DO PACIENTE =====");

                    System.out.println(
                            "1 - " + paciente1.getNome());

                    System.out.println(
                            "2 - " + paciente2.getNome());

                    System.out.println(
                            "3 - " + paciente3.getNome());

                    System.out.println(
                            "4 - " + paciente4.getNome());

                    System.out.println(
                            "5 - " + paciente5.getNome());

                    System.out.print(
                            "\nEscolha o paciente: ");

                    int escolhaPaciente = scanner.nextInt();

                    scanner.nextLine();

                    Paciente pacienteSelecionado = null;

                    switch (escolhaPaciente) {

                        case 1:

                            pacienteSelecionado = paciente1;

                            break;

                        case 2:

                            pacienteSelecionado = paciente2;

                            break;

                        case 3:

                            pacienteSelecionado = paciente3;

                            break;

                        case 4:

                            pacienteSelecionado = paciente4;

                            break;

                        case 5:

                            pacienteSelecionado = paciente5;

                            break;

                        default:

                            System.out.println(
                                    "Paciente invalido.");

                            break;
                    }

                    if (pacienteSelecionado != null) {

                        System.out.println();

                        System.out.println(
                                "Nome: "
                                        + pacienteSelecionado
                                                .getNome());

                        System.out.println(
                                "CPF: "
                                        + pacienteSelecionado
                                                .getCpf());

                        System.out.println(
                                "Sexo: "
                                        + pacienteSelecionado
                                                .getSexo());

                        System.out.println(
                                "Idade: "
                                        + pacienteSelecionado
                                                .getIdade());

                        System.out.println(
                                "Altura: "
                                        + pacienteSelecionado
                                                .getAltura()
                                        + " cm");

                        System.out.println(
                                "Peso: "
                                        + pacienteSelecionado
                                                .getPeso()
                                        + " kg");

                        System.out.println(
                                "Alergias: "
                                        + pacienteSelecionado
                                                .getAlergias());

                        System.out.println(
                                "Plano de saude: "
                                        + pacienteSelecionado
                                                .getPlanoSaude());
                    }

                    break;

                // SAIR

                case 0:

                    System.out.println();

                    System.out.println(
                            "Encerrando o sistema...");

                    break;

                // OPCAO INVALIDA

                default:

                    System.out.println();

                    System.out.println(
                            "Opcao invalida!");

                    break;
            }

        } while (opcao != 0);

        scanner.close();
    }
}