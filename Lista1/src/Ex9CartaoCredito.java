public class Ex9CartaoCredito {

    private double limite;
    private double fatura;

    public Ex9CartaoCredito(double limite){
        if(limite <= 0){
            throw new IllegalArgumentException("O limite deve ser maior que 0!");
        }
        this.limite = limite;
        this.fatura = 0.0;
    }

    public double getLimite(){
        return limite;
    }

    public double getFatura() {
        return fatura;
    }

    public double getDisponivel(){
        return  limite - fatura;
    }

    public boolean comprar(double valor){
        if(valor <= 0) {
            System.out.println("Valor da compra deve sermaior que 0!");
           return false;
        }
        if(fatura + valor > limite){
            //System.out.println("Compra negada! Limite insuficiente.");
            return false;
        }

        fatura += valor;
        //System.out.println("Compra de R$ " + valor + " realizada com sucesso!");
        return true;
    }

    public boolean pagar(double valor){
        if (valor <= 0){
            System.out.println("Pagamento inválido! Valor deve ser positivo.");
            return false;
        }
        if(valor > fatura){
            fatura = 0;
            System.out.println("Pagamento total da fatura realizado!");

        }else{
            fatura -= valor;
            //System.out.println("Pagamento de R$ " + valor + " efetuado com sucesso!");
        }
        return true;
    }

    @Override
    public String toString(){
        return  String.format("Limite: R$ %.2f | Fatura: R$ %.2f | Disponível: R$ %.2f", limite, fatura, getDisponivel());
    }
}