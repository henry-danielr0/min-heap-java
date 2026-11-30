import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Scanner;

/**
 * Programa de consola para usar el montículo mínimo (MinHeap).
 * Permite insertar, eliminar el mínimo, ver la cima, construir un montículo a partir de
 * una lista desordenada (heapify) y ver cómo queda la estructura.
 */
public class Main {

    private static final Scanner entrada = new Scanner(System.in);
    private static final MinHeap heap = new MinHeap();

    // Rutina principal: muestra el título y abre el menú
    public static void main(String[] args) {
        System.out.println("==============================================");
        System.out.println("         MONTÍCULO MÍNIMO (MIN-HEAP)");
        System.out.println("==============================================");
        System.out.println("La clave más pequeña siempre queda en la cima.");
        try {
            menu();
        } catch (NoSuchElementException e) {
            System.out.println("\nSe cerró la entrada de datos. Fin del programa.");
        }
    }

    // Muestra el menú en bucle hasta que el usuario elija salir
    private static void menu() {
        int opcion = -1;

        while (opcion != 0) {
            mostrarMenu();
            opcion = leerOpcion();

            switch (opcion) {
                case 1 -> insertar();
                case 2 -> eliminarMin();
                case 3 -> verCima();
                case 4 -> construirDesdeLista();
                case 5 -> mostrarMonticulo();
                case 6 -> cargarEjemplo();
                case 0 -> System.out.println("\n¡Hasta luego!");
                default -> System.out.println("\nOpción no válida. Escriba un número del menú.");
            }
        }
    }

    private static void mostrarMenu() {
        System.out.println("\n================== MENÚ ==================");
        System.out.println("  Elementos en el montículo: " + heap.getTamano());
        System.out.println("------------------------------------------");
        System.out.println("  1. Insertar un elemento");
        System.out.println("  2. Eliminar el mínimo (sacar la cima)");
        System.out.println("  3. Ver la cima sin sacarla (peek)");
        System.out.println("  4. Construir el montículo desde una lista desordenada (heapify)");
        System.out.println("  5. Ver el montículo (arreglo y árbol)");
        System.out.println("  6. Cargar datos de ejemplo");
        System.out.println("  0. Salir");
        System.out.println("==========================================");
        System.out.print("Elija una opción: ");
    }

    // ----------------------------------------------------------- opciones

    private static void insertar() {
        System.out.println("\n--- Insertar ---");
        int clave = leerEntero("Clave (número entero, menor = más prioridad): ");
        String dato = leerTexto("Dato asociado (texto): ");

        heap.insertar(clave, dato);
        System.out.println("Listo: se insertó " + clave + " (" + dato + ").");
        System.out.println("\nAsí quedó el montículo:");
        heap.imprimirArbol();
    }

    private static void eliminarMin() {
        System.out.println("\n--- Eliminar el mínimo ---");
        NodoHeap minimo = heap.eliminarMin();

        if (minimo == null) {
            System.out.println("El montículo está vacío, no hay nada que eliminar.");
            return;
        }
        System.out.println("Se sacó la cima: " + minimo);
        if (heap.estaVacio()) {
            System.out.println("El montículo quedó vacío.");
        } else {
            System.out.println("\nAsí quedó el montículo:");
            heap.imprimirArbol();
        }
    }

    private static void verCima() {
        System.out.println("\n--- Cima (peek) ---");
        NodoHeap cima = heap.peek();

        if (cima == null) {
            System.out.println("El montículo está vacío.");
        } else {
            System.out.println("La cima es: " + cima + "  (no se sacó del montículo)");
        }
    }

    // Pide una lista de claves en cualquier orden y la convierte en montículo con heapify
    private static void construirDesdeLista() {
        System.out.println("\n--- Construir desde una lista (heapify) ---");
        if (!heap.estaVacio()) {
            System.out.println("Ojo: esto reemplaza los " + heap.getTamano() + " elementos que hay ahora.");
            if (!leerSiNo("¿Desea continuar? (s/n): ")) {
                System.out.println("No se hizo ningún cambio.");
                return;
            }
        }

        List<NodoHeap> lista = leerListaDeClaves();
        System.out.print("\nLista recibida (desordenada): ");
        for (NodoHeap nodo : lista) {
            System.out.print(nodo.getClave() + " ");
        }
        System.out.println();

        heap.heapify(lista);
        System.out.println("\nMontículo después de heapify:");
        heap.imprimirArreglo();
        System.out.println();
        heap.imprimirArbol();
    }

