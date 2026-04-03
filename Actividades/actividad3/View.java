package actividad3;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class View extends JFrame {

    private JTextField txtLadoA, txtLadoB, txtLadoC, txtAltura;
    private JButton btnCalcular;
    private JTextArea txtResultado;

    public View() {
        setTitle("Calculadora de Triángulos");
        setSize(500, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));

        JPanel panelEntrada = new JPanel(new GridLayout(5, 2, 5, 5));
        panelEntrada.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        panelEntrada.add(new JLabel("Lado A:"));
        txtLadoA = new JTextField();
        panelEntrada.add(txtLadoA);

        panelEntrada.add(new JLabel("Lado B:"));
        txtLadoB = new JTextField();
        panelEntrada.add(txtLadoB);

        panelEntrada.add(new JLabel("Lado C (base):"));
        txtLadoC = new JTextField();
        panelEntrada.add(txtLadoC);

        panelEntrada.add(new JLabel("Altura:"));
        txtAltura = new JTextField();
        panelEntrada.add(txtAltura);

        btnCalcular = new JButton("Calcular");
        panelEntrada.add(new JLabel(""));
        panelEntrada.add(btnCalcular);

        add(panelEntrada, BorderLayout.NORTH);

        JPanel panelResultado = new JPanel(new BorderLayout());
        panelResultado.setBorder(BorderFactory.createTitledBorder("Resultados"));
        
        txtResultado = new JTextArea();
        txtResultado.setEditable(false);
        txtResultado.setFont(new Font("Monospaced", Font.PLAIN, 12));
        JScrollPane scrollPane = new JScrollPane(txtResultado);
        panelResultado.add(scrollPane, BorderLayout.CENTER);

        add(panelResultado, BorderLayout.CENTER);

        btnCalcular.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                calcularTriangulo();
            }
        });
    }

    private void calcularTriangulo() {
        try {
            double a = Double.parseDouble(txtLadoA.getText());
            double b = Double.parseDouble(txtLadoB.getText());
            double c = Double.parseDouble(txtLadoC.getText());
            double h = Double.parseDouble(txtAltura.getText());

            Triangulo triangulo = new Triangulo(a, b, c, h);
            StringBuilder resultado = new StringBuilder();

            String tipo = triangulo.determinarTipo();
            resultado.append("El triángulo es ").append(tipo.toUpperCase()).append("\n\n");

            double angA = triangulo.calcularAnguloA();
            double angB = triangulo.calcularAnguloB();
            double angC = triangulo.calcularAnguloC();
            double area = triangulo.calcularArea();

            resultado.append(String.format("Ángulo A: %.2f°\n", angA));
            resultado.append(String.format("Ángulo B: %.2f°\n", angB));
            resultado.append(String.format("Ángulo C: %.2f°\n\n", angC));
            resultado.append(String.format("Área del triángulo: %.2f", area));

            txtResultado.setText(resultado.toString());

        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, 
                "Por favor ingrese valores numéricos válidos", 
                "Error de entrada", 
                JOptionPane.ERROR_MESSAGE);
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, 
                "Error al calcular: " + ex.getMessage(), 
                "Error", 
                JOptionPane.ERROR_MESSAGE);
        }
    }

}
