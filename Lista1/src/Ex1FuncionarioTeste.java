import java.util.Scanner;

public class Ex1FuncionarioTeste {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        Ex1Funcionario f = new Ex1Funcionario();

        double venda, salario;

        System.out.println("Informe o nome do funcionário: ");
        f.nome = entrada.nextLine();

        System.out.println("Informe o valor da venda bruta: ");
        venda = entrada.nextDouble();

        salario = f.calculaSalario(venda);

        System.out.printf("\nFuncionário: %s\nSalário calculado: R$ %.2f\n", f.nome, salario);
    }
}