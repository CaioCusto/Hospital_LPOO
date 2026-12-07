public class Paciente extends Pessoa {
    private int altura;
    private double peso;
    private String alergias;
    private String planoSaude;

    public Paciente(String nome, String cpf, char sexo, int idade, int altura, double peso, String alergias, String planoSaude) {
        super(nome, cpf, sexo, idade);
        this.altura = altura;
        this.peso = peso;
        this.alergias = alergias;
        this.planoSaude = planoSaude;
    }

    public int getAltura() {
        return altura;
    }

    public double getPeso() {
        return peso;
    }

    public String getAlergias() {
        return alergias;
    }

    public String getPlanoSaude() {
        return planoSaude;
    }

    public void setAltura(int altura) {
        this.altura = altura;
    }

    public void setPeso(double peso) {
        this.peso = peso;
    }

    public void setAlergias(String alergias) {
        this.alergias = alergias;
    }

    public void setPlanoSaude(String planoSaude) {
        this.planoSaude = planoSaude;
    }
}