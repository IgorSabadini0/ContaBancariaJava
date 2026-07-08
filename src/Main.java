public class Main {
    public static void main(String[] args) {
        ContaBancaria minhaContaBancaria = new ContaBancaria("Igor");

        minhaContaBancaria.depositar(500);

        System.out.println("Saldo após deposito: R$ " + minhaContaBancaria.getSaldo());

        minhaContaBancaria.sacar(600);

        minhaContaBancaria.sacar(200);

        System.out.println("Saldo final: R$ " + minhaContaBancaria.getSaldo());
    }
}