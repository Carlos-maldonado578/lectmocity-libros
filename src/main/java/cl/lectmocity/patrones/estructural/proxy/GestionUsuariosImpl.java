package cl.lectmocity.patrones.estructural.proxy;

import cl.lectmocity.modelo.Usuario;

import java.util.HashMap;
import java.util.Map;

/**
 * Implementación real de GestionUsuarios. Contiene la lógica de negocio sin restricciones de rol.
 */
public class GestionUsuariosImpl implements GestionUsuarios {

    private final Map<String, Usuario> usuarios = new HashMap<>();

    @Override
    public void registrarUsuario(Usuario u) {
        usuarios.put(u.getId(), u);
        System.out.println("  Usuario registrado: " + u.getNombre() + " [" + u.getRol() + "]");
    }

    @Override
    public Usuario obtenerUsuario(String id) {
        return usuarios.get(id);
    }

    @Override
    public void actualizarDatos(String id, String nuevoEmail) {
        Usuario u = usuarios.get(id);
        if (u != null) {
            u.setEmail(nuevoEmail);
            System.out.println("  Email actualizado para " + u.getNombre() + ": " + nuevoEmail);
        }
    }
}
