package Exercicio3;

public class AppCinemateca {
    public static void main(String[] args) {
        Amplificador amp = new Amplificador();
        Luzes luzes = new Luzes();
        MaquinaDePipoca pipoqueira = new MaquinaDePipoca();
        Projetor projetor = new Projetor();
        Telao telao = new Telao();
        PlayerStreaming player = new PlayerStreaming();

        IHomeTheaterFacade homeTheater = new HomeTheaterFacade(amp, luzes, pipoqueira, projetor, telao, player);

        homeTheater.assistirFilme("Gente Grande");
        homeTheater.fimDoFilme();
    }
}
