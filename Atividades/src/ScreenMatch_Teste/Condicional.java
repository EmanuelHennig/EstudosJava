package ScreenMatch_Teste;

public class Condicional {
    static void main(String[] args) {
        int ano = 2022;
        boolean incluidoPlano = true;
        double notaFilme = 8.1;
        String tipoPlano = "plus";

        if (ano >= 2022) {
            System.out.println("Lançamento recente");
        } else {
            System.out.println("Filme Retrô");
        }

        if (incluidoPlano || tipoPlano.equals("plus")) {
            System.out.println("Filme liberado");
        } else {
            System.out.println("Deve pagar a locação");
        }
    }
}
