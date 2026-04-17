package aula06;

public class Carro {
    String modelo;
    int ano;
    String cor;

    void exibirFichaTecnica () {
        System.out.println("Modelo: " + modelo);
        System.out.println("Ano: " + ano);
        System.out.println("Cor: " + cor);
    }

    void idadeCarro (int anoAtual) {
        int idade = anoAtual - ano;
        System.out.println("Idade do carro: " + idade);
    }
}
