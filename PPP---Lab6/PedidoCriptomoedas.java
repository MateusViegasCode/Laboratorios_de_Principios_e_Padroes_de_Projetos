class PedidoCriptomoedas extends Pedido {

    @Override
    protected void processarPagamento(int quantidade, double valorItem, String formaPagamento) {
        double total = quantidade * valorItem;
        System.out.println("Pagamento via criptomoedas. Total: " + total + " em " + formaPagamento);
    }

    @Override
    protected void decidirEntrega() {
        System.out.println("Entrega agendada");
    }
}
