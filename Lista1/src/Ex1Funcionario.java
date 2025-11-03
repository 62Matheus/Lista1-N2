public class Ex1Funcionario {
    String nome;

    public double calculaSalario(double vendaBruta) {
        double salario;

        if (vendaBruta > 8000.00) {
            salario = 382.33 + (vendaBruta * 0.08675);
        } else {
            salario = 177.12 + (vendaBruta * 0.0387);
        }

        return salario;
    }
}