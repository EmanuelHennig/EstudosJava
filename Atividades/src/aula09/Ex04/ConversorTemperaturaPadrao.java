package aula09.Ex04;

public class ConversorTemperaturaPadrao implements ConversorTemperatura {

    @Override
    public double CParaF(double Celsius) {
        return (Celsius * 9 / 5) + 32;
    }

    @Override
    public double FParaC(double Fahrenheit) {
        return (Fahrenheit - 32) * 5 / 9;
    }
}
