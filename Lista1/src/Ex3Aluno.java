public class Ex3Aluno {

    int matricula;
    String nome;

    double n1, n2, nTrabalho;

    public Ex3Aluno(int matricula, String nome, double n1, double n2, double nTrabalho){

        this.matricula = matricula;
        this.nome = nome;
        this.n1 = n1;
        this.n2 = n2;
        this.nTrabalho = nTrabalho;
    }

    public double media(){
        return (n1 + n2 + nTrabalho) / 3;
    }

    public double nNecessariaFinal(){
        double mediaAtual = media();

        if (mediaAtual >= 6.0){
            return 0.0;

        }else {
            double nFinal = (5.0 * 2) - mediaAtual;
            if(nFinal > 10) {
                return 10.0;

            } else{
                return nFinal;

            }
        }
    }
}
