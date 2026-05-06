package aula09.Ex05;

public class Livro implements  Calculavel {
    @Override
    public double calcularPrecoFinal(double preco) {
        double taxa = 0.1;
        double promocao = 1;
        return (preco * taxa) - promocao;
    }
}
