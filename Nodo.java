/**
 * Nodo del montículo mínimo.
 * Almacena una clave numérica (que define la prioridad) y un dato asociado.
 */
public class Nodo {

    private final int clave;
    private final String dato;

    /**
     * Crea un nodo nuevo.
     * @param clave valor usado para ordenar el nodo dentro del montículo
     * @param dato  información asociada a la clave
     */
    public Nodo(int clave, String dato) {
        this.clave = clave;
        this.dato = dato;
    }

    public int getClave() {
        return clave;
    }

    public String getDato() {
        return dato;
    }

    @Override
    public String toString() {
        return "[" + clave + " | " + dato + "]";
    }
}
