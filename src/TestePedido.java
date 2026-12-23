/** Testes simples sem framework: roda e falha alto se algo quebrar. */
public class TestePedido {
    private static void igual(double esperado, double atual, String nome) {
        if (Math.abs(esperado - atual) > 0.001)
            throw new AssertionError(nome + ": esperado " + esperado + ", veio " + atual);
        System.out.println("OK - " + nome);
    }

    public static void main(String[] args) {
        Pedido pequeno = new Pedido("Cliente A");
        pequeno.adicionar(new ItemPedido("Cabo USB", 2, 25.00));
        igual(50.00, pequeno.subtotal(), "subtotal");
        igual(0, pequeno.desconto(), "sem desconto abaixo de 500");
        igual(29.90, pequeno.frete(), "frete cobrado abaixo de 300");

        Pedido grande = new Pedido("Cliente B");
        grande.adicionar(new ItemPedido("Monitor", 2, 600.00));
        igual(120.00, grande.desconto(), "desconto de 10% acima de 1000");
        igual(0, grande.frete(), "frete gratis");
        igual(1080.00, grande.total(), "total com desconto");

        boolean lancou = false;
        try { new Pedido("Cliente C").aprovar(); } catch (IllegalStateException e) { lancou = true; }
        if (!lancou) throw new AssertionError("pedido vazio deveria ser recusado");
        System.out.println("OK - pedido vazio recusado");
        System.out.println("Todos os testes passaram.");
    }
}
