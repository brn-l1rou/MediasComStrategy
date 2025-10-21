package model;

import strategy.MediaStrategy;

public class Disciplina {
    private String nome;
    private Double p1;
    private Double p2;
    private Double media;
    private String situacao;
    private MediaStrategy estrategia;

    Disciplina(MediaStrategy estrategia){
        this.estrategia = estrategia;
    }

    public void setNome(String nome){
        this.nome = nome;
    }

    public void setP1(Double p1){
        this.p1 = p1;
    }

    public void setP2(Double p2){
        this.p2 = p2;
    }

    public String getNome(){
        return nome;
    }

    public Double getP1(){
        return p1;
    }

    public Double getP2(){
        return p2;
    }

    public Double getMedia(){
        return media;
    }

    public String getSituacao(){
        return situacao;
    }

}
