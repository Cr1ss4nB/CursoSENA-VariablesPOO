package actividad2.ConversorDias;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class ConversorDias extends JFrame {

    JTextField txtDias;
    JLabel lblHoras, lblMinutos, lblSegundos, lblResumen;
    JButton btnCalcular;

    public ConversorDias() {
        setTitle("Conversor de Días");
        setSize(400, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel panelPrincipal = new JPanel();
        panelPrincipal.setLayout(new BoxLayout(panelPrincipal, BoxLayout.Y_AXIS));
        panelPrincipal.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        JPanel panelEntrada = new JPanel(new FlowLayout(FlowLayout.LEFT));
        JLabel lblTitulo = new JLabel("Ingrese el número de días: ");
        lblTitulo.setFont(new Font("Arial", Font.BOLD, 14));
        txtDias = new JTextField(10);
        txtDias.setFont(new Font("Arial", Font.PLAIN, 14));
        panelEntrada.add(lblTitulo);
        panelEntrada.add(txtDias);

        btnCalcular = new JButton("Calcular");
        btnCalcular.setFont(new Font("Arial", Font.BOLD, 14));
        btnCalcular.setPreferredSize(new Dimension(120, 35));
        JPanel panelBoton = new JPanel(new FlowLayout(FlowLayout.CENTER));
        panelBoton.add(btnCalcular);

        JPanel panelResultados = new JPanel(new GridLayout(3, 1, 5, 5));
        panelResultados.setBorder(BorderFactory.createTitledBorder(
                BorderFactory.createLineBorder(Color.GRAY),
                "Conversiones"));

        lblHoras = new JLabel("Horas: ");
        lblHoras.setFont(new Font("Arial", Font.PLAIN, 13));
        lblMinutos = new JLabel("Minutos: ");
        lblMinutos.setFont(new Font("Arial", Font.PLAIN, 13));
        lblSegundos = new JLabel("Segundos: ");
        lblSegundos.setFont(new Font("Arial", Font.PLAIN, 13));

        panelResultados.add(lblHoras);
        panelResultados.add(lblMinutos);
        panelResultados.add(lblSegundos);

        JPanel panelResumen = new JPanel(new BorderLayout());
        panelResumen.setBorder(BorderFactory.createTitledBorder(
                BorderFactory.createLineBorder(Color.GRAY),
                "Resumen"));
        lblResumen = new JLabel("<html><center>-</center></html>");
        lblResumen.setFont(new Font("Arial", Font.BOLD, 12));
        lblResumen.setHorizontalAlignment(SwingConstants.CENTER);
        panelResumen.add(lblResumen, BorderLayout.CENTER);

        panelPrincipal.add(panelEntrada);
        panelPrincipal.add(Box.createVerticalStrut(10));
        panelPrincipal.add(panelBoton);
        panelPrincipal.add(Box.createVerticalStrut(15));
        panelPrincipal.add(panelResultados);
        panelPrincipal.add(Box.createVerticalStrut(10));
        panelPrincipal.add(panelResumen);

        add(panelPrincipal);

        btnCalcular.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                convertir();
            }
        });
    }

    public void convertir() {
        try {
            int dias = Integer.parseInt(txtDias.getText());

            int horas = dias * 24;
            int minutos = horas * 60;
            int segundos = minutos * 60;

            lblHoras.setText("Horas: " + horas);
            lblMinutos.setText("Minutos: " + minutos);
            lblSegundos.setText("Segundos: " + segundos);

            lblResumen.setText("<html><center>" + dias + " días tienen " +
                    horas + " horas, " + minutos + " minutos y " +
                    segundos + " segundos</center></html>");
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this,
                    "Por favor, ingrese un número válido",
                    "Error",
                    JOptionPane.ERROR_MESSAGE);
        }
    }

    public static void main(String[] args) {
        new ConversorDias().setVisible(true);
    }
}