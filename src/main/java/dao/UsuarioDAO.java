package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import conexion.Conexion;
import modelo.Usuario;

public class UsuarioDAO {

    // Método para registrar un usuario
    public boolean registrarUsuario(Usuario usuario) {

        String sql = "INSERT INTO usuarios "
                + "(documento, nombres, apellidos, correo, telefono, usuario, password) "
                + "VALUES (?, ?, ?, ?, ?, ?, ?)";

        try {

            Connection con = Conexion.conectar();

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, usuario.getDocumento());
            ps.setString(2, usuario.getNombres());
            ps.setString(3, usuario.getApellidos());
            ps.setString(4, usuario.getCorreo());
            ps.setString(5, usuario.getTelefono());
            ps.setString(6, usuario.getUsuario());
            ps.setString(7, usuario.getPassword());

            ps.executeUpdate();

            ps.close();
            con.close();

            return true;

        } catch (Exception e) {

            e.printStackTrace();
            return false;

        }
    }

    // Método para verificar si ya existe el documento, correo o usuario
    public String validarUsuario(String documento, String correo, String usuario) {

        try {

            Connection con = Conexion.conectar();

            // Validar documento
            String sqlDocumento =
                    "SELECT documento FROM usuarios WHERE documento = ?";

            PreparedStatement psDocumento =
                    con.prepareStatement(sqlDocumento);

            psDocumento.setString(1, documento);

            ResultSet rsDocumento =
                    psDocumento.executeQuery();

            if (rsDocumento.next()) {

                rsDocumento.close();
                psDocumento.close();
                con.close();

                return "documento";
            }

            rsDocumento.close();
            psDocumento.close();

            // Validar correo
            String sqlCorreo =
                    "SELECT correo FROM usuarios WHERE correo = ?";

            PreparedStatement psCorreo =
                    con.prepareStatement(sqlCorreo);

            psCorreo.setString(1, correo);

            ResultSet rsCorreo =
                    psCorreo.executeQuery();

            if (rsCorreo.next()) {

                rsCorreo.close();
                psCorreo.close();
                con.close();

                return "correo";
            }

            rsCorreo.close();
            psCorreo.close();

            // Validar usuario
            String sqlUsuario =
                    "SELECT usuario FROM usuarios WHERE usuario = ?";

            PreparedStatement psUsuario =
                    con.prepareStatement(sqlUsuario);

            psUsuario.setString(1, usuario);

            ResultSet rsUsuario =
                    psUsuario.executeQuery();

            if (rsUsuario.next()) {

                rsUsuario.close();
                psUsuario.close();
                con.close();

                return "usuario";
            }

            rsUsuario.close();
            psUsuario.close();
            con.close();

            return "";

        } catch (Exception e) {

            e.printStackTrace();
            return "error";

        }
    }

    // Método para autenticar un usuario
    public boolean autenticarUsuario(String usuario, String password) {

        String sql =
                "SELECT usuario FROM usuarios "
                + "WHERE usuario = ? AND password = ?";

        try {

            Connection con = Conexion.conectar();

            PreparedStatement ps =
                    con.prepareStatement(sql);

            ps.setString(1, usuario);
            ps.setString(2, password);

            ResultSet rs =
                    ps.executeQuery();

            boolean autenticado = rs.next();

            rs.close();
            ps.close();
            con.close();

            return autenticado;

        } catch (Exception e) {

            e.printStackTrace();
            return false;

        }
    }
}