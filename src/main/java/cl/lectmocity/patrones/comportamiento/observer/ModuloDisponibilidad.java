package cl.lectmocity.patrones.comportamiento.observer;

/**
 * Observer concreto que actualiza el módulo de disponibilidad en tiempo real.
 */
public class ModuloDisponibilidad implements ObservadorInventario {

    @Override
    public void actualizar(String isbn, String nuevoEstado) {
        System.out.println("  DISPONIBILIDAD: El libro " + isbn + " ahora está " + nuevoEstado);
    }
}
