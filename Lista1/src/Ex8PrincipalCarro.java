import java.util.ArrayList;
import java.util.Scanner;
public class Ex8PrincipalCarro {
    public static void main(String[] args){

        ArrayList<Ex8Carro> carros = new ArrayList<>();
        Scanner entrada = new Scanner(System.in);

        carros.add(new Ex8Carro("Onix", new Ex8Motor(80)));
        carros.add(new Ex8Carro("Civic", new Ex8Motor(155)));
        carros.add(new Ex8Carro("HB20", new Ex8Motor(105)));
        carros.add(new Ex8Carro("Mustang", new Ex8Motor(466)));

        System.out.println("\n---Lista de Carros---");
        for(Ex8Carro c : carros){
            System.out.println(c);
        }

        System.out.println("\nDigite a potência mínima: ");
        double min = entrada.nextDouble();

        System.out.println("Digite a potência máxima: ");
        double max = entrada.nextDouble();

        System.out.println("\n---Carros com potência entre" + min + " e " + max + "---");
        for(Ex8Carro c : carros){
            double pot = c.getMotor().getPotencia();
            if(pot >= min && pot <= max){
                System.out.println(c);
            }
        }
        entrada.nextLine();

        System.out.println("\nDigite o modelo do carro para Ligar: ");
        String modeloLiga = entrada.nextLine();

        for(Ex8Carro c : carros){
            if(c.getModelo().equalsIgnoreCase(modeloLiga)){
                c.darPartida();
            }
        }

        System.out.println("\nDigite o modelo para Desligar: ");
        String modeloDesliga = entrada.nextLine();

        for(Ex8Carro c : carros){
            if(c.getModelo().equalsIgnoreCase(modeloDesliga)){
                c.parar();
            }
        }

        System.out.println("\n---Estados Finais dos carros---");
        for(Ex8Carro c : carros){
            System.out.println(c);
        }

        entrada.close();
    }
}














