public class Ex8Motor {
    private double potencia;
    private boolean ligado;

    public Ex8Motor(double potencia){
        if(potencia <= 0){
        throw new IllegalArgumentException("Potência do motor deve ser maior que 0!");
        }
        this.potencia = potencia;
        this.ligado = false;
    }

    public double getPotencia() {
        return potencia;
    }

    public boolean isLigado() {
        return ligado;
    }

    public void ligar(){
        if(!ligado){
            ligado = true;
            System.out.println("Motor ligado.");

        }else{
            System.out.println("Motor já está ligado.");
        }
    }

    public  void desligar(){
        if(ligado){
            ligado = false;
            System.out.println("Motor desligado.");

        }else{
            System.out.println("Motor já está desligado.");
        }
    }

    @Override
    public String toString(){
        return String.format("Motor: %.1f cv | Estado: %s", potencia, (ligado? "Ligado" : "Desligado"));

    }
}