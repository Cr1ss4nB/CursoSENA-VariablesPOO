package actividad3;

public class Triangulo {

    private double ladoA;
    private double ladoB;
    private double ladoC;
    private double altura;

    public Triangulo(double ladoA, double ladoB, double ladoC, double altura) {
        this.ladoA = ladoA;
        this.ladoB = ladoB;
        this.ladoC = ladoC;
        this.altura = altura;
    }

    public String determinarTipo() {
        if (ladoA == ladoB && ladoB == ladoC) {
            return "equilátero";
        } else if (ladoA == ladoB || ladoA == ladoC || ladoB == ladoC) {
            return "isósceles";
        } else {
            return "escaleno";
        }
    }

    public double calcularAnguloA() {
        String tipo = determinarTipo();
        if (tipo.equals("equilátero")) {
            return 60;
        } else {
            return Math.toDegrees(Math.acos((ladoA * ladoA - ladoB * ladoB - ladoC * ladoC) / (-2 * ladoB * ladoC)));
        }
    }

    public double calcularAnguloB() {
        String tipo = determinarTipo();
        if (tipo.equals("equilátero")) {
            return 60;
        } else {
            return Math.toDegrees(Math.acos((ladoB * ladoB - ladoA * ladoA - ladoC * ladoC) / (-2 * ladoA * ladoC)));
        }
    }

    public double calcularAnguloC() {
        String tipo = determinarTipo();
        if (tipo.equals("equilátero")) {
            return 60;
        } else {
            return Math.toDegrees(Math.acos((ladoC * ladoC - ladoA * ladoA - ladoB * ladoB) / (-2 * ladoA * ladoB)));
        }
    }

    public double calcularArea() {
        return (ladoC * altura) / 2;
    }

    public static void main(String[] args) {
        new View().setVisible(true);
    }
}
