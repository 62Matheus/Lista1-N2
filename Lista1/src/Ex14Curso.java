import java.util.ArrayList;
import java.util.List;
import java.util.Comparator;
import java.util.stream.Collectors;
public class Ex14Curso {

    private String codigo;
    private String nome;
    private Ex14Professor professor;
    private List<Ex14Modulo> modulos;

    public Ex14Curso(String codigo, String nome, Ex14Professor professorInicial) {

        if (professorInicial == null) {
            throw new IllegalArgumentException("O Curso deve ter um Professor responsável.");
        }
        this.codigo = codigo;
        this.nome = nome;
        this.professor = professorInicial;
        this.modulos = new ArrayList<>();
    }

    public void definirProfessor(Ex14Professor novoProfessor) {
        if (novoProfessor == null) {
            System.out.println("Erro: Professor não pode ser nulo. Troca cancelada.");
            return;
        }
        this.professor = novoProfessor;
        System.out.println("Professor responsável atualizado para: " + novoProfessor.getNome());
    }

    public void adicionarModulo(Ex14Modulo modulo) {
        if (modulo != null) {
            this.modulos.add(modulo);
            System.out.println("Módulo '" + modulo.getTitulo() + "' adicionado ao curso.");
        }
    }

    public List<Ex14Modulo> buscarModulosPorTituloContendo(String substring) {
        return modulos.stream()
                .filter(m -> m.getTitulo().toLowerCase().contains(substring.toLowerCase()))
                .collect(Collectors.toList());
    }

    public List<Ex14Aula> filtrarAulasPorDuracaoMinima(int duracaoMin) {
        List<Ex14Aula> aulasFiltradas = new ArrayList<>();

        for (Ex14Modulo modulo : modulos) {
            for (Ex14Aula aula : modulo.getAulas()) {

                if (aula.getDuracaoMin() >= duracaoMin) {
                    aulasFiltradas.add(aula);
                }
            }
        }
        return aulasFiltradas;
    }

    public Ex14Aula encontrarAulaMaiorDuracao() {
        return modulos.stream()
                .flatMap(m -> m.getAulas().stream()) // Combina todas as aulas em um único stream
                .max(Comparator.comparingInt(Ex14Aula::getDuracaoMin))
                .orElse(null);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("\n=============================================\n");
        sb.append(" CURSO: ").append(nome).append(" (Código: ").append(codigo).append(")\n");
        sb.append("=============================================\n");
        sb.append(" Professor Responsável: ").append(professor.getNome()).append(" (ID: ").append(professor.getId()).append(")\n");
        sb.append(" Total de Módulos: ").append(modulos.size()).append("\n");
        sb.append("---------------------------------------------\n");

        for (Ex14Modulo modulo : modulos) {
            sb.append(modulo.toString()).append("\n");
            sb.append(modulo.listarAulas());
        }
        sb.append("=============================================\n");
        return sb.toString();
    }
}