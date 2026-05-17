package cl.lectmocity.modelo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Entidad que representa a un usuario de la biblioteca. El campo rol controla los permisos de acceso.
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Usuario {
    private String id;
    private String nombre;
    private String email;
    /** Valores válidos: "ADMIN" o "LECTOR" */
    private String rol;
}
