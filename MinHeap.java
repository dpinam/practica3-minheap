import java.util.ArrayList;
import java.util.List;

/**
 * Montículo mínimo (min-heap) implementado sobre un ArrayList.
 *
 * Propiedad: la clave de cada nodo es menor o igual que la de sus hijos
 * (se permiten claves duplicadas), por lo que la cima (índice 0) siempre
 * contiene la clave más pequeña.
 *
 * Relaciones de índices para un nodo en la posición i:
 *   hijo izquierdo = 2i + 1
 *   hijo derecho   = 2i + 2
 *   padre          = (i - 1) / 2
 */
public class MinHeap {

    private ArrayList<Nodo> monticulo;

    public MinHeap() {
        this.monticulo = new ArrayList<>();
    }

    // ---------------------------------------------------------------
    // Métodos auxiliares de índices
    // ---------------------------------------------------------------

    private int padre(int i) {
        return (i - 1) / 2;
    }

    private int hijoIzquierdo(int i) {
        return 2 * i + 1;
    }

    private int hijoDerecho(int i) {
        return 2 * i + 2;
    }

    /** Intercambia los nodos de las posiciones i y j. */
    private void intercambiar(int i, int j) {
        Nodo temporal = monticulo.get(i);
        monticulo.set(i, monticulo.get(j));
        monticulo.set(j, temporal);
    }

    // ---------------------------------------------------------------
    // Operaciones esenciales
    // ---------------------------------------------------------------

    /**
     * Crea un nodo con los datos recibidos, lo agrega al final del arreglo
     * y restaura la propiedad del montículo con upHeapify().
     */
    public void insertar(int clave, String dato) {
        monticulo.add(new Nodo(clave, dato));
        upHeapify(monticulo.size() - 1);
    }

    /**
     * Retorna y elimina la cima. Antes de eliminarla, coloca el último
     * elemento del arreglo en la cima y aplica downHeapify() para restaurar
     * la propiedad de ordenamiento.
     *
     * @return el nodo con la clave más pequeña, o null si el montículo está vacío
     */
    public Nodo eliminarMin() {
        if (estaVacio()) {
            return null;
        }
        Nodo min = monticulo.get(0);
        Nodo ultimo = monticulo.remove(monticulo.size() - 1);
        if (!estaVacio()) {
            monticulo.set(0, ultimo);
            downHeapify(0);
        }
        return min;
    }

    /**
     * Consulta la cima sin eliminarla.
     *
     * @return el nodo con la clave más pequeña, o null si el montículo está vacío
     */
    public Nodo peek() {
        return estaVacio() ? null : monticulo.get(0);
    }

    /**
     * Convierte una lista potencialmente desordenada en un montículo válido
     * y reemplaza el contenido anterior del atributo monticulo.
     * Se recorren los nodos internos desde el último hasta la raíz, aplicando
     * downHeapify() a cada uno (construcción en O(n)).
     */
    public void heapify(List<Nodo> arreglo) {
        monticulo = new ArrayList<>(arreglo);
        for (int i = padre(monticulo.size() - 1); i >= 0 && !monticulo.isEmpty(); i--) {
            downHeapify(i);
        }
    }

    // ---------------------------------------------------------------
    // Reordenamiento recursivo
    // ---------------------------------------------------------------

    /**
     * Sube el nodo en la posición i mientras sea menor que su padre.
     * Si hace un intercambio, se vuelve a invocar sobre la nueva posición.
     */
    private void upHeapify(int i) {
        if (i <= 0) {
            return; // caso base: llegó a la cima
        }
        int p = padre(i);
        if (monticulo.get(i).getClave() < monticulo.get(p).getClave()) {
            intercambiar(i, p);
            upHeapify(p);
        }
    }

    /**
     * Baja el nodo en la posición i intercambiándolo con su hijo más pequeño
     * mientras alguno de sus hijos sea menor que él.
     */
    private void downHeapify(int i) {
        int menor = i;
        int izq = hijoIzquierdo(i);
        int der = hijoDerecho(i);

        if (izq < monticulo.size()
                && monticulo.get(izq).getClave() < monticulo.get(menor).getClave()) {
            menor = izq;
        }
        if (der < monticulo.size()
                && monticulo.get(der).getClave() < monticulo.get(menor).getClave()) {
            menor = der;
        }
        if (menor != i) {
            intercambiar(i, menor);
            downHeapify(menor); // caso base implícito: ya no hay intercambio
        }
    }

    // ---------------------------------------------------------------
    // Consultas
    // ---------------------------------------------------------------

    public boolean estaVacio() {
        return monticulo.isEmpty();
    }

    public int tamanio() {
        return monticulo.size();
    }

    /** Muestra el contenido del arreglo y la relación padre-hijos de cada nodo. */
    public void mostrar() {
        if (estaVacio()) {
            System.out.println("El montículo está vacío.");
            return;
        }
        System.out.println("Arreglo: " + monticulo);
        for (int i = 0; i < monticulo.size(); i++) {
            StringBuilder linea = new StringBuilder("  índice " + i + ": " + monticulo.get(i));
            int izq = hijoIzquierdo(i);
            int der = hijoDerecho(i);
            if (izq < monticulo.size()) {
                linea.append("  izq=").append(monticulo.get(izq));
            }
            if (der < monticulo.size()) {
                linea.append("  der=").append(monticulo.get(der));
            }
            System.out.println(linea);
        }
    }
}
