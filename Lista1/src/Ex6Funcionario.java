public class Ex6Funcionario {

    private String id;
    private String nome;
    private double salario;


    public Ex6Funcionario(String id, String nome, double salario){
        this.id = id;
        this.nome = nome;
        this.salario = Math.max(salario, 0);
    }

    public String getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    public double getSalario() {
        return salario;
    }

    public boolean aplicarBonus(double valor){
        if(valor >= 0){
            salario += valor;
            return true;

        }else {
            System.out.println("Bônus inválido! Deve ser maior ou igual a 0.");
            return false;
        }
    }

    public boolean reajustar(double percent){
        double novoSalario = salario + (salario *percent/100);

        if(novoSalario >= 0){
            salario = novoSalario;
            return true;

        }else{
            System.out.println("Reajuste inválido! Não existe salário negativo.");
            return false;
        }
    }

    @Override
    public String toString(){
        return String.format("ID: %s | Nome: %s | Salário: R$ %.2f", id, nome, salario);
    }
}
