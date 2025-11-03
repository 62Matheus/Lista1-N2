public class Ex10Aluno {

    private String matricula;
    private String nome;

    public Ex10Aluno(String matricula, String nome){
        this.matricula = matricula;
        this.nome = nome;
    }

    public String getMatricula() {
        return matricula;
    }

    public String getNome() {
        return nome;
    }

    @Override
    public String toString(){
        return String.format("matrícula: %s | Nome: %s",  matricula, nome);

    }
}
