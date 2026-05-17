package cl.lectmocity.patrones.comportamiento.state;

import cl.lectmocity.modelo.Libro;

/**
 * Estado concreto: el libro está en posesión de un usuario.
 */
public class EstadoPrestado implements EstadoLibro {

    @Override
    public void solicitar(Libro libro) {
        System.out.println("  Libro '" + libro.getTitulo() + "' ya está prestado → EN_ESPERA");
        libro.setEstado(new EstadoEnEspera());
    }

    @Override
    public void devolver(Libro libro) {
        System.out.println("  Libro '" + libro.getTitulo() + "' devuelto → DISPONIBLE");
        libro.setEstado(new EstadoDisponible());
    }

    @Override
    public void reparar(Libro libro) {
        System.out.println("  No se puede enviar a reparación un libro prestado.");
    }

    @Override
    public String getNombre() {
        return "PRESTADO";
    }
}
