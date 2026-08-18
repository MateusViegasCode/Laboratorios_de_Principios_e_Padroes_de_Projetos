package Questao1;

public class PatoDomestico implements Pato {
    @Override
    public void grasnar() {
        System.out.println("Pato doméstico grasnando");
    }

    @Override
    public void voar() {
        System.out.println("Pato doméstico voando");
    }
}