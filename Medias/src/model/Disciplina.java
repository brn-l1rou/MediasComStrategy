package model;

import strategy.MediaStrategy;

public class Disciplina {
    private String nome, situacao;
    private Double p1, p2, media;
    private MediaStrategy estrategia;

    public Disciplina(MediaStrategy estrategia){
        this.estrategia = estrategia;
    }

    public void calcularMedia(){
        this.media = estrategia.calcularMedia(this.p1,this.p2);
        this.situacao =estrategia.verificarSituacao(estrategia.calcularMedia(p1,p2));
    }

    public void setNome(String nome){
        this.nome = nome;
    }

    public void setP1(Double p1){
        if(p1 < 0 || p1 > 10){
            throw new IllegalArgumentException("Nota deve estar entre 0 e 10.");
        }else{
            this.p1 = p1;
        }

    }

    public void setP2(Double p2){
        if(p2 < 0 || p2 > 10){
            throw new IllegalArgumentException("Nota deve estar entre 0 e 10.");
        }else{
            this.p2 = p2;
        }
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

    @Override
    public String toString(){
        return "P1: " + p1 +
                " P2: " + p2 +
                " Média: " + String.format("%.2f", media) +
                " Situação: " + situacao;
    }

}
