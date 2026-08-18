package Questao4;

public class Main {
    // Cliente
    public static void main(String[] args) {
        SistemaBancario proxySemAcesso = new ProxySistemaBancario("1234");
        proxySemAcesso.acessarCofre();

        SistemaBancario proxyComAcesso = new ProxySistemaBancario("senha");
        proxyComAcesso.acessarCofre();
    }
}