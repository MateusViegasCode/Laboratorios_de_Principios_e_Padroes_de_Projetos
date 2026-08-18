package Exercicio2;

public class Leite extends BebidaDecorator {
    public Leite(Bebida b) {
        super(b);
    }

    public String getDescricao() {
        return super.getDescricao() + " com Leite";
    }

    public double calculaCusto() {
        return super.calculaCusto() + 1.50;
    }
}
