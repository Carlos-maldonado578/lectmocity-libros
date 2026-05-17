package cl.lectmocity.patrones.comportamiento.observer;

import java.util.ArrayList;
import java.util.List;

/**
 * Sujeto observable del patrón Observer. Mantiene la lista de módulos suscritos
 * y los notifica cada vez que cambia el estado de un libro.
 */
public class InventarioLibros {

    private final List<ObservadorInventario> observadores = new ArrayList<>();

    public void agregarObservador(ObservadorInventario observador) {
        observadores.add(observador);
    }

    public void eliminarObservador(ObservadorInventario observador) {
        observadores.remove(observador);
    }

    /** Registra el cambio de estado y notifica a todos los observadores suscritos. */
    public void cambiarEstadoLibro(String isbn, String nuevoEstado) {
        System.out.println("  Inventario: libro " + isbn + " → " + nuevoEstado);
        observadores.forEach(obs -> obs.actualizar(isbn, nuevoEstado));
    }
}
