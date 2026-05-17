package cl.lectmocity.patrones.estructural.adapter;

/**
 * Clase legada de un proveedor externo con API incompatible (JSON-style getters).
 * No puede modificarse; el Adapter la integra al catálogo.
 */
public class LibroDigitalExterno {

    private final String jsonTitle;
    private final String jsonAuthor;
    private final String jsonISBN;

    public LibroDigitalExterno(String jsonTitle, String jsonAuthor, String jsonISBN) {
        this.jsonTitle = jsonTitle;
        this.jsonAuthor = jsonAuthor;
        this.jsonISBN = jsonISBN;
    }

    public String getJsonTitle()  { return jsonTitle; }
    public String getJsonAuthor() { return jsonAuthor; }
    public String getJsonISBN()   { return jsonISBN; }
}
