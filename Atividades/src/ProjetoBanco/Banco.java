package ProjetoBanco;

import java.util.Scanner;

public class Banco {
    static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        double saldoAtual = 1000;
        String nome = "Emanuel de Souza Hennig";
        String tipoConta = "corrente";


        System.out.printf("""
                -------------------------------------------------
                Dados da Conta
                
                Nome: %s
                Tipo da Conta: %s
                Saldo Atual: %.2f
                -------------------------------------------------
                %n""", nome, tipoConta, saldoAtual);

        int opcao = 0;

        while (opcao != 4){

            System.out.println("""
                    
                    Operações Disponíveis
                    
                    1 - Consultar Saldo Atual
                    2 - Receber Valor
                    3 - Transferir Valor
                    4 - Sair
                    
                    """);

            opcao = input.nextInt();
                if (opcao > 4 || opcao < 1){
                    System.out.println("""
                            
                            Opção inválida, tente novamente!
                            
                            """);
                }
            switch (opcao){
                case 1:
                    System.out.printf("""
                            
                            Seu saldo atual é de: R$ %.2f
                            
                            """, saldoAtual);
                    break;

                case 2:
                    System.out.println("""
                            
                            Digite o valor a ser adicionado na conta:
                            
                            """);
                    int recebimento = input.nextInt();
                    saldoAtual += recebimento;
                    System.out.printf("""
                            
                            Seu saldo atual é de: R$ %.2f
                            
                            """, saldoAtual);
                    break;

                case 3:
                    System.out.println("""
                            
                            Digite o valor a ser transferido
                            
                            """);
                    int desconto = input.nextInt();
                    if (desconto > saldoAtual){
                        System.out.println("""
                                
                                Saldo insuficiente para transferência
                                
                                """);
                        break;
                    } else {
                        saldoAtual -= desconto;
                        System.out.printf("""
                                
                                Seu saldo atual é de: R$ %.2f
                                
                                """, saldoAtual);
                        break;
                    }

                case 4:
                    break;
            }
        }
    }
}
