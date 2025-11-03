import java.util.ArrayList;
import java.util.Scanner;
public class ex10PrincipalTurma {
    public static void main(String[] args){
        Scanner entrada = new Scanner(System.in);

        Ex10Turma turma = new Ex10Turma("5º Ano");

        turma.adicionarAluno(new Ex10Aluno("001", "Paulo"));
        turma.adicionarAluno(new Ex10Aluno("002", "Matheus"));
        turma.adicionarAluno(new Ex10Aluno("003", "Gabriel"));
        turma.adicionarAluno(new Ex10Aluno("004", "Leonardo"));
        turma.adicionarAluno(new Ex10Aluno("005", "Sophia"));

        turma.listarAlunos();

        System.out.println("\nDigite a matrícula para buscar: ");
        String matBusca = entrada.nextLine();

        Ex10Aluno encontrado = turma.buscarPorMatricula((matBusca));
        if(encontrado != null){
            System.out.println("Aluno encontrado: " + encontrado);

        }else{
            System.out.println("Aluno não encontrado!");

        }

        System.out.println("\nDigite parte do nome para buscar: ");
        String parteNome = entrada.nextLine();

        ArrayList<Ex10Aluno> encontrados = turma.buscarPorNome(parteNome);

        System.out.println("\n---Resultado da busca---");
        if(encontrados.isEmpty()){
            System.out.println("Nenhum aluno encontrado com esse nome.");

        }else{
            for(Ex10Aluno a : encontrados){
                System.out.println(a);
            }
        }

        System.out.println("\nDigite a matrícula do aluno a remover: ");
        String matRemove = entrada.nextLine();

        turma.removerPorMatricula(matRemove);

        turma.listarAlunos();

        entrada.close();
    }
}
