/* import java.util.Scanner;

public class CadastroService {

    private HospitalControlador hospital;
    private Scanner scanner;

    public CadastroService(
            HospitalControlador hospital,
            Scanner scanner) {

        this.hospital = hospital;
        this.scanner = scanner;
    }

    // =========================
    // CADASTRAR PACIENTE
    // =========================

    public void cadastrarPaciente() {

        System.out.println("\n===== CADASTRO DE PACIENTE =====");

        System.out.print("Nome: ");
        String nome = scanner.nextLine();

        System.out.print("CPF: ");
        String cpf = scanner.nextLine();

        // Verifica se o CPF já está cadastrado
        if (hospital.buscarPacientePorCpf(cpf) != null) {
            System.out.println("Já existe um paciente cadastrado com esse CPF.");
            return;
        }

        System.out.print("Sexo (M/F): ");
        char sexo = scanner.nextLine().charAt(0);

        System.out.print("Idade: ");
        int idade = scanner.nextInt();

        System.out.print("Altura (cm): ");
        int altura = scanner.nextInt();

        System.out.print("Peso (kg): ");
        double peso = scanner.nextDouble();

        scanner.nextLine();

        System.out.print("Alergias: ");
        String alergias = scanner.nextLine();

        System.out.print("Plano de saúde: ");
        String planoSaude = scanner.nextLine();

        Paciente paciente = new Paciente(
                nome,
                cpf,
                sexo,
                idade,
                altura,
                peso,
                alergias,
                planoSaude
        );

        hospital.cadastrarPaciente(paciente);

        System.out.println("\nPaciente cadastrado com sucesso!");
    }

    // =========================
    // CADASTRAR MÉDICO
    // =========================

    public void cadastrarMedico() {

        System.out.println("\n===== CADASTRO DE MÉDICO =====");

        System.out.print("Nome: ");
        String nome = scanner.nextLine();

        System.out.print("CPF: ");
        String cpf = scanner.nextLine();

        System.out.print("Sexo (M/F): ");
        char sexo = scanner.nextLine().charAt(0);

        System.out.print("Idade: ");
        int idade = scanner.nextInt();

        scanner.nextLine();

        System.out.print("Matrícula: ");
        String matricula = scanner.nextLine();

        System.out.print("Login: ");
        String login = scanner.nextLine();

        System.out.print("Senha: ");
        String senha = scanner.nextLine();

        System.out.print("Especialidade: ");
        String especialidade = scanner.nextLine();

        System.out.print("CRM: ");
        String crm = scanner.nextLine();

        Medico medico = new Medico(
                nome,
                cpf,
                sexo,
                idade,
                matricula,
                login,
                senha,
                especialidade,
                crm
        );

        hospital.cadastrarMedico(medico);

        System.out.println("\nMédico cadastrado com sucesso!");
    }

    // =========================
    // CADASTRAR RECEPCIONISTA
    // =========================

    public void cadastrarRecepcionista() {

        System.out.println("\n===== CADASTRO DE RECEPCIONISTA =====");

        System.out.print("Nome: ");
        String nome = scanner.nextLine();

        System.out.print("CPF: ");
        String cpf = scanner.nextLine();

        System.out.print("Sexo (M/F): ");
        char sexo = scanner.nextLine().charAt(0);

        System.out.print("Idade: ");
        int idade = scanner.nextInt();

        scanner.nextLine();

        System.out.print("Matrícula: ");
        String matricula = scanner.nextLine();

        System.out.print("Login: ");
        String login = scanner.nextLine();

        System.out.print("Senha: ");
        String senha = scanner.nextLine();

        Recepcionista recepcionista = new Recepcionista(
                nome,
                cpf,
                sexo,
                idade,
                matricula,
                login,
                senha
        );

        hospital.cadastrarRecepcionista(recepcionista);

        System.out.println("\nRecepcionista cadastrado com sucesso!");
    }

    // =========================
    // CADASTRAR GERENTE
    // =========================

    public void cadastrarGerente() {

        System.out.println("\n===== CADASTRO DE GERENTE =====");

        System.out.print("Nome: ");
        String nome = scanner.nextLine();

        System.out.print("CPF: ");
        String cpf = scanner.nextLine();

        System.out.print("Sexo (M/F): ");
        char sexo = scanner.nextLine().charAt(0);

        System.out.print("Idade: ");
        int idade = scanner.nextInt();

        scanner.nextLine();

        System.out.print("Matrícula: ");
        String matricula = scanner.nextLine();

        System.out.print("Login: ");
        String login = scanner.nextLine();

        System.out.print("Senha: ");
        String senha = scanner.nextLine();

        System.out.print("Setor: ");
        String setor = scanner.nextLine();

        Gerente gerente = new Gerente(
                nome,
                cpf,
                sexo,
                idade,
                matricula,
                login,
                senha,
                setor
        );

        hospital.cadastrarGerente(gerente);

        System.out.println("\nGerente cadastrado com sucesso!");
    }
} */