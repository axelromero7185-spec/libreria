package com.libreria.vista;

import javax.swing.*;
import java.sql.Connection;
import java.sql.PreparedStatement;

public class Frmclientes extends JFrame {

    private JTextField txtNombre;
    private JTextField txtTelefono;
    private JTextField txtDireccion;

    public Frmclientes() {

        setTitle("REGISTRO DE CLIENTES");
        setSize(600,450);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JPanel panel = new JPanel();
        panel.setLayout(null);

        JLabel titulo = new JLabel("REGISTRO DE CLIENTES");
        titulo.setBounds(220,20,200,30);
        panel.add(titulo);

        JLabel lblNombre = new JLabel("Nombre:");
        lblNombre.setBounds(50,80,100,25);
        panel.add(lblNombre);

        txtNombre = new JTextField();
        txtNombre.setBounds(180,80,250,25);
        panel.add(txtNombre);

        JLabel lblTelefono = new JLabel("Telefono:");
        lblTelefono.setBounds(50,130,100,25);
        panel.add(lblTelefono);

        txtTelefono = new JTextField();
        txtTelefono.setBounds(180,130,250,25);
        panel.add(txtTelefono);

        JLabel lblDireccion = new JLabel("Direccion:");
        lblDireccion.setBounds(50,180,100,25);
        panel.add(lblDireccion);

        txtDireccion = new JTextField();
        txtDireccion.setBounds(180,180,250,25);
        panel.add(txtDireccion);

        JButton btnGuardar = new JButton("GUARDAR");
        btnGuardar.setBounds(60,280,120,40);

        btnGuardar.addActionListener(e -> {

            try {

                Conexion cn = new Conexion();
                Connection con = cn.getConexion();

                String sql =
                "INSERT INTO cliente(nombre,telefono,direccion) VALUES(?,?,?)";

                PreparedStatement ps = con.prepareStatement(sql);

                ps.setString(1, txtNombre.getText());
                ps.setString(2, txtTelefono.getText());
                ps.setString(3, txtDireccion.getText());

                ps.executeUpdate();

                JOptionPane.showMessageDialog(null,
                        "Cliente guardado correctamente");

            } catch (Exception ex) {

                JOptionPane.showMessageDialog(null,
                        "Error: " + ex.getMessage());

            }

        });

        panel.add(btnGuardar);

        JButton btnLimpiar = new JButton("LIMPIAR");
        btnLimpiar.setBounds(230,280,120,40);

        btnLimpiar.addActionListener(e -> {

            txtNombre.setText("");
            txtTelefono.setText("");
            txtDireccion.setText("");
         });

        panel.add(btnLimpiar);

        JButton btnSalir = new JButton("SALIR");
        btnSalir.setBounds(400,280,120,40);

        btnSalir.addActionListener(e -> dispose());

        panel.add(btnSalir);

        add(panel);
        }

        public static void main(String[] args) {

            SwingUtilities.invokeLater(() -> {
                new Frmclientes().setVisible(true);
            });

        }

        }