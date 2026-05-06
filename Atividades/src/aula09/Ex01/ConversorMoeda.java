package aula09.Ex01;

public class ConversorMoeda implements  ConversaoFinanceira {

    @Override
    public double converterDolarParaReal(double dolar) {
        return dolar * 5.15;
    }
}
