package cl.lectmocity.modelo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

/**
 * Entidad que registra cada préstamo realizado en la biblioteca.
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Prestamo {
    private int id;
    private String isbn;
    private String idUsuario;
    private LocalDate fechaPrestamo;
    private LocalDate fechaDevolucion;
    private String estado;
}
