abstract class Bebida {

    public final void prepararReceita() {
        aquecerAgua();
        preparaBebida();
        colocaNaXicara();
        adicionaCondimentos();
    }

    private void aquecerAgua() {
        System.out.println("Aquecendo a água");
    }

    private void colocaNaXicara() {
        System.out.println("Colocando a bebida na xícara");
    }

    protected abstract void preparaBebida();
    protected abstract void adicionaCondimentos();
}

