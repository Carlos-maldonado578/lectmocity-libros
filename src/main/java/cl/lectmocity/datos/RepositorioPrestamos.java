package cl.lectmocity.datos;

import cl.lectmocity.modelo.Prestamo;
import cl.lectmocity.patrones.creacional.singleton.ConexionBaseDatos;
import lombok.extern.slf4j.Slf4j;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Acceso a datos de préstamos usando JDBC sobre H2. Obtiene la conexión del Singleton.
 */
@Slf4j
public class RepositorioPrestamos {

    private final Connection conexion;

    public RepositorioPrestamos() {
        this.conexion = ConexionBaseDatos.getInstance().getConnection();
    }

    /** Persiste un nuevo préstamo en la tabla PRESTAMOS. */
    public void guardar(Prestamo prestamo) {
        String sql = "INSERT INTO PRESTAMOS (isbn, id_usuario, fecha_prestamo, estado) VALUES (?, ?, ?, ?)";
        try (PreparedStatement ps = conexion.prepareStatement(sql)) {
            ps.setString(1, prestamo.getIsbn());
            ps.setString(2, prestamo.getIdUsuario());
            ps.setDate(3, Date.valueOf(prestamo.getFechaPrestamo()));
            ps.setString(4, prestamo.getEstado());
            ps.executeUpdate();
            log.info("Préstamo guardado para ISBN: {}", prestamo.getIsbn());
        } catch (SQLException e) {
            log.error("Error al guardar préstamo: {}", e.getMessage());
        }
    }

    public List<Prestamo> buscarPorIsbn(String isbn) {
        List<Prestamo> resultado = new ArrayList<>();
        String sql = "SELECT * FROM PRESTAMOS WHERE isbn = ?";
        try (PreparedStatement ps = conexion.prepareStatement(sql)) {
            ps.setString(1, isbn);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                Prestamo p = new Prestamo();
                p.setId(rs.getInt("id"));
                p.setIsbn(rs.getString("isbn"));
                p.setIdUsuario(rs.getString("id_usuario"));
                p.setFechaPrestamo(rs.getDate("fecha_prestamo").toLocalDate());
                p.setEstado(rs.getString("estado"));
                resultado.add(p);
            }
        } catch (SQLException e) {
            log.error("Error al buscar préstamos por ISBN: {}", e.getMessage());
        }
        return resultado;
    }
}
