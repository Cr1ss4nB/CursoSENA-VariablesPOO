package actividad4;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class View extends JFrame {

    JComboBox<String> comboMateria;
    JTextField txtCantidad;
    JButton btnCalcular;
    JTextArea txtResultado;

    public View() {
        setTitle("Cálculo de Promedios");
        setSize(500, 350);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(15, 15));

        JPanel panelFormulario = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        gbc.gridx = 0;
        gbc.gridy = 0;
        panelFormulario.add(new JLabel("Materia:"), gbc);

        gbc.gridx = 1;
        comboMateria = new JComboBox<>(new String[] { "Matemáticas", "Español", "Inglés" });
        panelFormulario.add(comboMateria, gbc);

        gbc.gridx = 0;
        gbc.gridy = 1;
        panelFormulario.add(new JLabel("Cantidad de estudiantes:"), gbc);

        gbc.gridx = 1;
        txtCantidad = new JTextField(15);
        panelFormulario.add(txtCantidad, gbc);

        gbc.gridx = 0;
        gbc.gridy = 2;
        gbc.gridwidth = 2;
        gbc.anchor = GridBagConstraints.CENTER;
        btnCalcular = new JButton("Calcular Promedio");
        panelFormulario.add(btnCalcular, gbc);

        add(panelFormulario, BorderLayout.NORTH);

        JPanel panelResultado = new JPanel(new BorderLayout(5, 5));
        panelResultado.setBorder(BorderFactory.createEmptyBorder(0, 15, 15, 15));
        
        panelResultado.add(new JLabel("Resultado:"), BorderLayout.NORTH);
        
        txtResultado = new JTextArea(5, 30);
        txtResultado.setEditable(false);
        txtResultado.setLineWrap(true);
        txtResultado.setWrapStyleWord(true);
        JScrollPane scroll = new JScrollPane(txtResultado);
        panelResultado.add(scroll, BorderLayout.CENTER);

        add(panelResultado, BorderLayout.CENTER);

        btnCalcular.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                calcular();
            }
        });
    }

    // Método switch para calcular el promedio según la materia seleccionada
    public void calcular() {
        int cantidad = Integer.parseInt(txtCantidad.getText());
        
        if (cantidad <= 0) {
            JOptionPane.showMessageDialog(this, "Ingrese una cantidad válida (mayor a 0)");
            return;
        }
        
        String materia = comboMateria.getSelectedItem().toString();
        double promedio = 0;

        switch (materia) {
            case "Matemáticas":
                promedio = Promedios.promedioMatematicas(cantidad);
                break;
            case "Español":
                promedio = Promedios.promedioEspanol(cantidad);
                break;
            case "Inglés":
                promedio = Promedios.promedioIngles(cantidad);
                break;
        }

        String ciclo = "";
        switch (materia) {
            case "Matemáticas":
                ciclo = "FOR";
                break;
            case "Español":
                ciclo = "WHILE";
                break;
            case "Inglés":
                ciclo = "DO-WHILE";
                break;
        }
        
        txtResultado.setText(
            "Materia: " + materia + "\n" +
            "Estudiantes: " + cantidad + "\n" +
            "Ciclo: " + ciclo + "\n" +
            "Promedio: " + String.format("%.2f", promedio)
        );
        
        JOptionPane.showMessageDialog(this,
            "Promedio de " + materia + ": " + String.format("%.2f", promedio),
            "Resultado",
            JOptionPane.INFORMATION_MESSAGE);
    }
}
