package cl.lectmocity.patrones.estructural.facade;

import cl.lectmocity.datos.RepositorioPrestamos;
import cl.lectmocity.modelo.Libro;
import cl.lectmocity.modelo.Prestamo;
import cl.lectmocity.patrones.comportamiento.observer.InventarioLibros;
import cl.lectmocity.patrones.estructural.proxy.GestionUsuarios;
import lombok.extern.slf4j.Slf4j;

import java.time.LocalDate;
import java.util.HashMap;
import java.util.Map;

/**
 * Patrón Facade. Expone una interfaz simple para las operaciones de biblioteca,
 * ocultando la coordinación interna entre InventarioLibros, RepositorioPrestamos y GestionUsuarios.
 */
@Slf4j
public class BibliotecaFacade {

    private final Map<String, Libro> catalogo = new HashMap<>();
    private final InventarioLibros inventario;
    private final RepositorioPrestamos repositorioPrestamos;
    private final GestionUsuarios gestionUsuarios;

    public BibliotecaFacade(InventarioLibros inventario,
                            RepositorioPrestamos repositorioPrestamos,
                            GestionUsuarios gestionUsuarios) {
        this.inventario = inventario;
        this.repositorioPrestamos = repositorioPrestamos;
        this.gestionUsuarios = gestionUsuarios;
    }

    public void agregarLibro(Libro libro) {
        catalogo.put(libro.getIsbn(), libro);
    }

    public Libro buscarLibro(String isbn) {
        return catalogo.get(isbn);
    }

    public void realizarPrestamo(String isbn, String idUsuario) {
        Libro libro = catalogo.get(isbn);
        if (libro == null) { System.out.println("  Libro no encontrado: " + isbn); return; }
        libro.solicitar();
        inventario.cambiarEstadoLibro(isbn, libro.getNombreEstado());
        repositorioPrestamos.guardar(new Prestamo(0, isbn, idUsuario, LocalDate.now(), null, "ACTIVO"));
    }

    public void devolverLibro(String isbn) {
        Libro libro = catalogo.get(isbn);
        if (libro == null) { System.out.println("  Libro no encontrado: " + isbn); return; }
        libro.devolver();
        inventario.cambiarEstadoLibro(isbn, libro.getNombreEstado());
    }

    public void consultarDisponibilidad(String isbn) {
        Libro libro = catalogo.get(isbn);
        if (libro == null) { System.out.println("  Libro no encontrado: " + isbn); return; }
        System.out.println("  Disponibilidad de '" + libro.getTitulo() + "': " + libro.getNombreEstado());
    }
}
