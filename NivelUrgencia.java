public enum NivelUrgencia {
    EMERGENCIA("Vermelho", 5),
    MUITO_URGENTE("Laranja", 4),
    URGENTE("Amarelo", 3),
    POUCO_URGENTE("Verde", 2),
    NAO_URGENTE("Azul", 1);

    private final String cor;
    private final int peso;

    private NivelUrgencia(String cor, int peso){
        this.cor = cor;
        this.peso = peso;
    }

    public String getCor() {
        return cor;
    }
    public int getPeso() {
        return peso;
    }
}
