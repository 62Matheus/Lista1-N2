public class Ex13Produto {

    private String sku;
    private String descricao;
    private double precoUnitario;

    public Ex13Produto(String sku, String descricao, double precoUnitario) {

        if (precoUnitario <= 0) {
            throw new IllegalArgumentException("Preço unitário deve ser maior que zero.");

        }
        this.sku = sku;
        this.descricao = descricao;
        this.precoUnitario = precoUnitario;
    }

    public String getSku() {
        return sku;
    }

    public String getDescricao() {
        return descricao;
    }

    public double getPrecoUnitario() {
        return precoUnitario;
    }

    @Override
    public String toString() {
        return "Produto [SKU: " + sku + ", Descrição: " + descricao + ", Preço Unit: R$ " + String.format("%.2f", precoUnitario) + "]";
    }
}