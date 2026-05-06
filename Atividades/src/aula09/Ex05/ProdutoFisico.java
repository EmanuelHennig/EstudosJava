package aula09.Ex05;

public class ProdutoFisico implements Calculavel {
    @Override
    public double calcularPrecoFinal(double preco) {
        double taxa = 0.5;
        return preco * taxa;
    }
}
