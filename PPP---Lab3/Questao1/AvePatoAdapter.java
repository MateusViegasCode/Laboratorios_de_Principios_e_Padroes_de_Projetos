package Questao1;

public class AvePatoAdapter implements Ave {
    private Pato pato;

    public AvePatoAdapter(Pato pato) {
        this.pato = pato;
    }

    @Override
    public void voar() {
        pato.voar();
    }

    @Override
    public void emitirSom() {
        pato.grasnar();
    }
}