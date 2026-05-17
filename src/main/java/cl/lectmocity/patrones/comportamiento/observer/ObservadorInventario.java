package cl.lectmocity.patrones.comportamiento.observer;

/**
 * Interfaz del patrón Observer. Los módulos suscritos reciben notificaciones de cambios de estado.
 */
public interface ObservadorInventario {
    void actualizar(String isbn, String nuevoEstado);
}
