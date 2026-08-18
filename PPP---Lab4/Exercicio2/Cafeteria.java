package Exercicio2;

public class Cafeteria {
    public static void main(String[] args) {
        Bebida meuCafe = new Espresso();
        meuCafe = new Leite(meuCafe);
        meuCafe = new Chocolate(meuCafe);

        System.out.println(meuCafe.getDescricao() + " Custo: " + meuCafe.calculaCusto());
    }
}
