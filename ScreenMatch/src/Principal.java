import screenmatch.modelos.Filme;
import screenmatch.modelos.Serie;

public class Principal {
    static void main(String[] args) {
        Filme meuFilme = new Filme(); // filme é um tipo por referência
        meuFilme.setNome("Divertidamente");
        meuFilme.setAnoDeLancamento(2015);
        meuFilme.setDuracaoEmMinutos(60);
        meuFilme.setIncluidoPlano(true);

        meuFilme.exibeFichaTecnica();
        meuFilme.avalia(8);
        meuFilme.avalia(9);
        meuFilme.avalia(4);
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

    }
}
