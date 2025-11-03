public class Ex14Aula {
    private String tema;
    private int duracaoMin;

    public Ex14Aula(String tema, int duracaoMin) {

        if (tema == null || tema.trim().isEmpty()) {
            throw new IllegalArgumentException("O tema da Aula não pode ser vazio.");
        }
        if (duracaoMin <= 0) {
            throw new IllegalArgumentException("A duração da Aula deve ser maior que 0 minutos.");
        }
        this.tema = tema;
        this.duracaoMin = duracaoMin;
    }

    public String getTema() { return tema; }
    public int getDuracaoMin() { return duracaoMin; }

    @Override
    public String toString() {
        return "  - Aula: " + tema + " (" + duracaoMin + " min)";
    }
}