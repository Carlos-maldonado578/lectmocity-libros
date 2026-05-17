package cl.lectmocity.patrones.creacional.factory;

import cl.lectmocity.modelo.Libro;

/**
 * Factory concreto que crea libros digitales con su URL de descarga.
 */
public class LibroDigitalFactory implements LibroFactory {

    private final String urlDescarga;

    public LibroDigitalFactory(String urlDescarga) {
        this.urlDescarga = urlDescarga;
    }

    @Override
    public Libro crearLibro(String titulo, String autor, String isbn) {
        System.out.println("  Libro digital creado: '" + titulo + "' → " + urlDescarga);
        return new Libro(isbn, titulo, autor, "DIGITAL");
    }
}
