package cl.lectmocity;

import cl.lectmocity.datos.RepositorioPrestamos;
import cl.lectmocity.modelo.Libro;
import cl.lectmocity.modelo.Usuario;
import cl.lectmocity.patrones.comportamiento.observer.*;
import cl.lectmocity.patrones.creacional.factory.*;
import cl.lectmocity.patrones.creacional.singleton.ConexionBaseDatos;
import cl.lectmocity.patrones.estructural.adapter.*;
import cl.lectmocity.patrones.estructural.facade.BibliotecaFacade;
import cl.lectmocity.patrones.estructural.proxy.*;

/**
 * Punto de entrada del sistema LectMoCity Libros.
 * Demuestra los 7 patrones de diseño implementados.
 */
public class Main {

    public static void main(String[] args) throws Exception {
        demostrarSingleton();
        demostrarFactory();
        demostrarAdapter();
        demostrarState();
        demostrarObserver();
        demostrarFacade();
        demostrarProxy();
    }

    private static void demostrarSingleton() {
        System.out.println("\n=== PATRÓN SINGLETON ===");
        ConexionBaseDatos db1 = ConexionBaseDatos.getInstance();
        ConexionBaseDatos db2 = ConexionBaseDatos.getInstance();
        System.out.println("  ¿Misma instancia? " + (db1 == db2));
    }

    private static void demostrarFactory() {
        System.out.println("\n=== PATRÓN FACTORY METHOD ===");
        new LibroFisicoFactory("Estante A-3")
                .crearLibro("Cien Años de Soledad", "García Márquez", "978-0307474728");
        new LibroDigitalFactory("https://libros.lectmocity.cl/descargas")
                .crearLibro("El Principito", "Saint-Exupéry", "978-0156012195");
    }

    private static void demostrarAdapter() {
        System.out.println("\n=== PATRÓN ADAPTER ===");
        LibroDigitalExterno externo = new LibroDigitalExterno("Rayuela", "Cortázar", "978-8437604572");
        LibroCatalogo adaptado = new AdaptadorLibroDigital(externo);
        System.out.println("  En catálogo: " + adaptado.getTitulo()
                + " / " + adaptado.getAutor() + " [" + adaptado.getTipo() + "]");
    }

    private static void demostrarState() {
        System.out.println("\n=== PATRÓN STATE ===");
        Libro libro = new Libro("978-TEST", "La Metamorfosis", "Kafka", "FISICO");
        System.out.println("  Estado inicial: " + libro.getNombreEstado());
        libro.solicitar();   // DISPONIBLE → PRESTADO
        libro.devolver();    // PRESTADO   → DISPONIBLE
        libro.reparar();     // DISPONIBLE → EN_REPARACION
        libro.devolver();    // EN_REPARACION → DISPONIBLE
    }

    private static void demostrarObserver() {
        System.out.println("\n=== PATRÓN OBSERVER ===");
        InventarioLibros inventario = new InventarioLibros();
        inventario.agregarObservador(new ModuloDisponibilidad());
        inventario.agregarObservador(new ListaEspera());
        inventario.cambiarEstadoLibro("978-TEST", "PRESTADO");
    }

    private static void demostrarFacade() throws Exception {
        System.out.println("\n=== PATRÓN FACADE ===");
        BibliotecaFacade biblioteca = new BibliotecaFacade(
                new InventarioLibros(), new RepositorioPrestamos(), new GestionUsuariosImpl());
        Libro sapiens = new Libro("978-0062316097", "Sapiens", "Harari", "FISICO");
        biblioteca.agregarLibro(sapiens);
        biblioteca.consultarDisponibilidad("978-0062316097");
        biblioteca.realizarPrestamo("978-0062316097", "USR001");
        biblioteca.devolverLibro("978-0062316097");
    }

    private static void demostrarProxy() {
        System.out.println("\n=== PATRÓN PROXY ===");
        GestionUsuariosImpl impl = new GestionUsuariosImpl();
        impl.registrarUsuario(new Usuario("USR001", "Ana Pérez", "ana@lectmocity.cl", "LECTOR"));

        try {
            new ProxyGestionUsuarios(impl, "LECTOR").actualizarDatos("USR001", "nuevo@email.cl");
        } catch (IllegalAccessException e) {
            System.out.println("  Error esperado (LECTOR): " + e.getMessage());
        }

        try {
            new ProxyGestionUsuarios(impl, "ADMIN").actualizarDatos("USR001", "admin@lectmocity.cl");
        } catch (IllegalAccessException e) {
            System.out.println("  Error inesperado (ADMIN): " + e.getMessage());
        }
    }
}
