public class ListaEncadeada {
    No inicio;

    public ListaEncadeada() {
        inicio = null;
    }

    public void inserirNoComeco(int valor) {
        No novo = new No();
        novo.valor = valor;
        if (inicio == null) {
            inicio = novo;
            return;
        }

        novo.prox = inicio;
        inicio = novo;
    }

    public void inserirNoFim(int valor) {
        No novo = new No();
        novo.valor = valor;
        if (inicio == null) {
            inicio = novo;
            return;
        }

        No aux = inicio;
        while (aux.prox != null) {
            aux = aux.prox;
        }
        aux.prox = novo;
    }

    // Inserir No a partir do valor 60
    public void inserirComPrioridade(int valor) {
        No novo = new No();
        novo.valor = valor;

        if (inicio == null) {
            inicio = novo;
            return;
        }

        if (valor < 60) {
            novo.prox = inicio;
            inicio = novo;
            return;
        }

        No atual = inicio;
        No anterior = null;

        while (atual != null && atual.valor < 60) {
            anterior = atual;
            atual = atual.prox;
        }

        if (anterior == null) {
            novo.prox = inicio;
            inicio = novo;
        } else {
            anterior.prox = novo;
            novo.prox = atual;
        }
    }

    public Integer removerNoInicio() {
        if (inicio == null) {
            return null;
        }
        No aux = inicio;
        inicio = inicio.prox;
        aux.prox = null;
        return aux.valor;
    }

    public Integer removerNoFinal() {
        if (inicio == null) {
            return null;
        }
        if (inicio.prox == null) {
            int valorRemovido = inicio.valor;
            inicio = null;
            return valorRemovido;
        }

        No aux = inicio;
        while (aux.prox.prox != null) {
            aux = aux.prox;
        }
        int valorRemovido = aux.prox.valor;
        aux.prox = null;
        return valorRemovido;
    }

    public void exibirLista() {
        if (inicio == null) {
            System.out.println("Lista vazia.");
            return;
        }
        No aux = inicio;
        System.out.println("Exibindo lista:");
        while (aux != null) {
            System.out.print(aux.valor + ", ");
            aux = aux.prox;
        }
        System.out.println("");
    }

    // questao a.
    public int comprimento() {
        int contador = 0;
        No aux = inicio;
        while (aux != null) {
            aux = aux.prox;
            contador++;
        }
        System.out.println("Existem " + contador + " elementos na lista");
        return contador;
    }

    // questao b.
    public int maiores(int n) {
        int contador = 0;
        No aux = inicio;
        while (aux != null) {
            if (aux.valor > n) {
                contador++;
            }
            aux = aux.prox;
        }
        System.out.println("Existem " + contador + " elementos maiores que " + n + " na lista");
        return contador;
    }

    // questao d.
    // No = Celula
    public No ultimaChave(int chave) {
        No aux = inicio;
        No ultimaEncontrada = null;

        while (aux != null) {

            if (aux.valor == chave) {
                ultimaEncontrada = aux;
            }

            aux = aux.prox;
        }

        return ultimaEncontrada;
    }

    // questao e.
    public void concatena(ListaEncadeada lista) {
        if (lista == null) {
            return;
        }
        if (inicio == null) {
            inicio = lista.inicio;
            return;
        }
        No aux = inicio;
        while (aux.prox != null) {
            aux = aux.prox;
        }
        aux.prox = lista.inicio;
    }

    // questao f.
    public ListaEncadeada separa(int chave) {
        ListaEncadeada novaLista = new ListaEncadeada();

        if (inicio == null) {
            return novaLista;
        }

        No aux = inicio;
        while (aux.valor != chave && aux != null) {
            aux = aux.prox;
        }

        if (aux == null || aux.prox == null) {
            return novaLista;
        }

        novaLista.inicio = aux.prox;
        aux.prox = null;
        return novaLista;
    }

    // questao g.
    public ListaEncadeada merge(ListaEncadeada lista2) {
        ListaEncadeada novaLista = new ListaEncadeada();

        No aux1 = inicio;
        No aux2 = lista2.inicio;

        while (aux1 != null || aux2 != null) {
            if (aux1 != null) {
                novaLista.inserirNoFim(aux1.valor);
                aux1 = aux1.prox;
            }

            if (aux2 != null) {
                novaLista.inserirNoFim(aux2.valor);
                aux2 = aux2.prox;
            }
        }

        return novaLista;

    }

    // questao h.
    public void inverter() {

        No anterior = null, atual = inicio, proximo;

        while (atual != null) {

            proximo = atual.prox;
            atual.prox = anterior;
            anterior = atual;
            atual = proximo;

        }

        inicio = anterior;

    }

}