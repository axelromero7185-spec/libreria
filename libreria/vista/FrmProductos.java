package com.libreria.vista;

import javax.swing.*;
import java.sql.Connection;
import java.sql.PreparedStatement;
import javax.swing.JOptionPane;

public class FrmProductos extends JFrame {
	private JTextField txtNombre;
	private JTextField txtPrecioCompra;
	private JTextField txtPrecioVenta;
	private JTextField txtStockActual;
	private JTextField txtStockMinimo;
	private JTextField txtCodigo;
	private JTextField txtCategoria;

    public FrmProductos() {
    	
        setTitle("REGISTRO DE PRODUCTOS");
        setSize(700, 600);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JPanel panel = new JPanel();
        panel.setLayout(null);

        JLabel titulo = new JLabel("REGISTRO DE PRODUCTOS");
        titulo.setBounds(250, 20, 250, 30);
        panel.add(titulo);

        JLabel lblNombre = new JLabel("Nombre:");
        lblNombre.setBounds(50, 80, 120, 25);
        panel.add(lblNombre);

        txtNombre = new JTextField();
        txtNombre.setBounds(200, 80, 250, 25);
        panel.add(txtNombre);

        JLabel lblPrecioCompra = new JLabel("Precio Compra:");
        lblPrecioCompra.setBounds(50, 120, 120, 25);
        panel.add(lblPrecioCompra);

        txtPrecioCompra = new JTextField();
        txtPrecioCompra.setBounds(200, 120, 250, 25);
        panel.add(txtPrecioCompra);

        JLabel lblPrecioVenta = new JLabel("Precio Venta:");
        lblPrecioVenta.setBounds(50, 160, 120, 25);
        panel.add(lblPrecioVenta);

        txtPrecioVenta = new JTextField();
        txtPrecioVenta.setBounds(200, 160, 250, 25);
        panel.add(txtPrecioVenta);

        JLabel lblStockActual = new JLabel("Stock Actual:");
        lblStockActual.setBounds(50, 200, 120, 25);
        panel.add(lblStockActual);

        txtStockActual = new JTextField();
        txtStockActual.setBounds(200, 200, 250, 25);
        panel.add(txtStockActual);

        JLabel lblStockMinimo = new JLabel("Stock Minimo:");
        lblStockMinimo.setBounds(50, 240, 120, 25);
        panel.add(lblStockMinimo);

        txtStockMinimo = new JTextField();
        txtStockMinimo.setBounds(200, 240, 250, 25);
        panel.add(txtStockMinimo);

        JLabel lblCodigo = new JLabel("Codigo Barras:");
        lblCodigo.setBounds(50, 280, 120, 25);
        panel.add(lblCodigo);

        txtCodigo = new JTextField();
        txtCodigo.setBounds(200, 280, 250, 25);
        panel.add(txtCodigo);

        JLabel lblCategoria = new JLabel("ID Categoria:");
        lblCategoria.setBounds(50, 320, 120, 25);
        panel.add(lblCategoria);

        txtCategoria = new JTextField();
        txtCategoria.setBounds(200, 320, 250, 25);
        panel.add(txtCategoria);

        JButton btnGuardar = new JButton("GUARDAR");
        btnGuardar.setBounds(80, 420, 150, 40);

        btnGuardar.addActionListener(e -> {

            try {

                Conexion cn = new Conexion();
                Connection con = cn.getConexion();

                String sql =
                "INSERT INTO producto(nombre, precio_compra, precio_venta, stock_actual, stock_minimo, id_categoria, codigo_barras) VALUES (?,?,?,?,?,?,?)";

                PreparedStatement ps = con.prepareStatement(sql);

                ps.setString(1, txtNombre.getText());
                ps.setDouble(2, Double.parseDouble(txtPrecioCompra.getText()));
                ps.setDouble(3, Double.parseDouble(txtPrecioVenta.getText()));
                ps.setInt(4, Integer.parseInt(txtStockActual.getText()));
                ps.setInt(5, Integer.parseInt(txtStockMinimo.getText()));
                ps.setInt(6, Integer.parseInt(txtCategoria.getText()));
                ps.setString(7, txtCodigo.getText());

                ps.executeUpdate();

                JOptionPane.showMessageDialog(null,
                        "Producto guardado correctamente");

            } catch (Exception ex) {

                JOptionPane.showMessageDialog(null,
                        "Error: " + ex.getMessage());

            }

        });

        panel.add(btnGuardar);

        JButton btnLimpiar = new JButton("LIMPIAR");
        btnLimpiar.setBounds(270, 420, 150, 40);

        btnLimpiar.addActionListener(e -> {

            txtNombre.setText("");
            txtPrecioCompra.setText("");
            txtPrecioVenta.setText("");
            txtStockActual.setText("");
            txtStockMinimo.setText("");
            txtCodigo.setText("");
            txtCategoria.setText("");

        });

        panel.add(btnLimpiar);

        JButton btnSalir = new JButton("SALIR");
        btnSalir.setBounds(460, 420, 150, 40);

        btnSalir.addActionListener(e -> dispose());

        panel.add(btnSalir);

        add(panel);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new FrmProductos().setVisible(true);
        });
    }
}