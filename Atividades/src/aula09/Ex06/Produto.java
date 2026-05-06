package aula09.Ex06;

public class Produto implements Vendavel {
    @Override
    public double calcularPrecoFinal(double preco, int quantidade, double desconto) {
        return (preco * quantidade) - (desconto * quantidade);
    }
}
