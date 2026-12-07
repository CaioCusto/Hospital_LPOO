public class HospitalControlador {
    private FilaDePrioridade fila;
    private static final String CHAVE_AUTORIZACAO = "2259";

    public HospitalControlador() {
        this.fila = new FilaDePrioridade();
    }

    public void darEntradaPaciente(Atendimento atendimento) {
        fila.enfileirar(atendimento);
    }

    public Atendimento chamarProximoPaciente(
            Medico medico,
            String chaveAcesso) throws AcessoNegadoException {

        if (!CHAVE_AUTORIZACAO.equals(chaveAcesso)) {
            throw new AcessoNegadoException(
                    "Acesso negado: Chave de autorização inválida.");
        }

        if (fila.espiar() == null) {
            throw new FilaVaziaException(
                    "Não há pacientes aguardando na fila de prioridade.");
        }

        Atendimento proximo = fila.desenfileirar();

        proximo.setStatus(StatusAtendimento.EM_ATENDIMENTO);
        proximo.setMedico(medico);

        String relatorio = GeradorRelatorios.gerarRelatorioAtendimento(proximo);

        GeradorArquivos.salvarEmArquivo(
                "historico_atendimentos.txt",
                relatorio);

        return proximo;
    }

    public FilaDePrioridade getFila() {
        return fila;
    }
}