import java.util.ArrayList;
import java.util.Comparator;
import java.util.Scanner;
public class Ex6PrincipalFuncionario {
    public static void main(String[] args) {

        ArrayList<Ex6Funcionario> funcionarios = new ArrayList<>();
        Scanner entrada = new Scanner(System.in);

        funcionarios.add(new Ex6Funcionario("1", "Ricardo", 1628));
        funcionarios.add(new Ex6Funcionario("2", "Sophia", 3500));
        funcionarios.add(new Ex6Funcionario("3", "Matheus", 6000));
        funcionarios.add(new Ex6Funcionario("4", "Paulo", 4500));
        funcionarios.add(new Ex6Funcionario("5", "Wilton", 7000));
        funcionarios.add(new Ex6Funcionario("6", "Wesley", 4500));

        funcionarios.get(0).aplicarBonus(300);
        funcionarios.get(3).reajustar(10);
        funcionarios.get(5).reajustar(-5);

        System.out.println("\n--- Lista de Funcionários ---");
        for (Ex6Funcionario f : funcionarios) {
            System.out.println(f);
        }

        System.out.print("\nDigite o ID do funcionário para buscar: ");
        String idBusca = entrada.nextLine();

        Ex6Funcionario encontrado = null;
        for (Ex6Funcionario f : funcionarios) {
            if (f.getId().equals(idBusca)) {
                encontrado = f;
                break;
            }
        }

        if (encontrado != null) {
            System.out.println("Funcionário encontrado: " + encontrado);
        } else {
            System.out.println("Funcionário não encontrado!");
        }

        System.out.print("\nDigite o salário mínimo: ");
        double min = entrada.nextDouble();

        System.out.print("Digite o salário máximo: ");
        double max = entrada.nextDouble();

        System.out.println("\n--- Funcionários na Faixa ---");
        for (Ex6Funcionario f : funcionarios) {
            if (f.getSalario() >= min && f.getSalario() <= max) {
                System.out.println(f);
            }
        }

        System.out.println("\n--- Top 3 Maiores Salários ---");
        funcionarios.sort(Comparator.comparingDouble(Ex6Funcionario::getSalario).reversed());
        for (int i = 0; i < 3 && i < funcionarios.size(); i++) {
            System.out.println((i + 1) + " " + funcionarios.get(i));
        }

        entrada.close();
    }
}
