public class Celula {

    private char letra;
    private ListaEncadeadaString listaNomes;
    private Celula esq;
    private Celula dir;

    public Celula(char letra) {
        this.letra = letra;
        this.esq = null;
        this.dir = null;
        this.listaNomes = new ListaEncadeadaString();
    }

    /**
     * @return the nome
     */
    public char getLetra() {
        return letra;
    }

    /**
     * @param nome the nome to set
     */
    public void setLetra(char letra) {
        this.letra = letra;
    }

    /**
     * @return the esq
     */
    public Celula getEsq() {
        return esq;
    }

    /**
     * @param esq the esq to set
     */
    public void setEsq(Celula esq) {
        this.esq = esq;
    }

    /**
     * @return the dir
     */
    public Celula getDir() {
        return dir;
    }

    /**
     * @param dir the dir to set
     */
    public void setDir(Celula dir) {
        this.dir = dir;
    }
    
    public ListaEncadeadaString getListaNomes(){
        return listaNomes;
    }
    
}