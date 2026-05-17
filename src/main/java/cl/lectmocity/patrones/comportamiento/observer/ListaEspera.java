package cl.lectmocity.patrones.comportamiento.observer;

/**
 * Observer concreto que gestiona la cola de usuarios en espera de un libro.
 */
public class ListaEspera implements ObservadorInventario {

    @Override
    public void actualizar(String isbn, String nuevoEstado) {
        System.out.println("  LISTA DE ESPERA: Procesando cola para " + isbn + " — estado: " + nuevoEstado);
    }
}
