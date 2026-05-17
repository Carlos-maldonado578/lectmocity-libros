package cl.lectmocity.patrones.estructural.proxy;

import cl.lectmocity.modelo.Usuario;

/**
 * Patrón Proxy. Intercepta llamadas a GestionUsuarios y verifica que el rol del invocador
 * tenga permisos suficientes antes de delegar a la implementación real.
 */
public class ProxyGestionUsuarios implements GestionUsuarios {

    private final GestionUsuarios implementacion;
    private final String rolActual;

    public ProxyGestionUsuarios(GestionUsuarios implementacion, String rolActual) {
        this.implementacion = implementacion;
        this.rolActual = rolActual;
    }

    @Override
    public void registrarUsuario(Usuario u) {
        implementacion.registrarUsuario(u);
    }

    @Override
    public Usuario obtenerUsuario(String id) {
        return implementacion.obtenerUsuario(id);
    }

    /** Solo el rol ADMIN puede actualizar datos; cualquier otro rol recibe IllegalAccessException. */
    @Override
    public void actualizarDatos(String id, String nuevoEmail) throws IllegalAccessException {
        if (!"ADMIN".equals(rolActual)) {
            throw new IllegalAccessException(
                "Acceso denegado: solo ADMIN puede actualizar datos. Rol actual: " + rolActual);
        }
        implementacion.actualizarDatos(id, nuevoEmail);
    }
}
