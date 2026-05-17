package cl.lectmocity.patrones.comportamiento.state;

import cl.lectmocity.modelo.Libro;

/**
 * Interfaz del patrón State. Define las transiciones de estado posibles para un libro.
 */
public interface EstadoLibro {
    void solicitar(Libro libro);
    void devolver(Libro libro);
    void reparar(Libro libro);
    String getNombre();
}
