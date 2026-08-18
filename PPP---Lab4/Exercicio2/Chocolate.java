package Exercicio2;

public class Chocolate extends BebidaDecorator {
    public Chocolate(Bebida b) {
        super(b);
    }


    public String getDescricao() {
        return super.getDescricao() + " com calda de Chocolate";
    }


    public double calculaCusto() {
        return super.calculaCusto() + 2.00;
    }
}
