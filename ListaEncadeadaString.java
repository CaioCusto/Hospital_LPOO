public class ListaEncadeadaString {
    NoString inicio;

    public ListaEncadeadaString() {
        inicio = null;
    }

    public void inserirNoComeco(String nome) {
        NoString novo = new NoString();
        novo.nome = nome;
        if (inicio == null) {
            inicio = novo;
            return;
        }

        novo.prox = inicio;
        inicio = novo;
    }

    public void inserirNoFim(String nome) {
        NoString novo = new NoString();
        novo.nome = nome;
        if (inicio == null) {
            inicio = novo;
            return;
        }

        NoString aux = inicio;
        while (aux.prox != null) {
            aux = aux.prox;
        }
        aux.prox = novo;
    }

    public String removerNoInicio() {
        if (inicio == null) {
            return null;
        }
        NoString aux = inicio;
        inicio = inicio.prox;
        aux.prox = null;
        return aux.nome;
    }

    public String removerNoFinal() {
        if (inicio == null) {
            return null;
        }
        if (inicio.prox == null) {
            String nomeRemovido = inicio.nome;
            inicio = null;
            return nomeRemovido;
        }

        NoString aux = inicio;
        while (aux.prox.prox != null) {
            aux = aux.prox;
        }
        String nomeRemovido = aux.prox.nome;
        aux.prox = null;
        return nomeRemovido;
    }

    public void exibirLista() {
        if (inicio == null) {
            System.out.println("Lista vazia.");
            return;
        }
        NoString aux = inicio;
        System.out.println("Exibindo lista de nomes:");
        while (aux != null) {
            System.out.print(aux.nome + ", ");
            aux = aux.prox;
        }
        System.out.println("");
    }

    public int comprimento() {
        int contador = 0;
        NoString aux = inicio;
        while (aux != null) {
            aux = aux.prox;
            contador++;
        }
        System.out.println("Existem " + contador + " nomes na lista");
        return contador;
    }

    // questao c.
    public void alteraNome(String nome, String novoNome) {
        NoString aux = inicio;
        boolean encontrado = false;
        while (aux != null) {
            if (aux.nome.equals(nome)) {
                aux.nome = novoNome;
                encontrado = true;
            }
            aux = aux.prox;
        }
        if (!encontrado) {
            System.out.println("O nome (" + nome + ") nao foi encontrado na lista.");
        }
    }
}