import java.util.ArrayList;
import java.util.Comparator;
import java.util.Scanner;
public class Ex9PrincipalCliente {
    public static void main(String[] args){

        ArrayList<Ex9Cliente> clientes = new ArrayList<>();
        Scanner entrada = new Scanner(System.in);

        clientes.add(new Ex9Cliente("Paulo", "111.111.111-11", new Ex9CartaoCredito(3000)));
        clientes.add(new Ex9Cliente("Ana", "222.222.222-22", new Ex9CartaoCredito(5000)));
        clientes.add(new Ex9Cliente("Ricardo", "333.333.333-33", new Ex9CartaoCredito(2000)));
        clientes.add(new Ex9Cliente("Breno", "444.444.444-44", new Ex9CartaoCredito(8000)));

        clientes.get(0).getCartao().comprar(500);
        clientes.get(1).getCartao().comprar(4800);
        clientes.get(2).getCartao().comprar(2500);
        clientes.get(3).getCartao().comprar(3000);

        clientes.get(1).getCartao().pagar(1000);
        clientes.get(3).getCartao().pagar(2000);

        System.out.println("\n---Situação Atual dos Clientes---");
        for(Ex9Cliente c : clientes){
            System.out.println(c);
        }

        System.out.println("\nDigite o valor de X para filtar(disponível < X): ");
        double x = entrada.nextDouble();

        System.out.println("\n---Clientes com valor disponível menor que R$ " + x + "---");
        for(Ex9Cliente c : clientes){
            if(c.getCartao().getDisponivel() < x){
                System.out.println(c);
            }
        }

        Ex9Cliente maiorFatura = clientes.stream().max(Comparator.comparingDouble(c -> c.getCartao().getFatura())).orElse(null);

        if(maiorFatura != null);{
            System.out.println("\nCliente com maior fatura: ");
            System.out.println(maiorFatura);
        }

        entrada.close();
    }
}