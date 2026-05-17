package cl.lectmocity.patrones.comportamiento.state;

import cl.lectmocity.modelo.Libro;

/**
 * Estado concreto: el libro está prestado y hay usuarios en cola de espera.
 */
public class EstadoEnEspera implements EstadoLibro {

    @Override
    public void solicitar(Libro libro) {
        System.out.println("  Libro '" + libro.getTitulo() + "' ya tiene lista de espera activa.");
    }

    @Override
    public void devolver(Libro libro) {
        System.out.println("  Libro '" + libro.getTitulo() + "' devuelto desde espera → DISPONIBLE");
        libro.setEstado(new EstadoDisponible());
    }

    @Override
    public void reparar(Libro libro) {
        System.out.println("  No se puede enviar a reparación con lista de espera activa.");
    }

    @Override
    public String getNombre() {
        return "EN_ESPERA";
    }
}
