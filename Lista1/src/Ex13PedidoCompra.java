import java.util.ArrayList;
import java.util.List;

public class Ex13PedidoCompra {

    private String id;
    private Ex13Fornecedor fornecedor; // Associação 1:1
    private List<Ex13ItemPedido> itens; // Associação 1:N (Composição)
    private double descontoPercentual;
    private String status;

    public static final String STATUS_ABERTO = "ABERTO";
    public static final String STATUS_APROVADO = "APROVADO";
    public static final String STATUS_CANCELADO = "CANCELADO";

    public Ex13PedidoCompra(String id, Ex13Fornecedor fornecedor) {

        this.id = id;
        this.fornecedor = fornecedor;
        this.itens = new ArrayList<>();
        this.descontoPercentual = 0.0;
        this.status = STATUS_ABERTO;
    }

    public Ex13ItemPedido buscarItemPorSKU(String sku) {
        for (Ex13ItemPedido item : itens) {
            if (item.getProduto().getSku().equals(sku)) {
                return item;
            }
        }
        return null;
    }

    public void adicionarItem(Ex13ItemPedido novoItem) {

        if (this.status.equals(STATUS_APROVADO) || this.status.equals(STATUS_CANCELADO)) {
            System.out.println("Não é possível adicionar itens ao pedido " + this.id + " com status " + this.status + ".");
            return;
        }

        Ex13ItemPedido itemExistente = buscarItemPorSKU(novoItem.getProduto().getSku());

        if (itemExistente != null) {

            System.out.println("SKU repetido (" + novoItem.getProduto().getSku() + "). Somando quantidades: " + itemExistente.getQuantidade() + " + " + novoItem.getQuantidade());
            itemExistente.adicionarQuantidade(novoItem.getQuantidade()); // Usando getQuantidade()

        } else {
            itens.add(novoItem);
        }
    }

    public boolean removerItemPorSKU(String sku) {
        if (this.status.equals(STATUS_APROVADO) || this.status.equals(STATUS_CANCELADO)) {
            System.out.println("Não é possível remover itens do pedido " + this.id + " com status " + this.status + ".");
            return false;
        }

        Ex13ItemPedido itemParaRemover = buscarItemPorSKU(sku);
        if (itemParaRemover != null) {
            itens.remove(itemParaRemover);
            System.out.println("Item com SKU " + sku + " removido com sucesso.");
            return true;
        }
        System.out.println("Item com SKU " + sku + " não encontrado.");
        return false;
    }

    public double calcularTotalBruto() {
        double total = 0.0;
        for (Ex13ItemPedido item : itens) {
            total += item.subtotal();
        }
        return total;
    }

    public void aplicarDesconto(double percentual) {

        if (percentual >= 0 && percentual <= 20) {
            this.descontoPercentual = percentual;
            System.out.println("Desconto de " + String.format("%.2f", percentual) + "% aplicado.");

        } else {
            System.out.println("Percentual de desconto inválido. Deve ser entre 0% e 20%.");
        }
    }

    public double calcularTotalLiquido() {
        double totalBruto = calcularTotalBruto();
        double valorDesconto = totalBruto * (descontoPercentual / 100.0);
        double totalLiquido = totalBruto - valorDesconto;

        return Math.max(0, totalLiquido);
    }

    public boolean aprovar() {

        if (this.status.equals(STATUS_APROVADO)) {
            System.out.println("Pedido " + this.id + " já está APROVADO.");
            return false;
        }

        if (itens.isEmpty()) {
            System.out.println("Falha na aprovação: O pedido deve ter pelo menos um item.");
            return false;
        }

        if (calcularTotalLiquido() <= 0) {
            System.out.println("Falha na aprovação: O total líquido deve ser maior que zero. Total Líquido Atual: R$ " + String.format("%.2f", calcularTotalLiquido()));
            return false;
        }

        this.status = STATUS_APROVADO;
        System.out.println("Pedido " + this.id + " APROVADO com sucesso!");
        return true;
    }

    public boolean cancelar() {

        if (this.status.equals(STATUS_APROVADO)) {
            System.out.println("Não é possível CANCELAR um pedido que já está APROVADO.");
            return false;
        }

        if (this.status.equals(STATUS_CANCELADO)) {
            System.out.println("Pedido " + this.id + " já está CANCELADO.");
            return false;
        }

        this.status = STATUS_CANCELADO;
        System.out.println("Pedido " + this.id + " CANCELADO com sucesso!");
        return true;
    }

    public String getStatus() {
        return status;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("\n============================================\n");
        sb.append("         PEDIDO DE COMPRA NÚMERO: ").append(id).append("\n");
        sb.append("============================================\n");
        sb.append("  Status: ").append(status).append("\n");
        sb.append("  Fornecedor: ").append(fornecedor.getNome()).append(" (ID: ").append(fornecedor.getId()).append(")\n");
        sb.append("  Desconto Aplicado: ").append(String.format("%.2f", descontoPercentual)).append("%\n");
        sb.append("--------------------------------------------\n");
        sb.append("  ITENS DO PEDIDO (Total: ").append(itens.size()).append(")\n");
        if (itens.isEmpty()) {
            sb.append("    (Nenhum item)\n");
        } else {
            for (Ex13ItemPedido item : itens) {
                sb.append(item.toString()).append("\n");
            }
        }
        sb.append("--------------------------------------------\n");
        sb.append("  Total Bruto: R$ ").append(String.format("%.2f", calcularTotalBruto())).append("\n");
        sb.append("  Total Líquido: R$ ").append(String.format("%.2f", calcularTotalLiquido())).append("\n");
        sb.append("============================================\n");
        return sb.toString();
    }
}