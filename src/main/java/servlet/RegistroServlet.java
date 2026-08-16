package servlet;

import java.io.IOException;

import dao.UsuarioDAO;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import modelo.Usuario;

@WebServlet("/RegistroServlet")
public class RegistroServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
    	
    	request.setCharacterEncoding("UTF-8");
    	response.setContentType("text/html;charset=UTF-8");
    	response.setCharacterEncoding("UTF-8");

        String documento = request.getParameter("documento");
        String nombres = request.getParameter("nombres");
        String apellidos = request.getParameter("apellidos");
        String correo = request.getParameter("correo");
        String telefono = request.getParameter("telefono");
        String nombreUsuario = request.getParameter("usuario");
        String password = request.getParameter("password");

        Usuario usuario = new Usuario();
        usuario.setDocumento(documento);
        usuario.setNombres(nombres);
        usuario.setApellidos(apellidos);
        usuario.setCorreo(correo);
        usuario.setTelefono(telefono);
        usuario.setUsuario(nombreUsuario);
        usuario.setPassword(password);

        UsuarioDAO dao = new UsuarioDAO();

        // Validar si el documento o el correo ya existen
        String resultado = dao.validarUsuario(documento, correo, nombreUsuario);

        if (resultado.equals("documento")) {

            response.getWriter().println("El documento ya se encuentra registrado.");

        } else if (resultado.equals("correo")) {

            response.getWriter().println("El correo electrónico ya se encuentra registrado.");
            
        } else if (resultado.equals("usuario")) {

            response.getWriter().println("El nombre de usuario ya se encuentra registrado.");

        } else if (resultado.equals("error")) {

            response.getWriter().println("Error al conectar con la base de datos.");

        } else {

            if (dao.registrarUsuario(usuario)) {

                response.getWriter().println("Usuario registrado correctamente.");

            } else {

                response.getWriter().println("Error al registrar usuario.");

            }
        }
    }
}