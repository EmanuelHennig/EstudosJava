package aula08;

public class ContaPoupanca extends Conta {

    private double taxaDeJuros;

    public void calcularJuros() {
        double juros = this.saldo * taxaDeJuros;
        System.out.println("Juros atual: " +juros);
    }

    @Override
    public void sacar(double valor) {
        double taxaSaque = 0.01;
        super.sacar(valor + taxaSaque);
    }

    public double getTaxaDeJuros() {
        return taxaDeJuros;
    }

    public void setTaxaDeJuros(double taxaDeJuros) {
        this.taxaDeJuros = taxaDeJuros;
    }
}
