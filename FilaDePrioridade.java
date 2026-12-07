public class FilaDePrioridade {
    private No inicio;

    public FilaDePrioridade() {
        inicio = null;
    }

    public Atendimento espiar() {
        if (inicio == null) {
            return null;
        }
        return inicio.getAtendimento();
    }

    public void exibirFila() {
        No aux = inicio;
        while (aux != null) {
            System.out.println(aux.getAtendimento());
            aux = aux.getProximo();
        }
    }

    public void enfileirar(Atendimento atendimento) {
        No atual = inicio;
        
        if (atendimento == null) {
            return;
        }

        if (inicio == null || atendimento.getTriagem().getNivelUrgencia().getPeso() > inicio.getAtendimento()
                .getTriagem().getNivelUrgencia().getPeso()) {
            inserirNoComeco(atendimento);
            return;
        }
            // Enquanto peso do atual.proximo for maior ou igual que o atendimento que sera
            // inserido, proximo No
            while (atual.getProximo() != null && atual.getProximo().getAtendimento().getTriagem().getNivelUrgencia().getPeso() >= atendimento
                    .getTriagem().getNivelUrgencia().getPeso()) {
                atual = atual.getProximo();
            }
            // novo recebe a referencia do proximo e o anterior recebe referencia para o
            // novo
            No novo = new No(atendimento);
            novo.setProximo(atual.getProximo());
            atual.setProximo(novo);
    }

    public Atendimento desenfileirar() {
        if (inicio == null) {
            return null;
        }
        No aux = inicio;
        inicio = inicio.getProximo();
        aux.setProximo(null);
        return aux.getAtendimento();
    }

    private void inserirNoComeco(Atendimento atendimento) {
        No novo = new No(atendimento);
        if (inicio == null) {
            inicio = novo;
            return;
        }

        novo.setProximo(inicio);
        inicio = novo;
    }

}