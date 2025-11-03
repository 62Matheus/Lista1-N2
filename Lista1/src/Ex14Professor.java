public class Ex14Professor {
    private String id;
    private String nome;

    public Ex14Professor(String id, String nome) {

        if (id == null || id.trim().isEmpty() || nome == null || nome.trim().isEmpty()) {
            throw new IllegalArgumentException("ID e nome do Professor não podem ser vazios.");
        }
        this.id = id;
        this.nome = nome;
    }

    public String getId() { return id; }
    public String getNome() { return nome; }

    @Override
    public String toString() {
        return "Professor [ID: " + id + ", Nome: " + nome + "]";
    }
}