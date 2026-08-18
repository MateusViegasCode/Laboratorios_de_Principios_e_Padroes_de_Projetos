package Questao2;

class CalculadoraAdapter implements CalculadoraDecimal {
    private CalculadoraBinaria calcBinaria;

    public CalculadoraAdapter() {
        this.calcBinaria = new CalculadoraBinaria();
    }

    @Override
    public int somar(int a, int b) {
        String binA = Integer.toBinaryString(a);
        String binB = Integer.toBinaryString(b);
        
        String resBin = calcBinaria.somar(binA, binB);
        
        return Integer.parseInt(resBin, 2);
    }

    @Override
    public int subtrair(int a, int b) {
        String binA = Integer.toBinaryString(a);
        String binB = Integer.toBinaryString(b);
        
        String resBin = calcBinaria.subtrair(binA, binB);
        
        return Integer.parseInt(resBin, 2);
    }

    @Override
    public int multiplicar(int a, int b) {
        return a * b;
    }
}