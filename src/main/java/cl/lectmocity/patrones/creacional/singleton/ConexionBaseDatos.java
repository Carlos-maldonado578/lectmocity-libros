package cl.lectmocity.patrones.creacional.singleton;

import lombok.extern.slf4j.Slf4j;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

/**
 * Patrón Singleton. Garantiza una única conexión a la base de datos H2 en memoria durante toda la ejecución.
 */
@Slf4j
public class ConexionBaseDatos {

    private static ConexionBaseDatos instancia;
    private Connection connection;

    private static final String URL = "jdbc:h2:mem:lectmocity;DB_CLOSE_DELAY=-1";

    private ConexionBaseDatos() {
        try {
            connection = DriverManager.getConnection(URL, "sa", "");
            crearTablas();
            log.info("Conexión a H2 establecida correctamente.");
        } catch (SQLException e) {
            log.error("Error al conectar a H2: {}", e.getMessage());
        }
    }

    public static ConexionBaseDatos getInstance() {
        if (instancia == null) {
            instancia = new ConexionBaseDatos();
        }
        return instancia;
    }

    public Connection getConnection() {
        return connection;
    }

    private void crearTablas() throws SQLException {
        try (Statement stmt = connection.createStatement()) {
            stmt.execute("""
                CREATE TABLE IF NOT EXISTS LIBROS (
                    isbn VARCHAR(20) PRIMARY KEY,
                    titulo VARCHAR(200),
                    autor VARCHAR(100),
                    tipo VARCHAR(20),
                    estado VARCHAR(30)
                )
                """);
            stmt.execute("""
                CREATE TABLE IF NOT EXISTS PRESTAMOS (
                    id INT AUTO_INCREMENT PRIMARY KEY,
                    isbn VARCHAR(20),
                    id_usuario VARCHAR(50),
                    fecha_prestamo DATE,
                    fecha_devolucion DATE,
                    estado VARCHAR(20)
                )
                """);
        }
    }
}
