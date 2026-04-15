package aula05;

import java.sql.SQLOutput;
import java.util.Scanner;

public class Exercicios3 {
    static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        /* Exercício 1
        System.out.println("Digite um número: ");
        int numero = input.nextInt();
        if (numero < 0) {
            System.out.println("Número negativo");
        } else {
            System.out.println("Número positivo");
        }
        */

        /* Exercício 2
        System.out.println("Digite dois números inteiros:");
        int n1 = input.nextInt();
        int n2 = input.nextInt();
        if (n1 == n2){
            System.out.println("Números iguais!");
        } else {
            System.out.println("Números diferentes!");
            if (n1 > n2){
                System.out.println("Primeiro número é maior que o segundo");
            } else {
                System.out.println("Primeiro número é menor que o segundo");
            }
        }
        */

        /* Exercício 3
        System.out.println("""
                ------- Menu -------
                Digite 1 para calcular a área do quadrado
                Digite 2 para calcular a área do círculo
                """);
        int opcao = input.nextInt();
        switch (opcao) {
            case 1:
                System.out.println("Digite a dimensão do quadrado:");
                double dq =  input.nextDouble();
                double aq = dq * dq;
                System.out.println("Área do quadrado: " + aq);
                break;

            case 2:
                System.out.println("Digite a dimensão do círculo:");
                System.out.println("Raio - ");
                double raio  = input.nextDouble();
                double ac = 3.14 * (raio * raio);
                System.out.println("Área do círculo: " + ac);
                break;
        }
        */

        /* Exercício 4
        System.out.println("Digite um número e descubra sua tabuada do 1 ao 10");
        double numero = input.nextDouble();
        double base = numero;
        for (int i = 1; i <= 10; i++) {
            System.out.println(numero);
            numero += base;
        }
        */

        /* Exercício 5
        System.out.println("Digite um número inteiro");
        int numero = input.nextInt();
        if (numero % 2 == 0) {
            System.out.println("Número par");
        } else {
            System.out.println("Número ímpar");
        }
        */

        System.out.println("Digite um número para calcular seu fatorial");
        int numero = input.nextInt();
        int fatorial = 1;
        for (int i = 1; i <= numero; i++) {
            fatorial *= i;
        }
        System.out.println("Fatorial de " + numero + " = " + fatorial);
    }
}
