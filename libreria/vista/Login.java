package com.libreria.vista;

import javax.swing.*;
import java.awt.*;

public class Login extends JFrame {

    private JPasswordField txtPassword;
    private JRadioButton rbCliente;
    private JRadioButton rbAdmin;

    public Login() {

        setTitle("LIBRERIA NEXUS - LOGIN");
        setSize(500, 350);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JPanel panel = new JPanel();
        panel.setLayout(null);

        JLabel titulo = new JLabel("LIBRERIA NEXUS");
        titulo.setFont(new Font("Arial", Font.BOLD, 24));
        titulo.setBounds(140, 20, 250, 30);
        panel.add(titulo);

        JLabel lblUsuario = new JLabel("Seleccione Usuario:");
        lblUsuario.setBounds(50, 80, 150, 25);
        panel.add(lblUsuario);

        rbCliente = new JRadioButton("Cliente");
        rbCliente.setBounds(200, 80, 100, 25);

        rbAdmin = new JRadioButton("Administrador");
        rbAdmin.setBounds(300, 80, 120, 25);

        ButtonGroup grupo = new ButtonGroup();
        grupo.add(rbCliente);
        grupo.add(rbAdmin);

        panel.add(rbCliente);
        panel.add(rbAdmin);

        JLabel lblPassword = new JLabel("Contraseña:");
        lblPassword.setBounds(50, 140, 100, 25);
        panel.add(lblPassword);

        txtPassword = new JPasswordField();
        txtPassword.setBounds(150, 140, 200, 30);
        panel.add(txtPassword);

        JButton btnEntrar = new JButton("ENTRAR");
        btnEntrar.setBounds(170, 220, 140, 40);

        btnEntrar.addActionListener(e -> validarAcceso());

        panel.add(btnEntrar);

        add(panel);
    }

    private void validarAcceso() {

        String password = String.valueOf(txtPassword.getPassword());

        if (rbCliente.isSelected()) {

            if (password.equals("1234")) {

                JOptionPane.showMessageDialog(this,
                        "Bienvenido Cliente");

                new Menuprincipal().setVisible(true);
                dispose();

            } else {

                JOptionPane.showMessageDialog(this,
                        "Contraseña incorrecta");

            }

        } else if (rbAdmin.isSelected()) {

            if (password.equals("admin123")) {

                JOptionPane.showMessageDialog(this,
                        "Bienvenido Administrador");

                new Menuprincipal().setVisible(true);
                dispose();

            } else {

                JOptionPane.showMessageDialog(this,
                        "Contraseña incorrecta");

            }

        } else {

            JOptionPane.showMessageDialog(this,
                    "Seleccione un usuario");

        }
    }

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {
            new Login().setVisible(true);
        });

    }
}
