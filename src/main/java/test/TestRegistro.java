package test;

import dao.UsuarioDAO;
import modelo.Usuario;

public class TestRegistro {

    public static void main(String[] args) {

        Usuario usuario = new Usuario();

        usuario.setDocumento("123456789");
        usuario.setNombres("David");
        usuario.setApellidos("Galez");
        usuario.setCorreo("david@email.com");
        usuario.setTelefono("3001234567");

        UsuarioDAO dao = new UsuarioDAO();

        if (dao.registrarUsuario(usuario)) {
            System.out.println("Usuario registrado correctamente.");
        } else {
            System.out.println("Error al registrar el usuario.");
        }
    }
}