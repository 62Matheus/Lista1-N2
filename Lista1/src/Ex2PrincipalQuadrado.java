import java.util.Scanner;
public class Ex2PrincipalQuadrado {
    public static void main(String[] args){
        Scanner entrada = new Scanner(System.in);

        double lado;



        System.out.println("Informe o lado do primeiro quadrado: ");
        lado = entrada.nextDouble();
        Ex2Quadrado q1 = new Ex2Quadrado(lado);

        System.out.println("Informe o lado do segundo quadrado: ");
        lado = entrada.nextDouble();
        Ex2Quadrado q2 = new Ex2Quadrado(lado);

        System.out.println("Informe o lado do terceiro quadrado: ");
        lado = entrada.nextDouble();
        Ex2Quadrado q3 = new Ex2Quadrado(lado);


        System.out.println("\n---Quadrado 1---");
        System.out.println("\n Área:" + q1.area());
        System.out.println("Perímetro: " + q1.perimetro());

        System.out.println("\n---Quadrado 2---");
        System.out.println("\n Área: " + q2.area());
        System.out.println("Perímetro: " + q2.perimetro());

        System.out.println("\n---Quadrado 3---");
        System.out.println("\n Área: " + q3.area());
        System.out.println("Perímetro: " + q3.perimetro());
    }
}
