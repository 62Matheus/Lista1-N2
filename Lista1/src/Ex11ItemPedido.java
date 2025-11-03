import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.Scanner;
class Ex11ItemPedido {

    private String descricao;
    private int quantidade;
    private double precoUnitario;

    public Ex11ItemPedido(String descricao, int quantidade, double precoUnitario) {
        if (descricao == null || descricao.trim().isEmpty()) {
            throw new IllegalArgumentException("Descrição não pode ser vazia.");
        }
        if (quantidade < 1) {
            throw new IllegalArgumentException("Quantidade deve ser >= 1.");
        }
        if (precoUnitario <= 0.0) {
            throw new IllegalArgumentException("Preço unitário deve ser > 0.");
        }
        this.descricao = descricao.trim();
        this.quantidade = quantidade;
        this.precoUnitario = precoUnitario;
    }

    public String getDescricao() {
        return descricao;
    }

    public int getQuantidade() {
        return quantidade;
    }

    public double getPrecoUnitario() {
        return precoUnitario;
    }

    public double getSubtotal() {
        return quantidade * precoUnitario;
    }

    @Override
    public String toString() {
        return "Item[descr='" + descricao + "', qt=" + quantidade +
                ", preço=R$ " + precoUnitario + ", subtotal=R$ " + getSubtotal() + "]";
    }
}