
package conexion;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 *
 * @author richy
 */
public class Conexion {
        Connection con;

    public Connection conectar() {

        try {

    String url="jdbc:mysql://localhost:3306/consultorio_vision_vida";
    String user="root";
    String password="1052413837";

            con = DriverManager.getConnection(url, user, password);

            System.out.println("Conexión exitosa");

        } catch (SQLException e) {

            System.out.println("Error de conexión: " + e);

        }

        return con;
    }
    }

