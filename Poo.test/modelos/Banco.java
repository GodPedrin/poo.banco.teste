package modelos;

import java.util.ArrayList;
import java.util.List;

// Classe que representa um banco, responsável por gerenciar várias contas
public class Banco {
    private List<Conta> contas; // Lista de contas do banco

    public Banco() {
        this.contas = new ArrayList<>();
    }

    // Adiciona uma nova conta ao banco
    public void adicionarConta(Conta conta) {
        contas.add(conta);
    }

    // Busca uma conta pelo número
    public Conta buscarConta(int numero) {
        return contas.stream()
                .filter(c -> c.getNumero() == numero) // procura pela conta com mesmo número
                .findFirst()
                .orElse(null); // retorna null se não encontrar
    }

    // Aplica as regras de todas as contas (ex: juros da poupança, taxa da corrente)
    public void aplicarRegrasTodasContas() {
        for (Conta conta : contas) {
            conta.aplicarRegras();
        }
    }

    // Lista todas as contas cadastradas no banco
    public void listarContas() {
        contas.forEach(System.out::println);
    }
}
