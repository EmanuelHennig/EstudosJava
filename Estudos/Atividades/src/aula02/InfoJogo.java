package aula02;

public class InfoJogo {
    public static void main(String[] args) {
        String nomeJogo = "Mario Kart";
        int anoLancamento = 2008;
        double precoJogo = 50.99;
        boolean multiplayer = true;

        if (multiplayer == true) {
            System.out.println("O nome do Jogo é " + nomeJogo + ", foi lançado em " + anoLancamento + ", seu preço é " +  precoJogo + ", e esse jogo é multiplayer");
        } else {
            System.out.println("O nome do Jogo é " + nomeJogo + ", foi lançado em " + anoLancamento + ", seu preço é " +  precoJogo + ", e esse jogo não é multiplayer" );
        }
    }
}
