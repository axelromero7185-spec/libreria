package com.libreria.vista;

import javax.swing.*;
import java.awt.*;

public class Menuprincipal extends JFrame {

    public Menuprincipal() {

        setTitle("LIBRERIA NEXUS");
        setSize(900, 650);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JPanel panel = new JPanel();
        panel.setLayout(null);

        // TITULO
        JLabel titulo = new JLabel("LIBRERIA NEXUS");
        titulo.setFont(new Font("Arial", Font.BOLD, 30));
        titulo.setBounds(280, 20, 400, 40);
        panel.add(titulo);

        // PRIMERA FILA
        JButton btnProductos = new JButton("REGISTRAR PRODUCTOS");
        btnProductos.setBounds(100, 120, 250, 60);

        btnProductos.addActionListener(e -> {
            new FrmProductos().setVisible(true);
        });

        panel.add(btnProductos);
        JButton btnClientes = new JButton("REGISTRAR CLIENTES");

        btnClientes.addActionListener(e -> {
            new Frmclientes().setVisible(true);
        });

        btnClientes.setBounds(500, 120, 250, 60);
        panel.add(btnClientes);
        
        // SEGUNDA FILA
        JButton btnVentas = new JButton("REALIZAR VENTAS");
        btnVentas.setBounds(100, 220, 250, 60);
        panel.add(btnVentas);
        btnVentas.addActionListener(e -> {
            new FrmVentas().setVisible(true);
        });

        JButton btnFactura = new JButton("GENERAR FACTURA");      
        btnFactura.addActionListener(e -> {
            new FrmFactura().setVisible(true);
        });
        
        btnFactura.setBounds(500, 220, 250, 60);
        panel.add(btnFactura);

        // TERCERA FILA
        JButton btnHistVentas = new JButton("HISTORIAL DE VENTAS");
        btnHistVentas.setBounds(100, 320, 250, 60);
        panel.add(btnHistVentas);

        JButton btnHistCompras = new JButton("HISTORIAL DE COMPRAS");
        btnHistCompras.setBounds(500, 320, 250, 60);
        panel.add(btnHistCompras);

        // BOTON SALIR
        JButton btnSalir = new JButton("SALIR");
        btnSalir.setBounds(350, 450, 180, 50);

        btnSalir.addActionListener(e -> System.exit(0));

        panel.add(btnSalir);

        add(panel);
    }

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {
            new Menuprincipal().setVisible(true);
        });

    }
}