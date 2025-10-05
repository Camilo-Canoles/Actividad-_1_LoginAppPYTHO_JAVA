/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Clases;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class Usuarios {

    private final Conector con;

    public Usuarios() {
        con = new Conector();
    }

    public boolean validarUsuario(String username, String clave) {
        String sql = "SELECT * FROM usuarios WHERE username = ? AND clave = ?";
        try (PreparedStatement ps = con.prepararStatement(sql)) {
            ps.setString(1, username);
            ps.setString(2, clave);
            ResultSet rs = ps.executeQuery();
            return rs.next();
        } catch (SQLException e) {
            System.out.println("No se pudo validar el usuario: " + e.getMessage());
            return false;
        } finally {
            con.desconectar();
        }
    }

    public void registrarUsuarios(String nombre, String apellido, String email, String username, String clave, String rol) {
        String sql = "INSERT INTO usuarios(nombre, apellido, email, username, clave, rol) VALUES (?, ?, ?, ?, ?, ?)";
        try (PreparedStatement ps = con.prepararStatement(sql)) {
            ps.setString(1, nombre);
            ps.setString(2, apellido);
            ps.setString(3, email);
            ps.setString(4, username);
            ps.setString(5, clave);
            ps.setString(6, rol);
            ps.executeUpdate();
            System.out.println("Registro de usuario completado");
        } catch (SQLException e) {
            System.out.println("Error al registrar el usuario: " + e.getMessage());
        } finally {
            con.desconectar();
        }
    }

    public ResultSet obtenerDatosUsuario(String username) {
        String sql = "SELECT nombre, apellido, email, rol FROM usuarios WHERE username = ?";
        try {
            PreparedStatement ps = con.prepararStatement(sql);
            ps.setString(1, username);
            return ps.executeQuery();
        } catch (SQLException e) {
            System.out.println("No se pudieron obtener los datos del usuario: " + e.getMessage());
            return null;
        }
    }

    public Usuario obtenerPorUsername(String username) {
        String sql = "SELECT nombre, apellido, email, rol FROM usuarios WHERE username = ?";
        try (PreparedStatement ps = con.prepararStatement(sql)) {
            ps.setString(1, username);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                String nombre = rs.getString("nombre");
                String apellido = rs.getString("apellido");
                String email = rs.getString("email");
                String rol = rs.getString("rol");
                return new Usuario(nombre, apellido, email, username, "", rol);
            }
        } catch (SQLException e) {
            System.out.println("No se pudo recuperar el usuario: " + e.getMessage());
        } finally {
            con.desconectar();
        }
        return null;
    }

    public List<Usuario> obtenerTodos() {
        List<Usuario> lista = new ArrayList<>();
        String sql = "SELECT nombre, apellido, email, username, rol FROM usuarios";

        try (PreparedStatement ps = con.prepararStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Usuario u = new Usuario(
                    rs.getString("nombre"),
                    rs.getString("apellido"),
                    rs.getString("email"),
                    rs.getString("username"),
                    "",
                    rs.getString("rol")
                );
                lista.add(u);
            }
        } catch (SQLException e) {
            System.out.println("Error al obtener usuarios: " + e.getMessage());
        } finally {
            con.desconectar();
        }

        return lista;
    }
}
