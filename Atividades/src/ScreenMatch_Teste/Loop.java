package ScreenMatch_Teste;

import java.util.Scanner;

public class Loop {
    static void main(String[] args) {
        Scanner leitura = new Scanner(System.in);
        double media = 0;
        double nota = 0;

        for (int i = 0; i < 3; i++) {
            System.out.println("Diga sua avaliação para o filme");
            nota = leitura.nextDouble();
            media += nota;
        }

        System.out.println(String.format("A média de avaliação para esse filme é: %.2f", media / 3));
    }
}
