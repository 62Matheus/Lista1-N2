import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

class Ex12Clinica {
    private List<ConsultaMedica> consultas;

    public Ex12Clinica() {
        this.consultas = new ArrayList<>();
    }

    public boolean agendarConsulta(ConsultaMedica consulta) {
        for (ConsultaMedica c : consultas) {
            boolean mesmoPaciente = c.getPaciente().getNome().equalsIgnoreCase(consulta.getPaciente().getNome());
            boolean mesmoHorario = c.getDataHora().equals(consulta.getDataHora());

            if (mesmoPaciente && mesmoHorario) {
                System.out.println("Erro: O paciente " + c.getPaciente().getNome() + " já possui consulta nesse horário!");
                return false;
            }
        }
        consultas.add(consulta);
        return true;
    }

    public List<ConsultaMedica> buscarPorPaciente(String nomePaciente) {
        List<ConsultaMedica> resultado = new ArrayList<>();
        for (ConsultaMedica c : consultas) {
            if (c.getPaciente().getNome().equalsIgnoreCase(nomePaciente.trim())) {
                resultado.add(c);
            }
        }
        return resultado;
    }

    public List<ConsultaMedica> buscarPorDia(LocalDate dia) {
        List<ConsultaMedica> resultado = new ArrayList<>();
        for (ConsultaMedica c : consultas) {
            if (c.getDataHora().toLocalDate().equals(dia)) {
                resultado.add(c);
            }
        }
        return resultado;
    }

    public boolean cancelarConsulta(String nomePaciente, LocalDateTime dataHora) {

        Optional<ConsultaMedica> encontrada = consultas.stream()
                .filter(c -> c.getPaciente().getNome().equalsIgnoreCase(nomePaciente.trim())
                        && c.getDataHora().equals(dataHora))
                .findFirst();

        if (encontrada.isPresent()) {
            consultas.remove(encontrada.get());
            return true;
        }
        return false;
    }

    public List<ConsultaMedica> listarConsultas() {
        return new ArrayList<>(consultas);
    }
}
