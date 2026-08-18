package Exercicio2;

public class Canela extends BebidaDecorator {
    public Canela(Bebida b) {
        super(b);
    }

    public String getDescricao() {
        return super.getDescricao() + " com Canela";
    }

    public double calculaCusto() {
        return super.calculaCusto() + 0.75;
    }
}
