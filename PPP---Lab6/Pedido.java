abstract class Pedido {

    public final void processarPedido(int quantidade, double valorItem, String formaPagamento) {
        processarPagamento(quantidade, valorItem, formaPagamento);
        decidirEntrega();
    }

    protected abstract void processarPagamento(int quantidade, double valorItem, String formaPagamento);

    protected abstract void decidirEntrega();
}
