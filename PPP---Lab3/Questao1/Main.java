package Questao1;

public class Main {
    public static void main(String[] args) {
        Pato patoDomestico = new PatoDomestico();
        Pavao pavaoAzul = new PavaoAzul();

        Ave avePato = new AvePatoAdapter(patoDomestico);
        Ave avePavao = new AvePavaoAdapter(pavaoAzul);

        avePato.emitirSom();
        avePato.voar();

        avePavao.emitirSom();
        avePavao.voar();
    }
}