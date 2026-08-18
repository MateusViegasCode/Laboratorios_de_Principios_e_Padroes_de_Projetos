class Cha extends Bebida {

    @Override
    protected void preparaBebida() {
        System.out.println("Preparando chá");
    }

    @Override
    protected void adicionaCondimentos() {
        System.out.println("Adicionando condimentos");
    }
}
