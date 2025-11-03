public class Ex7Pessoa {

    private String nome;
    private String cpf;
    private Ex7Endereco endereco;

    public Ex7Pessoa(String nome, String cpf, Ex7Endereco endereco){
        if(cpf == null || cpf.isEmpty()){
            throw new IllegalArgumentException("CPF não pode ser vazio!");

        }
        this.nome = nome;
        this.cpf = cpf;
        this.endereco = endereco;
    }

    public String getNome() {
        return nome;
    }

    public String getCpf() {
        return cpf;
    }

    public Ex7Endereco getEndereco() {
        return endereco;
    }

    public void trocarEndereco(Ex7Endereco novoEndereco){
        this.endereco = novoEndereco;
    }

    @Override
    public String toString(){
        return String.format("Nome: %s | CPF: %s | Endereço: %s", nome, cpf, endereco);
    }
}
