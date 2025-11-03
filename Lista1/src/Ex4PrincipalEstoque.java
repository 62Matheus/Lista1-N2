public class Ex4PrincipalEstoque {
    public static void main(String[] args) {

        Ex4Estoque estoque1 = new  Ex4Estoque("Impressora Jato de Tinta", 13, 6);
        Ex4Estoque estoque2 = new  Ex4Estoque("Monitor LCD 17 polegadas", 11, 13);
        Ex4Estoque estoque3 = new  Ex4Estoque("Mouse Ótico", 6, 2);

        estoque1.darBaixa(5);
        estoque2.repor(7);
        estoque3.darBaixa(4);

        System.out.println("Precisa repor?");
        System.out.println(estoque1.getNome() + ": " + estoque1.precisaRepor());
        System.out.println(estoque2.getNome() + ": " + estoque2.precisaRepor());
        System.out.println(estoque3.getNome() + ": " + estoque3.precisaRepor());

        System.out.println("\nInformações dos estoques:");
        System.out.println(estoque1.mostra());
        System.out.println(estoque2.mostra());
        System.out.println(estoque3.mostra());
    }
}
