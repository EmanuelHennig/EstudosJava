import javax.swing.*;

public class Principal {
    static void main(String[] args) {
        Filme meuFilme = new Filme(); // filme é um tipo por referência
        meuFilme.nome = "Divertidamente";
        meuFilme.anoDeLancamento = 2015;
        meuFilme.duracaoEmMinutos = 60;
        meuFilme.incluidoPlano = true;

        meuFilme.exibeFichaTecnica();
        meuFilme.avalia(8);
        meuFilme.avalia(9);
        meuFilme.avalia(4);
        System.out.println(meuFilme.somaDasAvaliacoes);
        System.out.println(meuFilme.totalAvaliacao);
        System.out.println(meuFilme.pegaMedia());
    }
}
