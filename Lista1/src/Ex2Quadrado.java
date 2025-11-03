public class Ex2Quadrado {

        double lado;

        // Construtor que recebe o lado
        public Ex2Quadrado(double lado) {
            this.lado = lado;
        }

        public double area() {
            return lado * lado;
        }

        public double perimetro() {
            return 4 * lado;
        }
}

