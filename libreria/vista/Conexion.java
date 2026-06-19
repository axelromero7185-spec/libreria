package com.libreria.vista;

import javax.swing.JOptionPane;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Conexion {

    private final String url =
        "jdbc:sqlserver://localhost\\MSSQLSERVER01;databaseName=LibreriaDB;encrypt=true;trustServerCertificate=true;";

    private final String user = "sa";
    private final String password = "hola";

    public Connection getConexion() {

        Connection con = null;

        try {

            con = DriverManager.getConnection(url, user, password);

            JOptionPane.showMessageDialog(null,
                    "Conexión exitosa");

        } catch (SQLException e) {

            JOptionPane.showMessageDialog(null,
                    "Error SQL:\n" + e.getMessage());

            e.printStackTrace();

        }

        return con;
   
    }
    
}