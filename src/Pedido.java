import java.util.ArrayList;
import java.util.List;

/** Pedido com regras de negócio: desconto por faixa e frete grátis. */
public class Pedido {
    public enum Status { NOVO, APROVADO, REJEITADO }

    private final String cliente;
    private final List<ItemPedido> itens = new ArrayList<>();
    private Status status = Status.NOVO;

    public Pedido(String cliente) {
        if (cliente == null || cliente.isBlank()) throw new IllegalArgumentException("cliente obrigatório");
        this.cliente = cliente;
    }

    public void adicionar(ItemPedido item) { itens.add(item); }

    public double subtotal() {
        double soma = 0;
        for (ItemPedido item : itens) soma += item.subtotal();
        return soma;
    }

    /** Desconto progressivo: 5% acima de R$ 500, 10% acima de R$ 1.000. */
    public double desconto() {
        double s = subtotal();
        if (s >= 1000) return s * 0.10;
        if (s >= 500) return s * 0.05;
        return 0;
    }

    /** Frete grátis para pedidos líquidos a partir de R$ 300. */
    public double frete() { return (subtotal() - desconto()) >= 300 ? 0 : 29.90; }

    public double total() { return subtotal() - desconto() + frete(); }

    public void aprovar() {
        if (itens.isEmpty()) throw new IllegalStateException("pedido sem itens não pode ser aprovado");
        status = Status.APROVADO;
    }

    public String resumo() {
        return String.format("Cliente: %s | itens: %d | subtotal: R$ %.2f | desconto: R$ %.2f | frete: R$ %.2f | TOTAL: R$ %.2f | status: %s",
                cliente, itens.size(), subtotal(), desconto(), frete(), total(), status);
    }

    public Status getStatus() { return status; }
}
