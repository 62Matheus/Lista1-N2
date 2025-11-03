public class Ex4Estoque {
    private String nome;
    private int qtdAtual;
    private int qtdMinima;

    public Ex4Estoque() {
        this.nome = "";
        this.qtdAtual = 0;
        this.qtdMinima = 0;
    }

    public Ex4Estoque(String nome, int qtdAtual, int qtdMinima) {
        if (qtdAtual < 0 || qtdMinima < 0) {
            throw new IllegalArgumentException("As quantidades não podem ser negativas.");
        }
        this.nome = nome;
        this.qtdAtual = qtdAtual;
        this.qtdMinima = qtdMinima;
    }

    public void mudarNome(String nome) {
        this.nome = nome;
    }

    public void mudarQtdMinima(int qtdMinima) {
        if (qtdMinima < 0) {
            throw new IllegalArgumentException("A quantidade mínima não pode ser negativa.");
        }
        this.qtdMinima = qtdMinima;
    }

    public void repor(int qtd) {
        if (qtd <= 0) {
            System.out.println("Quantidade para repor deve ser maior que zero.");
            return;
        }
        this.qtdAtual += qtd;
    }

    public void darBaixa(int qtd) {
        if (qtd <= 0) {
            System.out.println("Quantidade para dar baixa deve ser maior que zero.");
            return;
        }
        if (qtd > this.qtdAtual) {
            System.out.println("Quantidade insuficiente em estoque. Estoque ficará zerado.");
            this.qtdAtual = 0;
        } else {
            this.qtdAtual -= qtd;
        }
    }

    public String mostra() {
        return String.format("Produto: %s | Quantidade Atual: %d | Quantidade Mínima: %d",
                this.nome, this.qtdAtual, this.qtdMinima);
    }

    public boolean precisaRepor() {
        return this.qtdAtual <= this.qtdMinima;
    }

    public String getNome() {
        return nome;
    }
}
