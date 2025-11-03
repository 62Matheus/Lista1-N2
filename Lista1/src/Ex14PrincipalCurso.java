import java.util.List;
public class Ex14PrincipalCurso {
    public static void main(String[] args) {

        Ex14Professor profOriginal = new Ex14Professor("P001", "Dr. Almeida");
        Ex14Curso cursoJava = new Ex14Curso("SI-JAV", "POO com Java", profOriginal);

        System.out.println("--- 1. Configuração Inicial ---");
        System.out.println(cursoJava);

        System.out.println("\n--- 2. Criação de Módulos e Aulas ---");

        Ex14Modulo m1 = new Ex14Modulo("Introdução à POO");
        m1.adicionarAula(new Ex14Aula("Conceitos Fundamentais", 45));
        m1.adicionarAula(new Ex14Aula("Classes e Objetos", 60));

        Ex14Modulo m2 = new Ex14Modulo("Relacionamentos e Composição");
        m2.adicionarAula(new Ex14Aula("Associação 1:1", 50));
        m2.adicionarAula(new Ex14Aula("Composição e Agregação", 75));
        m2.adicionarAula(new Ex14Aula("Listas em Java", 30));

        Ex14Modulo m3 = new Ex14Modulo("Herança e Polimorfismo");
        m3.adicionarAula(new Ex14Aula("Herança Simples", 40));
        m3.adicionarAula(new Ex14Aula("Interfaces e Abstração", 65));

        cursoJava.adicionarModulo(m1);
        cursoJava.adicionarModulo(m2);
        cursoJava.adicionarModulo(m3);

        System.out.println("\n--- 3. Busca por Substring no Título do Módulo ('POO') ---");
        List<Ex14Modulo> modulosEncontrados = cursoJava.buscarModulosPorTituloContendo("POO");

        if (!modulosEncontrados.isEmpty()) {
            System.out.println("Módulos encontrados:");
            modulosEncontrados.forEach(m -> System.out.println("  * " + m.getTitulo()));
        }

        int duracaoMinima = 55;
        System.out.println("\n--- 4. Filtrar Aulas com Duração Mínima de " + duracaoMinima + " minutos ---");
        List<Ex14Aula> aulasLongas = cursoJava.filtrarAulasPorDuracaoMinima(duracaoMinima);

        if (!aulasLongas.isEmpty()) {
            System.out.println("Aulas encontradas:");
            aulasLongas.forEach(System.out::println);
        }

        Ex14Aula aulaMaisLonga = cursoJava.encontrarAulaMaiorDuracao();
        System.out.println("\n--- Aula de Maior Duração no Curso ---");
        if (aulaMaisLonga != null) {
            System.out.println(aulaMaisLonga);
        }

        System.out.println("\n--- 5. Troca de Professor ---");
        Ex14Professor profNovo = new Ex14Professor("P002", "Prof. Bianca");
        cursoJava.definirProfessor(profNovo);

        System.out.println("\nResumo do Curso Atualizado:");
        System.out.println(cursoJava);
    }
}