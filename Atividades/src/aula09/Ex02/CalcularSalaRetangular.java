package aula09.Ex02;

public class CalcularSalaRetangular implements CalculoGeometrico{

    @Override
    public double calcularArea(double altura, double largura) {
        return altura * largura;
    }

    @Override
    public double calcularPerimetro(double altura, double largura) {
        return (altura * 2) + (largura * 2);
    }
}
