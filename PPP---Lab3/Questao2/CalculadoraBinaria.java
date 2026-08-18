package Questao2;

class CalculadoraBinaria {
    public String somar(String a, String b) {
        int valA = Integer.parseInt(a, 2);
        int valB = Integer.parseInt(b, 2);
        return Integer.toBinaryString(valA + valB);
    }

    public String subtrair(String a, String b) {
        int valA = Integer.parseInt(a, 2);
        int valB = Integer.parseInt(b, 2);
        return Integer.toBinaryString(valA - valB);
    }
}