    private static void mostrarMonticulo() {
        System.out.println("\n--- Montículo ---");
        if (heap.estaVacio()) {
            System.out.println("El montículo está vacío.");
            return;
        }
        System.out.println("Como arreglo (posición y elemento):");
        heap.imprimirArreglo();
        System.out.println("\nComo árbol (la cima arriba):");
        heap.imprimirArbol();
    }

    // Inserta pacientes de ejemplo con distintas prioridades, como en una sala de emergencias
    private static void cargarEjemplo() {
        System.out.println("\n--- Datos de ejemplo ---");
        int[] prioridades = {5, 3, 8, 1, 9, 2, 7};
        String[] nombres = {"Ana", "Luis", "Marta", "Pedro", "Sofía", "Diego", "Carla"};

        for (int i = 0; i < prioridades.length; i++) {
            heap.insertar(prioridades[i], nombres[i]);
        }
        System.out.println("Se insertaron " + prioridades.length + " pacientes con prioridades 5, 3, 8, 1, 9, 2 y 7.");
        System.out.println("\nAsí quedó el montículo:");
        heap.imprimirArbol();
    }

    // ----------------------------------------------------------- lectura de datos

    // Lee la opción del menú; devuelve -1 si lo escrito no es un número
    private static int leerOpcion() {
        try {
            return Integer.parseInt(entrada.nextLine().trim());
        } catch (NumberFormatException e) {
            return -1;
        }
    }

    // Pide un número entero y repite la pregunta hasta que el usuario escriba uno válido
    private static int leerEntero(String mensaje) {
        while (true) {
            System.out.print(mensaje);
            try {
                return Integer.parseInt(entrada.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Eso no es un número entero, intente de nuevo.");
            }
        }
    }

    // Pide un texto que no esté vacío
    private static String leerTexto(String mensaje) {
        while (true) {
            System.out.print(mensaje);
            String texto = entrada.nextLine().trim();
            if (!texto.isEmpty()) {
                return texto;
            }
            System.out.println("El dato no puede estar vacío.");
        }
    }

    // Pide una respuesta de sí o no
    private static boolean leerSiNo(String mensaje) {
        while (true) {
            System.out.print(mensaje);
            String texto = entrada.nextLine().trim().toLowerCase();
            if (texto.equals("s") || texto.equals("si") || texto.equals("sí")) {
                return true;
            }
            if (texto.equals("n") || texto.equals("no")) {
                return false;
            }
            System.out.println("Responda s o n.");
        }
    }

    // Pide claves separadas por espacios o comas (por ejemplo: 9 4 7 1 8 2).
    // A cada clave se le pone como dato "Elemento N", según el orden en que se escribió.
    private static List<NodoHeap> leerListaDeClaves() {
        while (true) {
            System.out.print("Escriba las claves separadas por espacios o comas (ej: 9 4 7 1 8 2): ");
            String texto = entrada.nextLine().trim();
            if (texto.isEmpty()) {
                System.out.println("Debe escribir al menos una clave.");
                continue;
            }

            List<NodoHeap> lista = new ArrayList<>();
            boolean valida = true;
            for (String parte : texto.split("[\\s,]+")) {
                if (parte.isEmpty()) {
                    continue;
                }
                try {
                    lista.add(new NodoHeap(Integer.parseInt(parte), "Elemento " + (lista.size() + 1)));
                } catch (NumberFormatException e) {
                    System.out.println("\"" + parte + "\" no es un número entero. Intente de nuevo.");
                    valida = false;
                    break;
                }
            }
            if (valida && !lista.isEmpty()) {
                return lista;
            }
        }
    }
}
