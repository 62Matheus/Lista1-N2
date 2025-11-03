import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

class Ex11Pedido {
    private List<Ex11ItemPedido> itens;

    public Ex11Pedido() {
        this.itens = new ArrayList<>();
    }

    public void adicionarItem(Ex11ItemPedido item) {
        if (item != null) {
            itens.add(item);
        }
    }

    public Optional<Ex11ItemPedido> buscarPorDescricaoExata(String descricao) {
        if (descricao == null) return Optional.empty();
        for (Ex11ItemPedido ip : itens) {
            if (ip.getDescricao().equalsIgnoreCase(descricao.trim())) {
                return Optional.of(ip);
            }
        }
        return Optional.empty();
    }

    public List<Ex11ItemPedido> filtrarPorPrecoUnitarioMinimo(double minimo) {
        List<Ex11ItemPedido> resultados = new ArrayList<>();
        for (Ex11ItemPedido ip : itens) {
            if (ip.getPrecoUnitario() >= minimo) {
                resultados.add(ip);
            }
        }
        return resultados;
    }

    public double calcularTotal() {
        double total = 0.0;
        for (Ex11ItemPedido ip : itens) {
            total += ip.getSubtotal();
        }
        return total;
    }

    public boolean removerPorDescricao(String descricao) {
        if (descricao == null) return false;
        for (int i = 0; i < itens.size(); i++) {
            if (itens.get(i).getDescricao().equalsIgnoreCase(descricao.trim())) {
                itens.remove(i);
                return true;
            }
        }
        return false;
    }

    public List<Ex11ItemPedido> getItens() {
        return new ArrayList<>(itens);
    }
}