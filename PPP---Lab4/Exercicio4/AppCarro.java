package Exercicio4;

public class AppCarro {
    public static void main(String[] args) {
        ICarroFacade meuCarro = new CarroFacade();
        meuCarro.dirigir("Rock FM");
        meuCarro.finalizarCorrida();
    }
}
