package actividad4;

import javax.swing.JOptionPane;

public class Promedios {

    // Método para Matemáticas usando FOR
    public static double promedioMatematicas(int cantidad) {
        double suma = 0;
        for (int i = 1; i <= cantidad; i++) {
            double nota = Double.parseDouble(
                    JOptionPane.showInputDialog("Ingrese nota de Matemáticas " + i));
            suma += nota;
        }
        return suma / cantidad;
    }

    // Método para Español usando WHILE
    public static double promedioEspanol(int cantidad) {
        double suma = 0;
        int i = 1;
        while (i <= cantidad) {
            double nota = Double.parseDouble(
                    JOptionPane.showInputDialog("Ingrese nota de Español " + i));
            suma += nota;
            i++;
        }
        return suma / cantidad;
    }

    // Método para Inglés usando DO WHILE
    public static double promedioIngles(int cantidad) {
        double suma = 0;
        int i = 1;
        do {
            double nota = Double.parseDouble(
                    JOptionPane.showInputDialog("Ingrese nota de Inglés " + i));
            suma += nota;
            i++;
        } while (i <= cantidad);

        return suma / cantidad;
    }

    public static void main(String[] args) {
        new View().setVisible(true);
    }
}
