package aula09.Ex06;

public class Servico implements Vendavel {

    @Override
    public double calcularPrecoFinal(double preco, int quantidade, double desconto) {
        return (preco * quantidade) * desconto;
    }
}
