package Questao2;

public class Main {
    public static void main(String[] args) {
        CalculadoraDecimal calc = new CalculadoraAdapter();

        System.out.println(calc.somar(10, 5));
        System.out.println(calc.subtrair(20, 8));
        System.out.println(calc.multiplicar(4, 3));
    }
}