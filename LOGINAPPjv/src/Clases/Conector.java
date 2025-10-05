/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Clases;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class Conector {

    private static final String URL = "jdbc:mysql://localhost:3306/loginjavapp1";
    private static final String USER = "root";
    private static final String PASSWORD = "";

    private Connection conexion;

    public Connection conectar() {
        try {
            if (conexion == null || conexion.isClosed()) {
                conexion = DriverManager.getConnection(URL, USER, PASSWORD);
                System.out.println("");
            }
        } catch (SQLException e) {
            System.out.println("No se pudo conectar a la base de datos: " + e.getMessage());
        }
        return conexion;
    }

    public PreparedStatement prepararStatement(String sql) throws SQLException {
        Connection conn = conectar();
        if (conn == null) {
            throw new SQLException("Falló la conexión con el servidor de base de datos");
        }
        return conn.prepareStatement(sql);
    }

    public ResultSet ejecutarConsulta(PreparedStatement ps) throws SQLException {
        return ps.executeQuery();
    }

    public int ejecutarUpdate(PreparedStatement ps) throws SQLException {
        return ps.executeUpdate();
    }

    public void desconectar() {
        try {
            if (conexion != null && !conexion.isClosed()) {
                conexion.close();
                System.out.println("");
            }
        } catch (SQLException e) {
            System.out.println("Problema al cerrar la conexión: " + e.getMessage());
        }
    }
}
