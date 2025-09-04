package modelos;


// Classe abstrata que representa uma Conta genérica
// Outras contas (corrente, poupança, etc) vão herdar desta classe
public abstract class Conta {
    protected int numero;      // Número da conta
    protected String titular;  // Nome do titular da conta
    protected double saldo;    // Saldo da conta

    // Construtor: toda conta precisa de número, titular e saldo inicial
    public Conta(int numero, String titular, double saldoInicial) {
        this.numero = numero;
        this.titular = titular;
        this.saldo = saldoInicial;
    }

    // Métodos de acesso (getters)
    public int getNumero() {
        return numero;
    }

    public String getTitular() {
        return titular;
    }

    public double getSaldo() {
        return saldo;
    }

    // Método para depósito de dinheiro
    public void depositar(double valor) {
        Validacoes.validarValorPositivo(valor); // garante que valor não é negativo
        saldo += valor;
    }

    // Método para saque de dinheiro
    public void sacar(double valor) {
        Validacoes.validarValorPositivo(valor); // garante que valor não é negativo
        if (saldo >= valor) {
            saldo -= valor;
        } else {
            throw new IllegalArgumentException("Saldo insuficiente!");
        }
    }

    // Método abstrato: cada tipo de conta terá suas próprias regras
    public abstract void aplicarRegras();

    // Representação em texto da conta
    @Override
    public String toString() {
        return "Conta{" +
                "numero=" + numero +
                ", titular='" + titular + '\'' +
                ", saldo=" + saldo +
                '}';
    }
}

