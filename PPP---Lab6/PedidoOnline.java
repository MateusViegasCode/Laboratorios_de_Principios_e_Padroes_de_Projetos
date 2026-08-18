class PedidoOnline extends Pedido {

    @Override
    protected void processarPagamento(int quantidade, double valorItem, String formaPagamento) {
        double total = quantidade * valorItem;
        System.out.println("Pagamento online. Total: R$ " + total + " via " + formaPagamento);
    }

    @Override
    protected void decidirEntrega() {
        System.out.println("Entrega agendada");
    }
}
