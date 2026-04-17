package aula06;

import java.util.Scanner;

public class Main {
    static void main() {
        Pessoa p1 = new Pessoa();
        p1.printar();

        Calculadora c1 = new Calculadora();
        Scanner ler = new Scanner(System.in);
        int numeroTeste = ler.nextInt();
        c1.DobraNumero(numeroTeste);

        Aluno a1 = new Aluno();
        a1.nome = "João";
        a1.idade = 15;
        a1.exibirInformacoes();
    }
}
