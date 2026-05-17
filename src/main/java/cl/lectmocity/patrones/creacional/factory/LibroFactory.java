package cl.lectmocity.patrones.creacional.factory;

import cl.lectmocity.modelo.Libro;

/**
 * Interfaz del patrón Factory Method. Cada implementación decide qué tipo de libro construir.
 */
public interface LibroFactory {
    Libro crearLibro(String titulo, String autor, String isbn);
}
