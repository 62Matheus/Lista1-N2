public class Ex5ContaBancario {

    private String numero;
    private String titular;
    private double saldo;

    public Ex5ContaBancario(String numero, String titular, double saldoInicial) {
        this.numero = numero;
        this.titular = titular;

        if (saldoInicial < 0) {
           // throw new IllegalArgumentException("Saldo inicial não pode ser negativo.");
        }
        this.saldo = saldoInicial;
    }

    public void depositar(double valor) {
        if (valor <= 0) {
           // System.out.println("Depósito inválido! O valor deve ser maior que zero.");

        } else {
            saldo += valor;
           // System.out.printf("Depósito de R$ %.2f realizado com sucesso para %s.%n", valor, titular);
        }
    }

    public void sacar(double valor) {
        if (valor <= 0) {
          //  System.out.println("Saque inválido! O valor deve ser maior que zero.");

        } else if (valor > saldo) {
           // System.out.printf("Saldo insuficiente para saque de R$ %.2f na conta de %s.%n", valor, titular);

        } else {
            saldo -= valor;
            //System.out.printf("Saque de R$ %.2f realizado com sucesso para %s.%n", valor, titular);
        }
    }

    public String exibirSaldo() {
        return String.format("Conta: %s | Titular: %s | Saldo: R$ %.2f", numero, titular, saldo);

    }

    public String getNumero() {
        return numero;
    }

    public String getTitular() {
        return titular;
    }

    public double getSaldo() {
        return saldo;
    }
}
