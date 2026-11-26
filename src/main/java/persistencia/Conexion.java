package persistencia;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Conexion {
    private static final String URL = "jdbc:mysql://localhost:3306/lablibre";
    private static final String USUARIO = "root";
    private static final String CLAVE = "";

    public static Connection abrir() throws SQLException {
        return DriverManager.getConnection(URL, USUARIO, CLAVE);
    }

    public static void iniciar() throws SQLException {
        try (var c = abrir();
             var p = c.prepareStatement("SELECT id FROM prestamos LIMIT 1");
             var r = p.executeQuery()) {
            // Comprueba que la base y la tabla importada estén disponibles.
        } catch (SQLException e) {
            throw new SQLException("Verifique que MySQL esté iniciado en XAMPP, "
                    + "que esquema.sql esté importado y que los datos de conexión sean correctos. "
                    + e.getMessage(), e);
        }
    }
}
