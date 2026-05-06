package aula08.Ex03;

public class ContaCorrente extends ContaBancaria{
    public void cobrarTarifaMensal(){
        double tarifa = 0.05;
        this.saldo =- tarifa;
    }
}
