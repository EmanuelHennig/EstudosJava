package br.com.alura.screenmatch;

import br.com.alura.screenmatch.calculos.CalculadoraDeTempo;
import br.com.alura.screenmatch.calculos.Recomendacao;
import br.com.alura.screenmatch.modelos.Episodio;
import br.com.alura.screenmatch.modelos.Filme;
import br.com.alura.screenmatch.modelos.Serie;

public class Principal {
    static void main(String[] args) {
        Filme meuFilme = new Filme(); // filme é um tipo por referência
        meuFilme.setNome("Divertidamente");
        meuFilme.setAnoDeLancamento(2015);
        meuFilme.setDuracaoEmMinutos(60);
        meuFilme.setIncluidoPlano(true);
        System.out.println("Duração do filme" + meuFilme.getDuracaoEmMinutos());

        meuFilme.avalia(8);
        meuFilme.avalia(9);
        meuFilme.avalia(4);
        meuFilme.exibeFichaTecnica();
        System.out.println(meuFilme.getTotalAvaliacao());
        System.out.println(meuFilme.pegaMedia());
        System.out.println(meuFilme.getNome());
        System.out.println(meuFilme.getAnoDeLancamento());
        System.out.println(meuFilme.getDuracaoEmMinutos());

        Serie lost = new Serie();
        lost.setNome("Lost");
        lost.setAnoDeLancamento(2015);
        lost.setDuracaoEmMinutos(60);
        lost.setTemporadas(4);
        lost.setMinutosPorEpisodio(50);
        lost.setEpisodiosPorTemporada(12);
        System.out.println("Duração para maratonar Lost: " + lost.getDuracaoEmMinutos());


        Filme outroFilme = new Filme();
        outroFilme.setNome("Haikyuu");
        outroFilme.setAnoDeLancamento(2025);
        outroFilme.setDuracaoEmMinutos(71);

        CalculadoraDeTempo calculadora = new CalculadoraDeTempo();
        calculadora.inclui(meuFilme);
        calculadora.inclui(outroFilme);
        calculadora.inclui(lost);
        System.out.println(calculadora.getTempoTotal());

        Recomendacao filtro = new Recomendacao();
        filtro.filtra(meuFilme);

        Episodio episodio = new Episodio();
        episodio.setNumero(1);
        episodio.setSerie(lost);
        episodio.setTotalVisualizacoes(101);
        filtro.filtra(episodio);
    }
}
