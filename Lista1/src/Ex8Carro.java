public class Ex8Carro {

    private String modelo;
    private Ex8Motor motor;

    public Ex8Carro(String modelo, Ex8Motor motor){
        this.modelo = modelo;
        this.motor = motor;
    }

    public String getModelo(){
        return modelo;
    }

    public Ex8Motor getMotor(){
        return motor;
    }

    public void darPartida(){
        System.out.println("\n" + modelo + " está tentando ligar...");
        motor.ligar();
    }

    public void parar(){

        System.out.println("\n" + modelo + " está desligando...");
        motor.desligar();
    }

    @Override
    public String toString(){
    return String.format("Motor: %s | %s", modelo, motor);
    }
}
