public class Filme {
    //classe - especifica o que um objeto tem
    String nome;
    int anoDeLancamento;
    boolean incluidoPlano;
    double somaDasAvaliacoes;
    int totalAvaliacao;
    int duracaoEmMinutos;

    void exibeFichaTecnica(){
        System.out.println("Nome do Filme: " + nome);
        System.out.println("Duração do Filme: " + duracaoEmMinutos + " minutos");
    }

    void avalia(double nota){
        totalAvaliacao++;
        somaDasAvaliacoes += nota ;
    }

    double pegaMedia(){
        return somaDasAvaliacoes / totalAvaliacao;
    }
}
