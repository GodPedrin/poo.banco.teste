package modelos;

// Conta poupança é um tipo de conta que rende juros sobre o saldo
public class ContaPoupanca extends Conta {
    private static final double JUROS = 0.02; // taxa de juros de 2%

    // Construtor: usa o construtor da classe mãe (Conta)
    public ContaPoupanca(int numero, String titular, double saldoInicial) {
        super(numero, titular, saldoInicial);
    }

    // Aplica as regras da conta poupança: adiciona juros ao saldo
    @Override
    public void aplicarRegras() {
        saldo += saldo * JUROS;
    }
}
