public class Ex13ItemPedido {

    private Ex13Produto produto;
    private int quantidade;
    private double precoUnitario;

    public Ex13ItemPedido(Ex13Produto produto, int quantidade) {
        if (quantidade < 1) {
            throw new IllegalArgumentException("Quantidade deve ser maior ou igual a 1.");
        }

        this.produto = produto;
        this.quantidade = quantidade;

        this.precoUnitario = produto.getPrecoUnitario();
    }

    public Ex13ItemPedido() {
    }

    public Ex13Produto getProduto() {
        return produto;
    }

    public int getQuantidade() {
        return quantidade;
    }

    public double getPrecoUnitario() {
        return precoUnitario;
    }

    public void adicionarQuantidade(int qtd) {
        if (qtd > 0) {
            this.quantidade += qtd;
        }
    }

    public void setPrecoUnitario(double novoPreco) {
        if (novoPreco > 0) {
            this.precoUnitario = novoPreco;
        }
    }

    public double subtotal() {
        return quantidade * precoUnitario;
    }

    @Override
    public String toString() {
        return "  -> Item [SKU: " + produto.getSku() + ", Descrição: " + produto.getDescricao() +
                ", Qtd: " + quantidade + ", Preço Unit: R$ " + String.format("%.2f", precoUnitario) +
                ", Subtotal: R$ " + String.format("%.2f", subtotal()) + "]";
    }
}