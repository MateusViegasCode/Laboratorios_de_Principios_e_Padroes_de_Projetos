class Cafe extends Bebida {

    @Override
    protected void preparaBebida() {
        System.out.println("Filtrando o café moído na água quente.");
    }

    @Override
    protected void adicionaCondimentos() {
        System.out.println("Adicionando açúcar ou adoçante a gosto.");
    }
}
