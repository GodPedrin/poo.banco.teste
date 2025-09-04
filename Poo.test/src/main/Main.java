package main;

// Classe principal (ponto de entrada do programa)
public class Main {
    public static void main(String[] args) {
        // Criando um banco
        Banco banco = new Banco();

        // Criando algumas contas
        Conta c1 = new ContaCorrente(1, "Pedro", 500.0);
        Conta c2 = new ContaPoupanca(2, "Maria", 1000.0);

        // Adicionando as contas ao banco
        banco.adicionarConta(c1);
        banco.adicionarConta(c2);

        // Operações básicas
        c1.depositar(200); // Pedro deposita 200
        c2.sacar(300);     // Maria saca 300

        // Aplicando as regras específicas de cada tipo de conta
        banco.aplicarRegrasTodasContas();

        // Listando todas as contas para verificar saldos
        banco.listarContas();
    }
}
