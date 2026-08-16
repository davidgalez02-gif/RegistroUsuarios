package prueba;

import java.sql.Connection;
import conexion.Conexion;

public class PruebaConexion {

    public static void main(String[] args) {

        Connection con = Conexion.conectar();

        if (con != null) {
            System.out.println("La conexión fue exitosa.");
        } else {
            System.out.println("No fue posible conectar.");
        }
    }
}