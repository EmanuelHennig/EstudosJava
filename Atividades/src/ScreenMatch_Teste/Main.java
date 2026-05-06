package ScreenMatch_Teste;

public class Main {
    static void main(String[] args) {
        System.out.println("Esse é o Sreen Match");
        System.out.println("br.com.alura.screenmatch.modelos.Filme: Divertidamente");;

        int ano = 2022;
        System.out.println("Ano de Lançamento " + ano);
        boolean incluidoPlano = true;
        double notaFilme = 8.1;

        double media = (9.8 + 6.3 + 8.8) /3;
        System.out.println("A média do filme é: " + media);

        String sinopse;
        sinopse = """
                br.com.alura.screenmatch.modelos.Filme legal eu amo mto gag
                Ansiedade tudo alegria nadinha
                alegria: ogra
                ansiedade: prin
                """;
        System.out.println(sinopse);

        int classificacao = (int) (media  /2); //casting - transforma dados para diferentes tipos
    }
}
