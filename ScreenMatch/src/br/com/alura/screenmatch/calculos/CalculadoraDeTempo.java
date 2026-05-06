package br.com.alura.screenmatch.calculos;

import br.com.alura.screenmatch.modelos.Filme;
import br.com.alura.screenmatch.modelos.Serie;
import br.com.alura.screenmatch.modelos.Titulo;

public class CalculadoraDeTempo {
    private int TempoTotal;

    public int getTempoTotal() {
        return this.TempoTotal;
    }

//    public void inclui(Filme f) {
//        this.TempoTotal += f.getDuracaoEmMinutos();
//    }
//
//    //Sobrecarga de métodos
//    public void inclui(Serie f) {
//        this.TempoTotal += f.getDuracaoEmMinutos();
//    }

    public void inclui(Titulo titulo){
        this.TempoTotal += titulo.getDuracaoEmMinutos();
    }
}
