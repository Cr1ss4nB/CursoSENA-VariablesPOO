package actividad2.Factura;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.text.DecimalFormat;

public class FacturaCompra extends JFrame {

    JTextField txtCliente;
    JTextField txtProducto1, txtValor1, txtCantidad1;
    JTextField txtProducto2, txtValor2, txtCantidad2;
    JTextField txtProducto3, txtValor3, txtCantidad3;
    JButton btnCalcular;
    JLabel lblTotal1, lblTotal2, lblTotal3, lblResumen;
    DecimalFormat formato = new DecimalFormat("#,###.00");

    public FacturaCompra() {
        setTitle("Factura de Compra");
        setSize(500, 550);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel panelPrincipal = new JPanel();
        panelPrincipal.setLayout(new BoxLayout(panelPrincipal, BoxLayout.Y_AXIS));
        panelPrincipal.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        JPanel panelCliente = new JPanel(new FlowLayout(FlowLayout.LEFT));
        panelCliente.setBorder(BorderFactory.createTitledBorder("Información del Cliente"));
        JLabel lblCliente = new JLabel("Nombre completo: ");
        lblCliente.setFont(new Font("Arial", Font.BOLD, 12));
        txtCliente = new JTextField(25);
        txtCliente.setFont(new Font("Arial", Font.PLAIN, 12));
        panelCliente.add(lblCliente);
        panelCliente.add(txtCliente);

        JPanel panelProductos = new JPanel(new GridLayout(4, 4, 8, 8));
        panelProductos.setBorder(BorderFactory.createTitledBorder("Productos"));

        panelProductos.add(new JLabel(""));
        JLabel lblNombre = new JLabel("Nombre del Producto");
        lblNombre.setFont(new Font("Arial", Font.BOLD, 11));
        panelProductos.add(lblNombre);
        JLabel lblValor = new JLabel("Valor Unitario");
        lblValor.setFont(new Font("Arial", Font.BOLD, 11));
        panelProductos.add(lblValor);
        JLabel lblCantidad = new JLabel("Cantidad");
        lblCantidad.setFont(new Font("Arial", Font.BOLD, 11));
        panelProductos.add(lblCantidad);

        JLabel lbl1 = new JLabel("Producto 1:");
        lbl1.setFont(new Font("Arial", Font.BOLD, 11));
        panelProductos.add(lbl1);
        txtProducto1 = new JTextField(12);
        panelProductos.add(txtProducto1);
        txtValor1 = new JTextField(8);
        panelProductos.add(txtValor1);
        txtCantidad1 = new JTextField(5);
        panelProductos.add(txtCantidad1);

        JLabel lbl2 = new JLabel("Producto 2:");
        lbl2.setFont(new Font("Arial", Font.BOLD, 11));
        panelProductos.add(lbl2);
        txtProducto2 = new JTextField(12);
        panelProductos.add(txtProducto2);
        txtValor2 = new JTextField(8);
        panelProductos.add(txtValor2);
        txtCantidad2 = new JTextField(5);
        panelProductos.add(txtCantidad2);

        JLabel lbl3 = new JLabel("Producto 3:");
        lbl3.setFont(new Font("Arial", Font.BOLD, 11));
        panelProductos.add(lbl3);
        txtProducto3 = new JTextField(12);
        panelProductos.add(txtProducto3);
        txtValor3 = new JTextField(8);
        panelProductos.add(txtValor3);
        txtCantidad3 = new JTextField(5);
        panelProductos.add(txtCantidad3);

        btnCalcular = new JButton("Generar Factura");
        btnCalcular.setFont(new Font("Arial", Font.BOLD, 14));
        btnCalcular.setPreferredSize(new Dimension(150, 35));
        JPanel panelBoton = new JPanel(new FlowLayout(FlowLayout.CENTER));
        panelBoton.add(btnCalcular);

        JPanel panelTotales = new JPanel(new GridLayout(3, 1, 5, 5));
        panelTotales.setBorder(BorderFactory.createTitledBorder("Total por Producto"));

        lblTotal1 = new JLabel("Producto 1: ");
        lblTotal1.setFont(new Font("Arial", Font.PLAIN, 12));
        lblTotal2 = new JLabel("Producto 2: ");
        lblTotal2.setFont(new Font("Arial", Font.PLAIN, 12));
        lblTotal3 = new JLabel("Producto 3: ");
        lblTotal3.setFont(new Font("Arial", Font.PLAIN, 12));

        panelTotales.add(lblTotal1);
        panelTotales.add(lblTotal2);
        panelTotales.add(lblTotal3);

        JPanel panelResumen = new JPanel(new BorderLayout());
        panelResumen.setBorder(BorderFactory.createTitledBorder("Total de la Compra"));
        lblResumen = new JLabel("<html><center>-</center></html>");
        lblResumen.setFont(new Font("Arial", Font.BOLD, 13));
        lblResumen.setHorizontalAlignment(SwingConstants.CENTER);
        panelResumen.add(lblResumen, BorderLayout.CENTER);

        panelPrincipal.add(panelCliente);
        panelPrincipal.add(Box.createVerticalStrut(10));
        panelPrincipal.add(panelProductos);
        panelPrincipal.add(Box.createVerticalStrut(10));
        panelPrincipal.add(panelBoton);
        panelPrincipal.add(Box.createVerticalStrut(10));
        panelPrincipal.add(panelTotales);
        panelPrincipal.add(Box.createVerticalStrut(10));
        panelPrincipal.add(panelResumen);

        add(panelPrincipal);

        btnCalcular.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                calcularFactura();
            }
        });
    }

    public void calcularFactura() {
        try {
            String nombreCliente = txtCliente.getText().trim();

            if (nombreCliente.isEmpty()) {
                JOptionPane.showMessageDialog(this,
                        "Por favor, ingrese el nombre del cliente",
                        "Error",
                        JOptionPane.ERROR_MESSAGE);
                return;
            }

            double valor1 = Double.parseDouble(txtValor1.getText());
            int cantidad1 = Integer.parseInt(txtCantidad1.getText());
            double total1 = valor1 * cantidad1;

            double valor2 = Double.parseDouble(txtValor2.getText());
            int cantidad2 = Integer.parseInt(txtCantidad2.getText());
            double total2 = valor2 * cantidad2;

            double valor3 = Double.parseDouble(txtValor3.getText());
            int cantidad3 = Integer.parseInt(txtCantidad3.getText());
            double total3 = valor3 * cantidad3;

            double totalGeneral = total1 + total2 + total3;

            lblTotal1.setText(txtProducto1.getText() + ": $" + formato.format(total1));
            lblTotal2.setText(txtProducto2.getText() + ": $" + formato.format(total2));
            lblTotal3.setText(txtProducto3.getText() + ": $" + formato.format(total3));

            lblResumen.setText("<html><center>Señor(a) " + nombreCliente +
                    "<br>El total de su compra es $" + formato.format(totalGeneral) +
                    "</center></html>");

        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this,
                    "Por favor, ingrese valores numéricos válidos en los campos de valor y cantidad",
                    "Error",
                    JOptionPane.ERROR_MESSAGE);
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            public void run() {
                new FacturaCompra().setVisible(true);
            }
        });
    }
}
