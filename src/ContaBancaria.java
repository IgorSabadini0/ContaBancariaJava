public class ContaBancaria {
    private String titular;

    private double saldo;

    public ContaBancaria(String nomeInicial) { // Construtor Conta Bancária
        titular = nomeInicial;
        saldo = 0.0; // Saldo inicia em 0,00
    }

    public double getSaldo() {
        return saldo;
    }

    public void depositar(double valor) {
        saldo += valor;
    }

    public void sacar(double valor) {
        if (saldo < valor) {
            System.out.println("Saldo insuficiente para realizar o saque!");
            return;
        }
        saldo -= valor;
    }
}