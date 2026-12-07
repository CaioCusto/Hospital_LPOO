public class GeradorRelatorios {

    public static String gerarRelatorioAtendimento(Atendimento atendimento) {
        if (atendimento == null) {
            return "Atendimento inválido.";
        }

        StringBuilder sb = new StringBuilder();
        sb.append("=== RELATÓRIO DE ATENDIMENTO ===\n");
        sb.append("Paciente: ").append(atendimento.getPaciente().getNome()).append("\n");
        sb.append("Nível de Urgência: ").append(atendimento.getTriagem().getNivelUrgencia()).append("\n");
        sb.append("Status: ").append(atendimento.getStatus()).append("\n");
        sb.append("Médico Responsável: ")
          .append(atendimento.getMedico() != null ? atendimento.getMedico().getNome() : "Não atribuído")
          .append("\n");
        sb.append("Horário de Entrada: ").append(atendimento.getDataEntrada()).append("\n");

        return sb.toString();
    }
}