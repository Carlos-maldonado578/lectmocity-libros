package cl.lectmocity.modelo;

import cl.lectmocity.patrones.comportamiento.state.EstadoDisponible;
import cl.lectmocity.patrones.comportamiento.state.EstadoLibro;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Entidad central del sistema. Delega su comportamiento al estado actual (patrón State).
 */
@Data
@NoArgsConstructor
public class Libro {
    private String isbn;
    private String titulo;
    private String autor;
    private String tipo;
    private EstadoLibro estado;

    /** Crea un libro con estado inicial DISPONIBLE. */
    public Libro(String isbn, String titulo, String autor, String tipo) {
        this.isbn = isbn;
        this.titulo = titulo;
        this.autor = autor;
        this.tipo = tipo;
        this.estado = new EstadoDisponible();
    }

    public void solicitar() {
        estado.solicitar(this);
    }

    public void devolver() {
        estado.devolver(this);
    }

    public void reparar() {
        estado.reparar(this);
    }

    public String getNombreEstado() {
        return estado.getNombre();
    }
}
