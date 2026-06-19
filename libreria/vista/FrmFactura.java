package com.libreria.vista;

import javax.swing.*;

public class FrmFactura extends JFrame {

    private JTextField txtCliente;
    private JTextField txtTotal;

    public FrmFactura() {

        setTitle("GENERAR FACTURA");
        setSize(600,400);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JPanel panel = new JPanel();
        panel.setLayout(null);

        JLabel titulo = new JLabel("GENERAR FACTURA");
        titulo.setBounds(220,20,200,30);
        panel.add(titulo);

        JLabel lblCliente = new JLabel("Cliente:");
        lblCliente.setBounds(50,80,100,25);
        panel.add(lblCliente);

        txtCliente = new JTextField();
        txtCliente.setBounds(180,80,250,25);
        panel.add(txtCliente);

        JLabel lblTotal = new JLabel("Total:");
        lblTotal.setBounds(50,140,100,25);
        panel.add(lblTotal);

        txtTotal = new JTextField();
        txtTotal.setBounds(180,140,250,25);
        panel.add(txtTotal);

        JButton btnGenerar = new JButton("GENERAR");
        btnGenerar.setBounds(50,250,140,40);

        btnGenerar.addActionListener(e -> {

            String factura =
                    "================================\n" +
                    "       LIBRERIA NEXUS\n" +
                    "================================\n\n" +
                    "Cliente: " + txtCliente.getText() + "\n" +
                    "Total: C$ " + txtTotal.getText() + "\n\n" +
                    "Gracias por su compra\n" +
                    "================================";

            JOptionPane.showMessageDialog(null, factura);

        });

        panel.add(btnGenerar);

        JButton btnLimpiar = new JButton("LIMPIAR");
        btnLimpiar.setBounds(220,250,140,40);

        btnLimpiar.addActionListener(e -> {

            txtCliente.setText("");
            txtTotal.setText("");

        });

        panel.add(btnLimpiar);

        JButton btnSalir = new JButton("SALIR");
        btnSalir.setBounds(390,250,140,40);

        btnSalir.addActionListener(e -> dispose());

        panel.add(btnSalir);

        add(panel);
    }

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {
            new FrmFactura().setVisible(true);
        });

    }
}