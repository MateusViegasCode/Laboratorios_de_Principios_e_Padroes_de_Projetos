class Capuccino extends Bebida {

    @Override
    protected void preparaBebida() {
        System.out.println("Misturando o café");
    }

    @Override
    protected void adicionaCondimentos() {
        System.out.println("Adicionando condimentos");
    }
}
