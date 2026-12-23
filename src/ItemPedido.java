/** Item de um pedido: produto, quantidade e preço unitário. */
public class ItemPedido {
    private final String produto;
    private final int quantidade;
    private final double precoUnitario;

    public ItemPedido(String produto, int quantidade, double precoUnitario) {
        if (produto == null || produto.isBlank()) throw new IllegalArgumentException("produto obrigatório");
        if (quantidade <= 0) throw new IllegalArgumentException("quantidade deve ser positiva");
        if (precoUnitario < 0) throw new IllegalArgumentException("preço não pode ser negativo");
        this.produto = produto;
        this.quantidade = quantidade;
        this.precoUnitario = precoUnitario;
    }

    public double subtotal() { return quantidade * precoUnitario; }
    public String getProduto() { return produto; }
    public int getQuantidade() { return quantidade; }
}
