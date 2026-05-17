package cl.lectmocity.patrones.estructural.proxy;

import cl.lectmocity.modelo.Usuario;

/**
 * Interfaz del patrón Proxy. Define las operaciones de gestión de usuarios.
 */
public interface GestionUsuarios {
    void registrarUsuario(Usuario u);
    Usuario obtenerUsuario(String id);
    /** @throws IllegalAccessException si el rol del invocador no tiene permisos suficientes */
    void actualizarDatos(String id, String nuevoEmail) throws IllegalAccessException;
}
