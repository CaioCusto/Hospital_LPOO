public class IndiceArvoreBinaria {

    public static void main(String[] args) {
        ArvoreBinaria indice = new ArvoreBinaria();
        char letras[] = {'N', 'G', 'U', 'D', 'J', 'R', 'X', 'B', 'F', 'H',
            'L', 'P', 'T', 'V', 'Z', 'A', 'C', 'E', 'I', 'K', 'M', 'O', 'Q',
            'S', 'W', 'Y'};
        for (int i = 0; i < letras.length; i++) {
            indice.inserir(letras[i]);
        }

        String[] nomes = {
            "Natalia", "Gabriel", "Ursula", "Diego", "Julia", "Rafaela", "Xavier",
            "Bruno", "Fernanda", "Heitor", "Lucas", "Pedro", "Thiago", "Vinicius",
            "Zilda", "Ana", "Carla", "Eduardo", "Isabela", "Kevin", "Mariana",
            "Olivia", "Quenia", "Sofia", "Wagner", "Yuri", "Arthur", "Beatriz",
            "Carlos", "Daniela", "Elena", "Felipe", "Gustavo", "Helena", "Igor",
            "Joao", "Karina", "Luana", "Matheus", "Nicolas", "Otavio", "Patricia",
            "Quintino", "Rodrigo", "Samuel", "Tatiana", "Uriel", "Vanessa", "Yasmin",
            "Ximena", "Yara", "Zeca"
        };

        for (int i = 0; i < nomes.length; i++) {

            char primeiraLetra = nomes[i].charAt(0);

            Celula celulaEncontrada = indice.buscar(primeiraLetra);

            if (celulaEncontrada != null) {

                celulaEncontrada.getListaNomes().inserirNoComeco(nomes[i]);
            }
        }

        indice.inOrder();
    }

}