import javax.swing.*;
import java.awt.event.*;
import java.awt.*;

public class JButtonTest {

    public static void main(String[] args) {
        JFrame frame = new JFrame("Ejercicio Preliminar ");
        JButton boton = new JButton("Presionar");
        JLabel etiqueta = new JLabel(" ");
        etiqueta.setHorizontalAlignment(SwingConstants.CENTER);
        

        boton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                etiqueta.setText("El boton ha sido presionado");
            }
        });

        frame.setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridx = 0;
        gbc.insets = new Insets(10, 10, 10, 10);
        
        gbc.gridy = 0;
        frame.add(etiqueta, gbc);
        
        gbc.gridy = 1;
        frame.add(boton, gbc);

        frame.setSize(300, 150);
        frame.setLocationRelativeTo(null);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
    }
}
