public class Ex13PrincipalPedidoCompra {
    public static void main(String[] args) {

        Ex13Fornecedor fornecedor = new Ex13Fornecedor("F100", "Tech Supplies Ltda", "contato@techsupplies.com");

        Ex13Produto produto1 = new Ex13Produto("P001", "Cabo HDMI 2m", 25.50);
        Ex13Produto produto2 = new Ex13Produto("P002", "Mouse Sem Fio", 45.00);
        Ex13Produto produto3 = new Ex13Produto("P003", "Teclado Mecânico", 150.99);

        Ex13PedidoCompra pedido = new Ex13PedidoCompra("PC2024-001", fornecedor);

        System.out.println("--- 1. Configuração Inicial ---");
        System.out.println(fornecedor);
        System.out.println(pedido);

        System.out.println("\n--- 2. Adicionando 5 Itens (incluindo 1 repetido) ---");

        pedido.adicionarItem(new Ex13ItemPedido(produto1, 5));
        pedido.adicionarItem(new Ex13ItemPedido(produto2, 3));
        pedido.adicionarItem(new Ex13ItemPedido(produto3, 1));
        pedido.adicionarItem(new Ex13ItemPedido(produto1, 2));
        pedido.adicionarItem(new Ex13ItemPedido(new Ex13Produto("P004", "Webcam HD", 80.00), 1));

        System.out.println(pedido);

        System.out.println("\n--- 3. Busca e Remoção de Item ---");

        String skuBusca = "P002";
        Ex13ItemPedido itemBuscado = pedido.buscarItemPorSKU(skuBusca);
        if (itemBuscado != null) {
            System.out.println("Item buscado (SKU " + skuBusca + "): " + itemBuscado.getProduto().getDescricao() + " | Subtotal: R$ " + String.format("%.2f", itemBuscado.subtotal()));
        } else {
            System.out.println("Item com SKU " + skuBusca + " não encontrado.");
        }

        String skuRemocao = "P004";
        pedido.removerItemPorSKU(skuRemocao);

        System.out.println("\nResumo após remoção:");
        System.out.println(pedido);

        System.out.println("\n--- 4. Aplicação de Desconto e Totais ---");

        double desconto = 10.0;
        pedido.aplicarDesconto(desconto);

        System.out.println("Total Bruto antes do desconto: R$ " + String.format("%.2f", pedido.calcularTotalBruto()));
        System.out.println("Total Líquido após " + desconto + "% de desconto: R$ " + String.format("%.2f", pedido.calcularTotalLiquido()));

        System.out.println("\n--- 5. Teste de Aprovação e Cancelamento ---");

        pedido.aprovar();

        pedido.cancelar();

        System.out.println("\nResumo final do pedido:");
        System.out.println(pedido);
    }
}