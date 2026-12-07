/* import java.util.Scanner;

public class TriagemService {

    private HospitalControlador hospital;
    private Scanner scanner;

    public TriagemService(HospitalControlador hospital, Scanner scanner) {
        this.hospital = hospital;
        this.scanner = scanner;
    }

    public Atendimento realizarTriagem() {

        System.out.println("\n========================================");
        System.out.println("              TRIAGEM");
        System.out.println("========================================");

        if (hospital.getPacientes().isEmpty()) {
            System.out.println("Nenhum paciente cadastrado.");
            return null;
        }

        System.out.print("Digite o CPF do paciente: ");
        String cpf = scanner.nextLine();

        Paciente paciente = hospital.buscarPacientePorCpf(cpf);

        if (paciente == null) {
            System.out.println("Paciente não encontrado.");
            return null;
        }

        System.out.println("\nPaciente encontrado:");
        System.out.println("Nome: " + paciente.getNome());
        System.out.println("CPF: " + paciente.getCpf());

        System.out.println("\n--- Dados da triagem ---");

        System.out.print("Pressão arterial: ");
        String pressao = scanner.nextLine();

        System.out.print("Sintomas: ");
        String sintomas = scanner.nextLine();

        System.out.print("Temperatura: ");
        double temperatura = scanner.nextDouble();

        System.out.print("Oxímetro: ");
        int oximetro = scanner.nextInt();

        scanner.nextLine();

        NivelUrgencia nivelUrgencia = escolherNivelUrgencia();

        Triagem triagem = new Triagem(
                pressao,
                sintomas,
                temperatura,
                oximetro,
                nivelUrgencia
        );

        Atendimento atendimento = new Atendimento(
                paciente,
                triagem
        );

        System.out.println("\nTriagem realizada com sucesso!");
        System.out.println("Paciente: " + paciente.getNome());
        System.out.println("Classificação: " + nivelUrgencia);
        System.out.println("Cor: " + nivelUrgencia.getCor());

        return atendimento;
    }

    private NivelUrgencia escolherNivelUrgencia() {

        System.out.println("\n--- NÍVEL DE URGÊNCIA ---");
        System.out.println("1 - Emergência       (Vermelho)");
        System.out.println("2 - Muito urgente   (Laranja)");
        System.out.println("3 - Urgente         (Amarelo)");
        System.out.println("4 - Pouco urgente   (Verde)");
        System.out.println("5 - Não urgente     (Azul)");

        int opcao;

        while (true) {

            System.out.print("Escolha a classificação: ");
            opcao = scanner.nextInt();
            scanner.nextLine();

            switch (opcao) {

                case 1:
                    return NivelUrgencia.EMERGENCIA;

                case 2:
                    return NivelUrgencia.MUITO_URGENTE;

                case 3:
                    return NivelUrgencia.URGENTE;

                case 4:
                    return NivelUrgencia.POUCO_URGENTE;

                case 5:
                    return NivelUrgencia.NAO_URGENTE;

                default:
                    System.out.println(
                            "Opção inválida. Escolha entre 1 e 5."
                    );
            }
        }
    }
} */