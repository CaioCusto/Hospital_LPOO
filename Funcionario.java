public abstract class Funcionario extends Pessoa {
    private String matricula;
    private String login;
    private String senha;

    public Funcionario(String nome, String cpf, char sexo, int idade, String matricula, String login, String senha) {
        super(nome, cpf, sexo, idade);
        this.matricula = matricula;
        this.login = login;
        this.senha = senha;
    }

    public String getMatricula() {
        return matricula;
    }

    public String getLogin() {
        return login;
    }

    public String getSenha() {
        return senha;
    }

    public void setMatricula(String matricula) {
        this.matricula = matricula;
    }

    public void setLogin(String login) {
        this.login = login;
    }

    public void setSenha(String senha) {
        this.senha = senha;
    }
}
