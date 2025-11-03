import java.util.ArrayList;
import java.util.Scanner;
public class Ex5PrincipalContaBancario {
    public static void main(String[] args) {

        Scanner entrada = new Scanner(System.in);
        ArrayList<Ex5ContaBancario> contas = new ArrayList<>();

     contas.add(new Ex5ContaBancario("001", "Breno", 9500.0));
        contas.add(new Ex5ContaBancario("002", "Matheus", 2700.0));
        contas.add(new Ex5ContaBancario("003", "Henrique", 2800.0));
        contas.add(new Ex5ContaBancario("004", "Paulo", 1500.0));

        contas.get(0).depositar(200);
        contas.get(1).depositar(300);
        contas.get(2).sacar(400);
        contas.get(0).depositar(-50);
        contas.get(3).sacar(2000);

        System.out.println("\n--- Situação das Contas ---");
        for (Ex5ContaBancario c : contas) {
            System.out.println(c.exibirSaldo());
        }

        System.out.print("\nDigite o número da conta que deseja buscar: ");
        String numeroBusca = entrada.nextLine();

        Ex5ContaBancario contaEncontrada = null;
        for (Ex5ContaBancario c : contas) {
            if (c.getNumero().equals(numeroBusca)) {
                contaEncontrada = c;
                break;
            }
        }

        if (contaEncontrada != null) {
            System.out.println("\nConta encontrada!");
            System.out.println(contaEncontrada.exibirSaldo());
        } else {
            System.out.println("\nConta não encontrada!");
        }

        Ex5ContaBancario contaMaiorSaldo = contas.get(0);
        for (Ex5ContaBancario c : contas) {
            if (c.getSaldo() > contaMaiorSaldo.getSaldo()) {
                contaMaiorSaldo = c;
            }
        }

        System.out.printf("%nConta com MAIOR saldo:%nTitular: %s | Saldo: R$ %.2f%n",
                contaMaiorSaldo.getTitular(), contaMaiorSaldo.getSaldo());

        entrada.close();
    }
}
