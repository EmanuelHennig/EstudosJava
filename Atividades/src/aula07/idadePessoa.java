package aula07;

public class idadePessoa {
    private String nome;
    private int idade;

    public String getNome() {
        return nome;
    }

    public int getIdade() {
        return idade;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public void setIdade(int idade) {
        this.idade = idade;
    }

    public void verificarIdade (int idade) {
        if (idade < 18) {
            System.out.println("Menor de Idade!");
        } else {
            System.out.println("Maior de Idade");
        }
    }
}
