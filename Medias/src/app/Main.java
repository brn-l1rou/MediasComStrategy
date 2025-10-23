package app;

import model.Disciplina;
import strategy.Aritmetica;
import strategy.Geometrica;
import strategy.MediaStrategy;

public class Main {
    public static void main(String[] args) {

        //Testando com Aritmética
        //MediaStrategy estrategia = new Aritmetica();

        //Testando com Geométrica
        MediaStrategy estrategia = new Geometrica();
        Disciplina d = new Disciplina(estrategia);

        d.setNome("Padrões de Desenvolvimento");
        d.setP1(10.0);
        d.setP2(5.0);
        d.calcularMedia();

        System.out.printf(d.toString());
    }
}