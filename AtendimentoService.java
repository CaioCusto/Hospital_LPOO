/* import java.util.Scanner;

public class AtendimentoService {

    private HospitalControlador hospital;
    private Scanner scanner;

    public AtendimentoService(
            HospitalControlador hospital,
            Scanner scanner) {

        this.hospital = hospital;
        this.scanner = scanner;
    }

    public void colocarNaFila(Atendimento atendimento) {

        if (atendimento == null) {
            System.out.println("Nenhum atendimento disponível.");
            return;
        }

        hospital.darEntradaPaciente(atendimento);

        System.out.println("\nPaciente colocado na fila com sucesso!");
        System.out.println(
                "Paciente: " + atendimento.getPaciente().getNome()
        );
        System.out.println(
                "Prioridade: "
                        + atendimento.getTriagem().getNivelUrgencia()
        );
    }

    public void chamarProximoPaciente() {

        System.out.println("\n========================================");
        System.out.println("        CHAMAR PRÓXIMO PACIENTE");
        System.out.println("========================================");

        if (hospital.getMedicos().isEmpty()) {
            System.out.println("Nenhum médico cadastrado.");
            return;
        }

        if (hospital.getFila().espiar() == null) {
            System.out.println("A fila está vazia.");
            return;
        }

        System.out.println("\nMédicos disponíveis:");

        for (int i = 0; i < hospital.getMedicos().size(); i++) {
            Medico medico = hospital.getMedicos().get(i);

            System.out.println(
                    (i + 1) + " - "
                            + medico.getNome()
                            + " | "
                            + medico.getEspecialidade()
            );
        }

        System.out.print("\nEscolha o médico: ");
        int opcao = scanner.nextInt();
        scanner.nextLine();

        if (opcao < 1 || opcao > hospital.getMedicos().size()) {
            System.out.println("Médico inválido.");
            return;
        }

        Medico medico = hospital.getMedicos().get(opcao - 1);

        System.out.print("Digite a chave de autorização: ");
        String chave = scanner.nextLine();

        try {

            Atendimento atendimento =
                    hospital.chamarProximoPaciente(
                            medico,
                            chave
                    );

            System.out.println("\nPaciente chamado com sucesso!");
            System.out.println(
                    "Paciente: "
                            + atendimento.getPaciente().getNome()
            );

            System.out.println(
                    "Médico: "
                            + atendimento.getMedico().getNome()
            );

            System.out.println(
                    "Prioridade: "
                            + atendimento
                                    .getTriagem()
                                    .getNivelUrgencia()
            );

        } catch (AcessoNegadoException e) {

            System.out.println(
                    "\nERRO: " + e.getMessage()
            );

        } catch (FilaVaziaException e) {

            System.out.println(
                    "\nERRO: " + e.getMessage()
            );
        }
    }

    public void exibirFila() {

        System.out.println("\n========================================");
        System.out.println("          FILA DE PRIORIDADE");
        System.out.println("========================================");

        if (hospital.getFila().espiar() == null) {
            System.out.println("A fila está vazia.");
            return;
        }

        hospital.getFila().exibirFila();
    }
} */