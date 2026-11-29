import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

/**
 * Programa principal: menú de consola para probar el montículo mínimo.
 */
public class Main {

    private static final Scanner scanner = new Scanner(System.in);
    private static final MinHeap heap = new MinHeap();

    public static void main(String[] args) {
        menu();
        System.out.println("Programa finalizado.");
    }

    /** Ciclo principal del menú de consola. */
    public static void menu() {
        int opcion;
        do {
            System.out.println("\n===== MONTÍCULO MÍNIMO (MIN-HEAP) =====");
            System.out.println("1. Insertar elemento");
            System.out.println("2. Eliminar mínimo");
            System.out.println("3. Ver cima (peek)");
            System.out.println("4. Construir montículo desde una lista (heapify)");
            System.out.println("5. Mostrar montículo");
            System.out.println("0. Salir");
            opcion = leerEntero("Seleccione una opción: ");

            switch (opcion) {
                case 1 -> insertar();
                case 2 -> eliminarMin();
                case 3 -> verCima();
                case 4 -> construirDesdeLista();
                case 5 -> heap.mostrar();
                case 0 -> { }
                default -> System.out.println("Opción inválida. Intente de nuevo.");
            }
        } while (opcion != 0);
    }

    private static void insertar() {
        int clave = leerEntero("Clave (número entero): ");
        System.out.print("Dato asociado: ");
        String dato = scanner.nextLine().trim();
        heap.insertar(clave, dato);
        System.out.println("Insertado: [" + clave + " | " + dato + "]");
    }

    private static void eliminarMin() {
        Nodo min = heap.eliminarMin();
        if (min == null) {
            System.out.println("El montículo está vacío.");
        } else {
            System.out.println("Mínimo eliminado: " + min);
        }
    }

    private static void verCima() {
        Nodo cima = heap.peek();
        System.out.println(cima == null ? "El montículo está vacío." : "Cima: " + cima);
    }

    /** Pide una lista de claves desordenadas y la convierte en montículo. */
    private static void construirDesdeLista() {
        System.out.println("Esto reemplaza el contenido actual del montículo.");
        System.out.print("Ingrese las claves separadas por espacios (ej: 9 4 7 1 8): ");
        String[] partes = scanner.nextLine().trim().split("\\s+");
        List<Nodo> lista = new ArrayList<>();
        try {
            for (String parte : partes) {
                if (!parte.isEmpty()) {
                    int clave = Integer.parseInt(parte);
                    lista.add(new Nodo(clave, "dato" + clave));
                }
            }
        } catch (NumberFormatException e) {
            System.out.println("Entrada inválida: solo se permiten números enteros.");
            return;
        }
        heap.heapify(lista);
        System.out.println("Montículo construido con " + heap.tamanio() + " elementos.");
        heap.mostrar();
    }

    /** Lee un entero validando la entrada. */
    private static int leerEntero(String mensaje) {
        while (true) {
            System.out.print(mensaje);
            try {
                return Integer.parseInt(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Debe ingresar un número entero.");
            }
        }
    }
}
