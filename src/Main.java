/** Demonstração do processador de pedidos (dados fictícios). */
public class Main {
    public static void main(String[] args) {
        Pedido pedido = new Pedido("Loja Exemplo LTDA");
        pedido.adicionar(new ItemPedido("Teclado mecânico", 10, 189.90));
        pedido.adicionar(new ItemPedido("Mouse sem fio", 10, 89.90));
        pedido.aprovar();
        System.out.println(pedido.resumo());
    }
}
