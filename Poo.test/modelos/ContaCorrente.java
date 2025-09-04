package modelos;

// Conta corrente é um tipo de conta que tem taxa de manutenção
public class ContaCorrente extends Conta {
    private static final double TAXA = 5.0; // taxa fixa cobrada periodicamente

    // Construtor: usa o construtor da classe mãe (Conta)
    public ContaCorrente(int numero, String titular, double saldoInicial) {
        super(numero, titular, saldoInicial);
    }

    // Aplica as regras da conta corrente: desconta a taxa
    @Override
    public void aplicarRegras() {
        if (saldo >= TAXA) {
            saldo -= TAXA;
        }
    }
}
