package strategy;

public class Aritmetica implements MediaStrategy{

    @Override
    public Double calcularMedia(Double p1, Double p2){
        return (p1 + p2) / 2.0;
    }

    @Override
    public String verificarSituacao(Double media){
        return media >= 5.0 ? "Aprovado" : "Reprovado";
    }
}
