package aula04;

public class Format {
    static void main(String[] args) {
        String nome = "Emanuel";
        int idade = 20;
        double valor = 5.6792784;
        System.out.printf("meu nome é %s, eu tenho %d anos e eu gastei %.4f reais hoje.%n", nome, idade, valor);

        String nome2 = "João";
        int aulas = 4;

        String mensagem = """
                  Olá, %s!
                  Boas vindas ao curso de Java.
                  Teremos %d aulas para te mostrar o que é preciso para você dar o seu primeiro mergulho na linguagem!
                  """.formatted(nome2, aulas);

        System.out.println(mensagem);
    }
}
