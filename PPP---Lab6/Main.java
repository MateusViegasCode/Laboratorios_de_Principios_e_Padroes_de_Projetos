/*
  2-b)
  A principal diferença entre eles está no objetivo principal e na forma como a gente estende o comportamento do código:
    Template Method (Comportamental): É baseado em herança. A gente define o "esqueleto" fixo de um algoritmo em uma classe
    abstrata mãe. As subclasses só precisam implementar ou customizar passos específicos, mas sem nunca mexer na ordem em
    que as coisas são executadas.
    Decorator (Estrutural): É baseado em composição e delegação. Em vez de herdar uma classe, a gente "embrulha" um objeto
    dentro de outro (usando wrappers) de forma dinâmica, bem na hora da execução. Isso serve para adicionar novas funções a um
    objeto específico sem precisar criar aquela hierarquia gigante e rígida de subclasses.
 */

public class Main {
    public static void main(String[] args) {
        Bebida cafe = new Cafe();
        cafe.prepararReceita();

        Bebida capuccino = new Capuccino();
        capuccino.prepararReceita();

        Bebida cha = new Cha();
        cha.prepararReceita();


        Pedido pedidoInternet = new PedidoOnline();
        pedidoInternet.processarPedido(2, 150.00, "Cartão de Crédito Visa");

        Pedido pedidoBalcao = new PedidoNaLoja();
        pedidoBalcao.processarPedido(1, 45.90, "Dinheiro em Espécie");

        Pedido pedidoCrypto = new PedidoCriptomoedas();
        pedidoCrypto.processarPedido(5, 1200.00, "Bitcoin (BTC)");
    }
}