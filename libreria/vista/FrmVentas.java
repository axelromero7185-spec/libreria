package com.libreria.vista;

import javax.swing.*;
import java.sql.Connection;
import java.sql.PreparedStatement;

public class FrmVentas extends JFrame {

    private JTextField txtCliente;
    private JTextField txtProducto;
    private JTextField txtCantidad;
    private JTextField txtTotal;

    public FrmVentas() {

        setTitle("REALIZAR VENTAS");
        setSize(600,500);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JPanel panel = new JPanel();
        panel.setLayout(null);

        JLabel titulo = new JLabel("REALIZAR VENTAS");
        titulo.setBounds(240,20,200,30);
        panel.add(titulo);

        JLabel lblCliente = new JLabel("ID Cliente:");
        lblCliente.setBounds(50,80,100,25);
        panel.add(lblCliente);

        txtCliente = new JTextField();
        txtCliente.setBounds(180,80,250,25);
        panel.add(txtCliente);

        JLabel lblProducto = new JLabel("ID Producto:");
        lblProducto.setBounds(50,130,100,25);
        panel.add(lblProducto);

        txtProducto = new JTextField();
        txtProducto.setBounds(180,130,250,25);
        panel.add(txtProducto);

        JLabel lblCantidad = new JLabel("Cantidad:");
        lblCantidad.setBounds(50,180,100,25);
        panel.add(lblCantidad);

        txtCantidad = new JTextField();
        txtCantidad.setBounds(180,180,250,25);
        panel.add(txtCantidad);

        JLabel lblTotal = new JLabel("Total:");
        lblTotal.setBounds(50,230,100,25);
        panel.add(lblTotal);

        txtTotal = new JTextField();
        txtTotal.setBounds(180,230,250,25);
        panel.add(txtTotal);

        JButton btnGuardar = new JButton("GUARDAR");
        btnGuardar.setBounds(60,320,120,40);

        btnGuardar.addActionListener(e -> {

            try {

                Conexion cn = new Conexion();
                Connection con = cn.getConexion();

                String sql =
                		"INSERT INTO ventas(id_clie,total) VALUES(?,?)";

                PreparedStatement ps = con.prepareStatement(sql);

                ps.setInt(1, Integer.parseInt(txtCliente.getText()));
                ps.setDouble(2, Double.parseDouble(txtTotal.getText()));

                ps.executeUpdate();

                JOptionPane.showMessageDialog(null,
                        "Venta guardada correctamente");

            } catch (Exception ex) {

                JOptionPane.showMessageDialog(null,
                        "Error: " + ex.getMessage());

            }

        });

        panel.add(btnGuardar);

        JButton btnLimpiar = new JButton("LIMPIAR");
        btnLimpiar.setBounds(230,320,120,40);

        btnLimpiar.addActionListener(e -> {

            txtCliente.setText("");
            txtProducto.setText("");
            txtCantidad.setText("");
            txtTotal.setText("");

        });

        panel.add(btnLimpiar);

        JButton btnSalir = new JButton("SALIR");
        btnSalir.setBounds(400,320,120,40);

        btnSalir.addActionListener(e -> dispose());

        panel.add(btnSalir);

        add(panel);
    }

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {
            new FrmVentas().setVisible(true);
        });

    }
}