import java.util.ArrayList;
import java.util.Scanner;
public class Ex7PrincipalPessoa {
    public static void main(String[] args){

        ArrayList<Ex7Pessoa> pessoas = new ArrayList<>();
        Scanner entrada = new Scanner(System.in);

        Ex7Endereco e1 = new Ex7Endereco("Rua das flores", "Fortaleza", "CE");
        Ex7Endereco e2 = new Ex7Endereco("Av. Brasil", "São Paulo", "SP");
        Ex7Endereco e3 = new Ex7Endereco("Rua Azul", "Rio de Janeiro", "RJ");
        Ex7Endereco e4 = new Ex7Endereco("Rua da Alegria", "Fortaleza", "CE");
        Ex7Endereco e5 = new Ex7Endereco("Praça Central", "Curitiba", "PR");

        pessoas. add(new Ex7Pessoa("Ricardo", "111.111.111-11", e1));
        pessoas.add(new Ex7Pessoa("Sophia", "222.222.222-22", e2));
        pessoas.add(new Ex7Pessoa("Matheus", "333.333.333-33", e3));
        pessoas.add(new Ex7Pessoa("Ana", "444.444.444-44", e4));
        pessoas.add(new Ex7Pessoa("Wesley", "555.555.555-55", e5));

        System.out.println("\n---Lista de Pessoas---");
        for(Ex7Pessoa p : pessoas){
            System.out.println(p);
        }

        System.out.println("\nDigite a cidade para buscar: ");
        String cidadeBusca = entrada.nextLine();

        System.out.println("\n---Pessoas da cidade de " + cidadeBusca + "---");
        for(Ex7Pessoa p : pessoas){
            if (p.getEndereco().getCidade().equalsIgnoreCase(cidadeBusca)){
                System.out.println(p);
            }
        }

        System.out.println("\nDigite a UF para buscar: ");
        String ufBusca = entrada.nextLine();

        System.out.println("\n---Pessoas do estado " + ufBusca.toUpperCase() + "---");
        for(Ex7Pessoa p : pessoas){
            if(p.getEndereco().getUf().equalsIgnoreCase(ufBusca)){
             System.out.println(p);
            }
        }

        System.out.println("\nDigite o CPF da pessoa para trocar o endereço: ");
        String cpfBusca = entrada.nextLine();

        Ex7Pessoa pessoaTroca = null;
        for(Ex7Pessoa p : pessoas){
            if(p.getCpf().equals(cpfBusca)){
                pessoaTroca = p;
                break;
            }
        }

        if(pessoaTroca != null){
            System.out.println("Pessoa encontrada: " + pessoaTroca.getNome());

            System.out.println("Digite a nova rua: ");
            String novaRua = entrada.nextLine();

            System.out.println("Digite a nova cidade: ");
            String novaCidade = entrada.nextLine();

            System.out.println("Digite a nova UF");
            String novaUf = entrada.nextLine();

            Ex7Endereco novoEnd = new Ex7Endereco(novaRua, novaCidade, novaUf);
            pessoaTroca.trocarEndereco(novoEnd);

            System.out.println("\n Endereço atualizado com sucesso!");
            System.out.println("Novo cadastro: " + pessoaTroca);

        }else{
            System.out.println("Pessoa não encontrado! ");
        }

        entrada.close();
    }
}