package Questao4;

class ProxySistemaBancario implements SistemaBancario {
    // Proxy
    private SistemaBancarioReal sistemaBase;
    private String senha;

    public ProxySistemaBancario(String senha) {
        this.senha = senha;
    }

    @Override
    public void acessarCofre() {
        if ("senha".equals(senha)) {
            if (sistemaBase == null) {
                sistemaBase = new SistemaBancarioReal();
            }
            sistemaBase.acessarCofre();
        } else {
            System.out.println("Senha invalida");
        }
    }
}