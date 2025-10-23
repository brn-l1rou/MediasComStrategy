package strategy;

public class Geometrica implements MediaStrategy{

    @Override
    public Double calcularMedia(Double p1, Double p2){
        return Math.sqrt(p1 * p2);
    }

    @Override
    public String verificarSituacao(Double media){
        return media >= 7.0 ? "Aprovado" : "Reprovado";
    }
}
