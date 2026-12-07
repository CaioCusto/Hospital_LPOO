public class Gerente extends Funcionario {
    private String setor;

    public Gerente(String nome, String cpf, char sexo, int idade, String matricula, String login, String senha, String setor) {
        super(nome, cpf, sexo, idade, matricula, login, senha);
        this.setor = setor;
    }

    public String getSetor() {
        return setor;
    }

    public void setSetor(String setor) {
        this.setor = setor;
    }
    
}
