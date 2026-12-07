import java.time.LocalDateTime;

public class Atendimento {
    private Paciente paciente;
    private Triagem triagem;
    private Medico medico;
    private StatusAtendimento status;
    private LocalDateTime dataEntrada;

    public Atendimento(Paciente paciente, Triagem triagem) {
        this.paciente = paciente;
        this.triagem = triagem;
        status = StatusAtendimento.EM_ESPERA;
        dataEntrada = LocalDateTime.now();
        medico = null;
    }

    public Paciente getPaciente() {
        return paciente;
    }

    public void setPaciente(Paciente paciente) {
        this.paciente = paciente;
    }

    public Triagem getTriagem() {
        return triagem;
    }

    public void setTriagem(Triagem triagem) {
        this.triagem = triagem;
    }

    public Medico getMedico() {
        return medico;
    }

    public void setMedico(Medico medico) {
        this.medico = medico;
    }

    public StatusAtendimento getStatus() {
        return status;
    }

    public void setStatus(StatusAtendimento status) {
        this.status = status;
    }

    public LocalDateTime getDataEntrada() {
        return dataEntrada;
    }

    @Override
    public String toString() {

        return "Paciente: "
                + paciente.getNome()
                + " | Prioridade: "
                + triagem.getNivelUrgencia()
                + " | Cor: "
                + triagem.getNivelUrgencia().getCor()
                + " | Status: "
                + status;
    }
}