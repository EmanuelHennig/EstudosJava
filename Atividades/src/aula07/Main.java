package aula07;

import java.util.Scanner;

public class Main {
    static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        Aluno aluno1 = new Aluno();

        aluno1.setNome(input.nextLine());
        aluno1.setNotas(input.nextInt());
        aluno1.setNotas(input.nextInt());
        aluno1.calcularMedia();
        System.out.println(aluno1.calcularMedia());

        Livro livro1 = new Livro();
        livro1.setTitulo(input.nextLine());
        livro1.setAutor(input.nextLine());
        livro1.exibirDetalhes();
    }
}
