package aula04;

public class Strings {
    static void main(String[] args) {
        String saudacao = "Ola, ";
        String nome = "Emanuel";
        int idade = 20;
        String frase = saudacao + nome + " tenho " + idade + " anos";
        System.out.println(frase);

        String senha = "12345";

        /*Para comparar o conteúdo de duas strings se usa
        equals porque == só compara se as duas variáveis string
        estão apontando pro mesmo espaço de memória */

        //Também existe o equalsIgnoreCase() que ignora se as letras são A ou a

        if (senha.equals("12345")) {
            System.out.println("Acesso autorizado!");
        } else {
            System.out.println("Senha incorreta.");
        }
    }
}
