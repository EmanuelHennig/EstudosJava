package aula07;

public class Aluno {
    private String nome;
    private double notas;
    private double quantidadeNotas;

    public String getNome() {
        return nome;
    }

    public double getNotas() {
        return notas;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public void setNotas(double notas) {
        this.notas += notas;
        quantidadeNotas++;
    }

    double calcularMedia () {
        return notas / quantidadeNotas;
    }
}
