public class No {
    private Atendimento atendimento;
    private No proximo;

    public No(Atendimento atendimento) {
        this.atendimento = atendimento;
        this.proximo = null;
    }

    public Atendimento getAtendimento() {
        return atendimento;
    }

    public No getProximo() {
        return proximo;
    }

    public void setProximo(No proximo) {
        this.proximo = proximo;
    }
}