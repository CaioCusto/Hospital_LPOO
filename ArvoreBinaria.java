public class ArvoreBinaria {

    private Celula raiz;

    public ArvoreBinaria() {
        raiz = null;
    }

    public void inserir(char letra) {
        Celula novo = new Celula(letra);
        if (raiz == null) {
            raiz = novo;
            return;
        }
        Celula aux = raiz;
        Celula atual = raiz;
        while (aux != null) {
            if (letra < aux.getLetra()) {
                atual = aux;
                aux = aux.getEsq();
            } else {
                atual = aux;
                aux = aux.getDir();
            }
        }
        if (letra < atual.getLetra()) {
            atual.setEsq(novo);
        } else {
            atual.setDir(novo);
        }
    }

    public Celula buscar(char letra){
        Celula atual = raiz;

        while (atual != null) {

        if (letra == atual.getLetra()) {
            return atual;
        }

        if (letra < atual.getLetra()) {
            atual = atual.getEsq();
        } else {
            atual = atual.getDir();
        }
    }

    return null;
    }

    public void inOrder() {
        Celula localRoot = raiz;
        this.inOrder(localRoot);
    }

    private void inOrder(Celula localRoot) {
        if (localRoot != null) {
            inOrder(localRoot.getEsq());
            System.out.print(localRoot.getLetra() + " ");
            localRoot.getListaNomes().exibirLista();
            System.out.println();
            inOrder(localRoot.getDir());
        }
    }

    private Celula getSucessor(Celula noDel) {
        Celula paiSucessor = noDel;
        Celula sucessor = noDel;
        Celula atual = noDel.getDir();
        while (atual != null) {
            paiSucessor = sucessor;
            sucessor = atual;
            atual = atual.getEsq();
        }
        if (sucessor != noDel.getDir()) {
            paiSucessor.setEsq(sucessor.getDir());
            sucessor.setDir(noDel.getDir());
        }
        return sucessor;
    }

    public boolean delete(char key) {
        Celula atual = raiz;
        Celula pai = raiz;
        boolean eFilhoDaEsq = true;

        while (atual.getLetra() != key) {
            pai = atual;
            if (key < atual.getLetra()) {
                eFilhoDaEsq = true;
                atual = atual.getEsq();
            } else {
                eFilhoDaEsq = false;
                atual = atual.getDir();
            }
            if (atual == null) {
                return false;
            }
        }
        if (atual.getEsq() == null && atual.getDir() == null) {
            if (atual == raiz) {
                raiz = null;
            } else if (eFilhoDaEsq) {
                pai.setEsq(null);
            } else {
                pai.setDir(null);
            }

        } else {//se não há filho à direita, substituir pela subárvore à esquerda
            if (atual.getDir() == null) {
                if (atual == raiz) {
                    raiz = atual.getEsq();
                } else if (eFilhoDaEsq) {
                    pai.setEsq(atual.getEsq());
                } else {
                    pai.setDir(atual.getEsq());
                }
            } else {//se não há filha à esquerda, substituir pela subárvore à direita
                if (atual.getEsq() == null) {
                    if (atual == raiz) {
                        raiz = atual.getDir();
                    } else if (eFilhoDaEsq) {
                        pai.setEsq(atual.getDir());
                    } else {
                        pai.setDir(atual.getDir());
                    }
                } else {//Possui dois filhos
                    Celula sucessor = getSucessor(atual);
                    if (atual == raiz) {
                        raiz = sucessor;
                    } else if (eFilhoDaEsq) {
                        pai.setEsq(sucessor);
                    } else {
                        pai.setDir(sucessor);
                    }
                    sucessor.setEsq(atual.getEsq());
                }
            }
        }
        return true;
    }
}
