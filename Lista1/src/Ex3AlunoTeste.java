import java.util.Scanner;
public class Ex3AlunoTeste {
    public static void main(String[] args){
        Scanner entrada = new Scanner(System.in);

        int matricula;
        String nome;
        double n1, n2, nTrabalho;

        System.out.println("Informe a matrícula do aluno: ");
        matricula = entrada.nextInt();

        entrada.nextLine();

        System.out.println("Informe o nome do aluno: ");
        nome = entrada.nextLine();

        System.out.println("Informe a nota N1: ");
        n1 = entrada.nextDouble();

        System.out.println("Informe a nota N2: ");
        n2 = entrada.nextDouble();

        System.out.println("Informe a nota do trabalho: ");
        nTrabalho = entrada.nextDouble();

        Ex3Aluno aluno = new Ex3Aluno(matricula, nome, n1, n2, nTrabalho);


        System.out.println("\nAluno: " +  aluno.nome + " (Matrícula: " + aluno.matricula + ")\n");
        System.out.printf("Média Atual: %.2f\n", aluno.media());

        if (aluno.media() < 6.0) {
            System.out.printf("Precisa tirar pelo menos %.2f no exame final para passar com média 5.0.\n", aluno.nNecessariaFinal());


        } else {
            System.out.println("Aluno aprovado!");
        }
    }
}




