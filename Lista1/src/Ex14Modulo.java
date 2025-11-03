import java.util.ArrayList;
import java.util.List;
public class Ex14Modulo {

    private String titulo;
    private List<Ex14Aula> aulas; // Composição 1:N

    public Ex14Modulo(String titulo) {

        if (titulo == null || titulo.trim().isEmpty()) {
            throw new IllegalArgumentException("O título do Módulo não pode ser vazio.");
        }
        this.titulo = titulo;
        this.aulas = new ArrayList<>();
    }

    public void adicionarAula(Ex14Aula aula) {
        if (aula != null) {
            this.aulas.add(aula);
        }
    }

    public String getTitulo() { return titulo; }
    public List<Ex14Aula> getAulas() { return aulas; }

    public String listarAulas() {
        StringBuilder sb = new StringBuilder();
        if (aulas.isEmpty()) {
            sb.append("      (Nenhuma aula)");
        } else {
            for (Ex14Aula aula : aulas) {
                sb.append("      ").append(aula.toString()).append("\n");
            }
        }
        return sb.toString();
    }

    @Override
    public String toString() {
        return "  Módulo: " + titulo + " (Total de aulas: " + aulas.size() + ")";
    }
}