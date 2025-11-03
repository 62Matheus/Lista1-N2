public class Ex9Cliente {

    private String nome;
    private String cpf;
    private Ex9CartaoCredito cartao;

    public Ex9Cliente(String nome, String cpf, Ex9CartaoCredito cartao){
        this.nome = nome;
        this.cpf = cpf;
        this. cartao = cartao;
    }

    public String getNome(){
        return nome;
    }

    public String getCpf(){
        return cpf;
    }

    public Ex9CartaoCredito getCartao(){
        return cartao;
    }

    @Override
    public String toString(){
        return String.format("Cliente: %s | CPF: %s | %s", nome, cpf, cartao);
    }
}
