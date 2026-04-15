package ScreenMatch_Teste;

import java.util.Scanner;

public class While {
    static void main(String[] args) {
        Scanner leitura = new Scanner(System.in);
        double media = 0;
        double nota = 0;
        int totalDeNotas = 0;

        while (nota != -1) {
            System.out.println("Diga sua avaliação para o filme ou -1 para encerrar");
            nota = leitura.nextDouble();

            if (nota != -1) {
                media += nota;
                totalDeNotas++;
            }
        }

        System.out.println(String.format("A média de avaliação para esse filme é: %.2f", media / totalDeNotas));
    }
}
