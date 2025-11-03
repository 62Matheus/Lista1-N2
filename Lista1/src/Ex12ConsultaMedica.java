import java.time.LocalDateTime;
class ConsultaMedica {

    private EX12Paciente paciente;
    private LocalDateTime dataHora;
    private String especialidade;

    public ConsultaMedica(EX12Paciente paciente, LocalDateTime dataHora, String especialidade) {

        if (paciente == null) {
            throw new IllegalArgumentException("Paciente não pode ser nulo.");
        }

        if (especialidade == null || especialidade.trim().isEmpty()) {
            throw new IllegalArgumentException("Especialidade não pode ser vazia.");
        }

        if (dataHora.isBefore(LocalDateTime.now())) {
            throw new IllegalArgumentException("A data/hora deve ser presente ou futura.");
        }

        this.paciente = paciente;
        this.dataHora = dataHora;
        this.especialidade = especialidade.trim();
    }

    public EX12Paciente getPaciente() {
        return paciente;
    }

    public LocalDateTime getDataHora() {
        return dataHora;
    }

    public String getEspecialidade() {
        return especialidade;
    }

    @Override
    public String toString() {
        return "Consulta{paciente=" + paciente.getNome() +
                ", dataHora=" + dataHora +
                ", especialidade='" + especialidade + "'}";
    }
}
