public class Medico extends Funcionario {
    private String especialidade;
    private String crm;

    public Medico(String nome, String cpf, char sexo, int idade, String matricula, String login, String senha,
            String especialidade, String crm) {
        super(nome, cpf, sexo, idade, matricula, login, senha);
        this.especialidade = especialidade;
        this.crm = crm;
    }

    public String getEspecialidade() {
        return especialidade;
    }

    public String getCrm() {
        return crm;
    }

    public void setEspecialidade(String especialidade) {
        this.especialidade = especialidade;
    }

    public void setCrm(String crm) {
        this.crm = crm;
    }
}