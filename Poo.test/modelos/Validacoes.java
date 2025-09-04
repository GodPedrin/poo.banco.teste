package modelos;

// Classe utilitária para centralizar validações do sistema
public class Validacoes {

    // Verifica se o valor informado é positivo
    public static void validarValorPositivo(double valor) {
        if (valor <= 0) {
            throw new IllegalArgumentException("O valor deve ser positivo!");
        }
    }
}
