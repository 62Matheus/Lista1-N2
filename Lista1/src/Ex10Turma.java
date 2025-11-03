import java.util.ArrayList;
public class Ex10Turma {

    private String nome;
    private ArrayList<Ex10Aluno> alunos;

    public Ex10Turma(String nome) {
        this.nome = nome;
        this.alunos = new ArrayList<>();
    }

    public boolean adicionarAluno(Ex10Aluno aluno) {
        for (Ex10Aluno a : alunos) {
            if (a.getMatricula().equals(aluno.getMatricula())) {
                System.out.println("Matrícula já existente: " + aluno.getMatricula());
                return false;
            }
        }
        alunos.add(aluno);
        System.out.println("Aluno adicionado: " + aluno.getNome());
        return true;
    }

    public Ex10Aluno buscarPorMatricula(String matricula) {
        for (Ex10Aluno a : alunos) {
            if (a.getMatricula().equals(matricula)) {
                return a;
            }
        }
        return null;
    }

    public ArrayList<Ex10Aluno> buscarPorNome(String parteNome) {
        ArrayList<Ex10Aluno> encontrados = new ArrayList<>();
        for (Ex10Aluno a : alunos) {
            if (a.getNome().toLowerCase().contains(parteNome.toLowerCase())) {
                encontrados.add(a);
            }
        }
        return encontrados;
    }

    public boolean removerPorMatricula(String matricula) {
        for (Ex10Aluno a : alunos) {
            if (a.getMatricula().equals(matricula)) {
                alunos.remove(a);
                System.out.println("🗑Aluno removido: " + a.getNome());
                return true;
            }
        }
        System.out.println("Matrícula não encontrada: " + matricula);
        return false;
    }

    public void listarAlunos() {
        System.out.println("\n--- Alunos da Turma " + nome + " ---");
        if (alunos.isEmpty()) {
            System.out.println("Nenhum aluno cadastrado.");
        } else {
            for (Ex10Aluno a : alunos) {
                System.out.println(a);
            }
        }
    }
}
