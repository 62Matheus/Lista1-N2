public class Ex13Fornecedor {

    private String id;
    private String nome;
    private String email;

    public Ex13Fornecedor(String id, String nome, String email) {

        this.id = id;
        this.nome = nome;
        this.email = email;
    }

    public String getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    @Override
    public String toString() {
        return "Fornecedor [ID: " + id + ", Nome: " + nome + ", Email: " + email + "]";
    }
}