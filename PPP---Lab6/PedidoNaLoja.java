class PedidoNaLoja extends Pedido {

    @Override
    protected void processarPagamento(int quantidade, double valorItem, String formaPagamento) {
        double total = quantidade * valorItem;
        System.out.println("Pagamento na loja. Total: R$ " + total + " via " + formaPagamento);
    }

    @Override
    protected void decidirEntrega() {
        System.out.println("Entrega dispensada");
    }
}
