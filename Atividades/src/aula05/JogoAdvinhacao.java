package aula05;

import java.util.Random;
import java.util.Scanner;

public class JogoAdvinhacao {
    public static void main(String[] args) {
       int resposta = new Random().nextInt(100);

       Scanner leitor = new Scanner(System.in);

       System.out.println("Tente acertar o número de 0 a 100, vc tem 5 tentativas!");

       for (int i = 1; i <= 5; i++) {
           System.out.printf("""
                   ------------------------------
                   Tentativa %d:
                   """, i);
           int tentativa = leitor.nextInt();
           if (tentativa == resposta) {
               System.out.println("Parabéns vc acertou o número!");
               break;
           } else if (tentativa < resposta) {
               System.out.println("Você errou, o número é maior que o escolhido");
           } else {
               System.out.println("Você errou, o número é menor que o escolhido");
           }
           if (i == 5 && tentativa != resposta){
               System.out.println("A resposta correta era: " + resposta);
           }
       }

    }
}
