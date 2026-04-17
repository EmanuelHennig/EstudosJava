package screenmatch.modelos;

public class Titulo {
    private String nome;
    private int anoDeLancamento;
    private boolean incluidoPlano;
    private double somaDasAvaliacoes;
    private int totalAvaliacao;
    private int duracaoEmMinutos;

    public int getTotalAvaliacao() {
        return totalAvaliacao;
    }

    public String getNome() {
        return nome;
    }

    public int getAnoDeLancamento() {
        return anoDeLancamento;
    }

    public int getDuracaoEmMinutos() {
        return duracaoEmMinutos;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public void setDuracaoEmMinutos(int duracaoEmMinutos) {
        this.duracaoEmMinutos = duracaoEmMinutos;
    }

    public void setIncluidoPlano(boolean incluidoPlano) {
        this.incluidoPlano = incluidoPlano;
    }

    public void setAnoDeLancamento(int anoDeLancamento) {
        this.anoDeLancamento = anoDeLancamento;
    }

    public void exibeFichaTecnica(){
        System.out.println("Nome do screenmatch.modelos.Filme: " + nome);
        System.out.println("Duração do screenmatch.modelos.Filme: " + duracaoEmMinutos + " minutos");
        System.out.println("Ano de Lançamento: " + anoDeLancamento);
        System.out.println("Avaliações Feitas: " + totalAvaliacao);
    }

    public void avalia(double nota){
        totalAvaliacao++;
        somaDasAvaliacoes += nota ;
    }

    public double pegaMedia(){
        return somaDasAvaliacoes / totalAvaliacao;
    }
}
