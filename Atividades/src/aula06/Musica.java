package aula06;

public class Musica {
    String titulo;
    String artista;
    int anoLancamento;
    double avaliacao;
    int numAvaliacoes;

    void exibirFichaTecnica () {
        System.out.println("Título: " + titulo);
        System.out.println("Artista: " + artista);
        System.out.println("Ano de Lançamento: " + anoLancamento);
        System.out.println("Avaliação: " + avaliacao);
        System.out.println("Quantidade de Avaliações: " + numAvaliacoes);
    }

    void avaliar (int nota) {
        numAvaliacoes++;
        avaliacao += nota;
    }

    double mostrarMedia () {
        return avaliacao / numAvaliacoes;
    }
}
