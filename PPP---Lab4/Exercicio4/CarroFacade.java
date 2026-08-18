package Exercicio4;

public class CarroFacade implements ICarroFacade {
    private Motor motor;
    private Porta porta;
    private CintoDeSeguranca cinto;
    private Farol farol;
    private Radio radio;

    public CarroFacade() {
        this.motor = new Motor();
        this.porta = new Porta();
        this.cinto = new CintoDeSeguranca();
        this.farol = new Farol();
        this.radio = new Radio();
    }

    @Override
    public void dirigir(String radioPreferida) {
        motor.ligar();
        porta.trancar();
        cinto.travar();
        farol.acender();
        radio.ligar();
        radio.sintonizar(radioPreferida);
    }

    @Override
    public void finalizarCorrida() {
        motor.desligar();
        porta.destrancar();
        cinto.destravar();
        farol.apagar();
        radio.desligar();
    }
}
