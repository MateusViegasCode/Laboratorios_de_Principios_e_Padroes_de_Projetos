package Questao1;

public class AvePavaoAdapter implements Ave {
    private Pavao pavao;

    public AvePavaoAdapter(Pavao pavao) {
        this.pavao = pavao;
    }

    @Override
    public void voar() {
        System.out.println("Pavão não voa");
    }

    @Override
    public void emitirSom() {
        pavao.cantar();
    }
}