package aula09;


import aula09.Ex01.ConversorMoeda;
import aula09.Ex02.CalcularSalaRetangular;
import aula09.Ex03.TabuadaMultiplicacao;
import aula09.Ex04.ConversorTemperatura;
import aula09.Ex04.ConversorTemperaturaPadrao;
import aula09.Ex05.Livro;
import aula09.Ex05.ProdutoFisico;
import aula09.Ex06.Produto;
import aula09.Ex06.Servico;

import java.util.Scanner;

public class Main {
    static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        double dolar = input.nextDouble();
        ConversorMoeda converter = new ConversorMoeda();
        System.out.println(converter.converterDolarParaReal(dolar));

        System.out.println("------------------------------------------------------");

        double altura = input.nextDouble();
        double largura = input.nextDouble();
        CalcularSalaRetangular calcularSala = new CalcularSalaRetangular();
        System.out.println(calcularSala.calcularArea(altura, largura));
        System.out.println(calcularSala.calcularPerimetro(altura, largura));

        System.out.println("------------------------------------------------------");

        int numero = input.nextInt();
        TabuadaMultiplicacao tabuada = new TabuadaMultiplicacao();
        tabuada.mostrarTabuada(numero);

        System.out.println("------------------------------------------------------");

        double Fahrenheit = input.nextDouble();
        double Celsius = input.nextDouble();
        ConversorTemperatura conversor = new ConversorTemperaturaPadrao();
        System.out.println(conversor.CParaF(Celsius));
        System.out.println(conversor.FParaC(Fahrenheit));

        System.out.println("------------------------------------------------------");

        double preco = input.nextDouble();
        Livro livro = new Livro();
        System.out.println(livro.calcularPrecoFinal(preco));
        ProdutoFisico produto = new ProdutoFisico();
        System.out.println(produto.calcularPrecoFinal(preco));

        System.out.println("------------------------------------------------------");

        double preco2 = input.nextDouble();
        int quantidade = input.nextInt();
        double desconto = input.nextDouble();
        Servico servico = new Servico();
        System.out.println(servico.calcularPrecoFinal(preco2, quantidade, desconto));
        Produto produto2 = new Produto();
        System.out.println(produto2.calcularPrecoFinal(preco2, quantidade, desconto));
    }
}
