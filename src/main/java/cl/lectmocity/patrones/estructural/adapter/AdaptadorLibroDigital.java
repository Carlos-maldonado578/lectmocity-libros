package cl.lectmocity.patrones.estructural.adapter;

/**
 * Patrón Adapter. Traduce la API de LibroDigitalExterno a la interfaz LibroCatalogo
 * para que el sistema pueda tratarlo como cualquier otro libro.
 */
public class AdaptadorLibroDigital implements LibroCatalogo {

    private final LibroDigitalExterno libroExterno;

    public AdaptadorLibroDigital(LibroDigitalExterno libroExterno) {
        this.libroExterno = libroExterno;
    }

    @Override
    public String getTitulo() { return libroExterno.getJsonTitle(); }

    @Override
    public String getAutor()  { return libroExterno.getJsonAuthor(); }

    @Override
    public String getISBN()   { return libroExterno.getJsonISBN(); }

    @Override
    public String getTipo()   { return "DIGITAL_EXTERNO"; }
}
