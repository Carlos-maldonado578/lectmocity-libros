package cl.lectmocity.patrones.creacional.factory;

import cl.lectmocity.modelo.Libro;

/**
 * Factory concreto que crea libros físicos con su ubicación en estante.
 */
public class LibroFisicoFactory implements LibroFactory {

    private final String ubicacionEstante;

    public LibroFisicoFactory(String ubicacionEstante) {
        this.ubicacionEstante = ubicacionEstante;
    }

    @Override
    public Libro crearLibro(String titulo, String autor, String isbn) {
        System.out.println("  Libro físico creado: '" + titulo + "' → estante " + ubicacionEstante);
        return new Libro(isbn, titulo, autor, "FISICO");
    }
}
