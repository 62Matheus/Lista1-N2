import java.util.List;
import java.util.Optional;
import java.util.Scanner;
public class Ex11PrincipalPedido {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Ex11Pedido pedido = new Ex11Pedido();
        pedido.adicionarItem(new Ex11ItemPedido("Lápis", 10, 1.50));
        pedido.adicionarItem(new Ex11ItemPedido("Caderno", 3, 25.00));
        pedido.adicionarItem(new Ex11ItemPedido("Mochila", 1, 120.00));
        pedido.adicionarItem(new Ex11ItemPedido("Estojo", 2, 18.90));

        System.out.println("=== Busca por descrição exata ===");
        System.out.print("Digite o nome do item que deseja buscar: (Lápis, Caderno, Mochila, Estojo).");
        String busca = sc.nextLine();

        Optional<Ex11ItemPedido> encontrado = pedido.buscarPorDescricaoExata(busca);
        if (encontrado.isPresent()) {
            System.out.println("Item encontrado: " + encontrado.get());
        } else {
            System.out.println("Item não encontrado!");
        }

        double X = 20.00;
        System.out.println("\nItens com preço unitário >= R$ " + X + ":");
        List<Ex11ItemPedido> filtrados = pedido.filtrarPorPrecoUnitarioMinimo(X);
        if (filtrados.isEmpty()) {
            System.out.println("Nenhum item encontrado com preço >= " + X);
        } else {
            for (Ex11ItemPedido ip : filtrados) {
                System.out.println(ip);
            }
        }

        System.out.println("\nTotal do pedido antes da remoção: R$ " + pedido.calcularTotal());

        String removerDescricao = "Lápis";
        boolean removido = pedido.removerPorDescricao(removerDescricao);
        System.out.println("\nRemovendo item '" + removerDescricao + "': " + (removido ? "SUCESSO" : "FALHA"));
        System.out.println("Itens restantes no pedido:");
        for (Ex11ItemPedido ip : pedido.getItens()) {
            System.out.println(ip);
        }

        System.out.println("\nTotal do pedido depois da remoção: R$ " + pedido.calcularTotal());

        sc.close();
    }
}