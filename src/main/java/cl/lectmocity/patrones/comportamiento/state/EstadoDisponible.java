package cl.lectmocity.patrones.comportamiento.state;

import cl.lectmocity.modelo.Libro;

/**
 * Estado concreto: el libro está en estante y puede ser solicitado o enviado a reparación.
 */
public class EstadoDisponible implements EstadoLibro {

    @Override
    public void solicitar(Libro libro) {
        System.out.println("  Libro '" + libro.getTitulo() + "' prestado → PRESTADO");
        libro.setEstado(new EstadoPrestado());
    }

    @Override
    public void devolver(Libro libro) {
        System.out.println("  El libro ya está disponible, no puede devolverse.");
    }

    @Override
    public void reparar(Libro libro) {
        System.out.println("  Libro '" + libro.getTitulo() + "' enviado a reparación → EN_REPARACION");
        libro.setEstado(new EstadoEnReparacion());
    }

    @Override
    public String getNombre() {
        return "DISPONIBLE";
    }
}
