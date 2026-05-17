package cl.lectmocity.patrones.comportamiento.state;

import cl.lectmocity.modelo.Libro;

/**
 * Estado concreto: el libro está en taller de restauración y no puede solicitarse.
 */
public class EstadoEnReparacion implements EstadoLibro {

    @Override
    public void solicitar(Libro libro) {
        System.out.println("  No se puede solicitar un libro en reparación.");
    }

    @Override
    public void devolver(Libro libro) {
        System.out.println("  Libro '" + libro.getTitulo() + "' reparado → DISPONIBLE");
        libro.setEstado(new EstadoDisponible());
    }

    @Override
    public void reparar(Libro libro) {
        System.out.println("  El libro ya está en reparación.");
    }

    @Override
    public String getNombre() {
        return "EN_REPARACION";
    }
}
