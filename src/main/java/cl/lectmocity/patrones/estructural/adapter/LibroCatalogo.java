package cl.lectmocity.patrones.estructural.adapter;

/**
 * Interfaz del catálogo unificado. Define el contrato que cualquier libro debe cumplir,
 * independientemente de su origen o formato.
 */
public interface LibroCatalogo {
    String getTitulo();
    String getAutor();
    String getISBN();
    String getTipo();
}
