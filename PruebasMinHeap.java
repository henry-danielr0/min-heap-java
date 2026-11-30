import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.PriorityQueue;
import java.util.Random;

/**
 * Pruebas del montículo mínimo. No requiere JUnit: se ejecuta con su propio main().
 *
 * Además de casos puntuales, hay pruebas aleatorias que comparan el MinHeap con la
 * PriorityQueue de Java y, después de cada operación, revisan que todo padre sea menor
 * o igual que sus hijos.
 */
public class PruebasMinHeap {

    private static int aprobadas = 0;
    private static int fallidas = 0;

    public static void main(String[] args) {
        pruebaVacio();
        pruebaInsertarYPeek();
        pruebaEliminarMinEnOrden();
        pruebaDuplicados();
        pruebaUnSoloElemento();
        pruebaHeapify();
        pruebaHeapifyReemplaza();
        pruebaHeapifyNoDependeDeLaListaOriginal();
        pruebaHeapifyCasosBorde();
        pruebaAleatoria();
        pruebaHeapifyAleatoria();

        System.out.println();
        System.out.println("Resultado: " + aprobadas + " aprobadas, " + fallidas + " fallidas.");
        if (fallidas > 0) {
            System.exit(1);
        }
    }

    // ---------------------------------------------------------------- casos

    private static void pruebaVacio() {
        MinHeap heap = new MinHeap();
        verificar("Montículo nuevo está vacío", heap.estaVacio() && heap.getTamano() == 0);
        verificar("peek en vacío devuelve null", heap.peek() == null);
        verificar("eliminarMin en vacío devuelve null", heap.eliminarMin() == null);
    }

    private static void pruebaInsertarYPeek() {
        MinHeap heap = new MinHeap();
        heap.insertar(5, "cinco");
        heap.insertar(3, "tres");
        heap.insertar(8, "ocho");
        heap.insertar(1, "uno");
        verificar("peek devuelve la clave más pequeña", heap.peek().getClave() == 1);
        verificar("peek devuelve el dato correcto", "uno".equals(heap.peek().getDato()));
        verificar("peek no quita la cima", heap.getTamano() == 4 && heap.peek().getClave() == 1);
        verificar("Se cumple la regla del montículo", cumpleRegla(heap));
    }

    private static void pruebaEliminarMinEnOrden() {
        MinHeap heap = new MinHeap();
        int[] claves = {5, 3, 8, 1, 9, 2, 7, 4, 6, 0};
        for (int c : claves) {
            heap.insertar(c, "d" + c);
        }
        List<Integer> salida = new ArrayList<>();
        boolean reglaSiempre = true;
        while (!heap.estaVacio()) {
            salida.add(heap.eliminarMin().getClave());
            reglaSiempre &= cumpleRegla(heap);
        }
        verificar("eliminarMin saca las claves de menor a mayor", salida.equals(List.of(0, 1, 2, 3, 4, 5, 6, 7, 8, 9)));
        verificar("La regla se cumple después de cada eliminarMin", reglaSiempre);
        verificar("Al sacar todo queda vacío", heap.estaVacio() && heap.peek() == null);
    }

    private static void pruebaDuplicados() {
        MinHeap heap = new MinHeap();
        int[] claves = {4, 2, 4, 2, 1, 1, 4};
        for (int c : claves) {
            heap.insertar(c, "d" + c);
        }
        List<Integer> salida = new ArrayList<>();
        while (!heap.estaVacio()) {
            salida.add(heap.eliminarMin().getClave());
        }
        verificar("Se permiten claves duplicadas", salida.equals(List.of(1, 1, 2, 2, 4, 4, 4)));
    }

    private static void pruebaUnSoloElemento() {
        MinHeap heap = new MinHeap();
        heap.insertar(7, "siete");
        NodoHeap sacado = heap.eliminarMin();
        verificar("Con un solo elemento, eliminarMin lo devuelve y deja vacío",
                sacado.getClave() == 7 && "siete".equals(sacado.getDato()) && heap.estaVacio());
        heap.insertar(3, "tres");
        verificar("Funciona al volver a insertar tras vaciarse", heap.peek().getClave() == 3);
    }

    private static void pruebaHeapify() {
        MinHeap heap = new MinHeap();
        heap.heapify(nodos(9, 4, 7, 1, 8, 2, 6, 3, 5));
        verificar("heapify deja una estructura que cumple la regla", cumpleRegla(heap));
        verificar("heapify conserva la cantidad de elementos", heap.getTamano() == 9);
        verificar("Después de heapify la cima es la clave más pequeña", heap.peek().getClave() == 1);
        verificar("Después de heapify, eliminarMin saca todo en orden",
                sacarTodo(heap).equals(List.of(1, 2, 3, 4, 5, 6, 7, 8, 9)));
    }

    private static void pruebaHeapifyReemplaza() {
        MinHeap heap = new MinHeap();
        heap.insertar(100, "viejo");
        heap.insertar(200, "viejo");
        heap.heapify(nodos(5, 3));
        verificar("heapify reemplaza el contenido anterior",
                heap.getTamano() == 2 && sacarTodo(heap).equals(List.of(3, 5)));
    }

    private static void pruebaHeapifyNoDependeDeLaListaOriginal() {
        MinHeap heap = new MinHeap();
        List<NodoHeap> lista = nodos(3, 1, 2);
        heap.heapify(lista);
        lista.clear();
        lista.add(new NodoHeap(-50, "intruso"));
        verificar("Cambiar la lista recibida después no altera el montículo",
                heap.getTamano() == 3 && heap.peek().getClave() == 1);
    }

    private static void pruebaHeapifyCasosBorde() {
        MinHeap heap = new MinHeap();
        heap.insertar(1, "x");
        heap.heapify(new ArrayList<>());
        verificar("heapify con lista vacía deja el montículo vacío", heap.estaVacio());

        heap.heapify(null);
        verificar("heapify con null deja el montículo vacío", heap.estaVacio());

        List<NodoHeap> conNulos = new ArrayList<>();
        conNulos.add(new NodoHeap(4, "a"));
        conNulos.add(null);
        conNulos.add(new NodoHeap(2, "b"));
        heap.heapify(conNulos);
        verificar("heapify ignora los elementos null", heap.getTamano() == 2 && heap.peek().getClave() == 2);

        heap.heapify(nodos(1, 2, 3, 4, 5));
        verificar("heapify con una lista ya ordenada sigue siendo válido", cumpleRegla(heap) && heap.peek().getClave() == 1);

        heap.heapify(nodos(5, 4, 3, 2, 1));
        verificar("heapify con una lista al revés queda válido", cumpleRegla(heap) && heap.peek().getClave() == 1);
    }

    // Inserciones y eliminaciones al azar comparadas con la PriorityQueue de Java
    private static void pruebaAleatoria() {
        boolean todoBien = true;
        String error = null;
        int operaciones = 0;

        for (long semilla = 1; semilla <= 50 && todoBien; semilla++) {
            Random azar = new Random(semilla);
            MinHeap heap = new MinHeap();
            PriorityQueue<Integer> referencia = new PriorityQueue<>();

            for (int paso = 0; paso < 500 && todoBien; paso++) {
                if (azar.nextInt(10) < 6) {
                    int clave = azar.nextInt(60) - 10; // incluye negativos y repetidos
                    heap.insertar(clave, "d" + clave);
                    referencia.add(clave);
                } else {
                    NodoHeap sacado = heap.eliminarMin();
                    Integer esperado = referencia.poll();
                    if ((sacado == null) != (esperado == null)
                            || (sacado != null && sacado.getClave() != esperado)) {
                        todoBien = false;
                        error = "semilla " + semilla + ", paso " + paso + ": eliminarMin devolvió "
                                + sacado + " y se esperaba " + esperado;
                    }
                }
                operaciones++;

                if (todoBien) {
                    Integer cimaEsperada = referencia.peek();
                    NodoHeap cima = heap.peek();
                    if (!cumpleRegla(heap) || heap.getTamano() != referencia.size()
                            || (cima == null) != (cimaEsperada == null)
                            || (cima != null && cima.getClave() != cimaEsperada)) {
                        todoBien = false;
                        error = "semilla " + semilla + ", paso " + paso + ": el montículo quedó inválido";
                    }
                }
            }
        }
        verificar("Prueba aleatoria (" + operaciones + " operaciones) contra PriorityQueue"
                + (error == null ? "" : " -> " + error), todoBien);
    }

    // heapify con listas al azar: debe quedar válido y sacar todo en orden
    private static void pruebaHeapifyAleatoria() {
        boolean todoBien = true;
        for (long semilla = 1; semilla <= 300 && todoBien; semilla++) {
            Random azar = new Random(semilla);
            int n = azar.nextInt(40);
            List<NodoHeap> lista = new ArrayList<>();
            List<Integer> esperado = new ArrayList<>();
            for (int i = 0; i < n; i++) {
                int clave = azar.nextInt(30);
                lista.add(new NodoHeap(clave, "d" + clave));
                esperado.add(clave);
            }
            Collections.sort(esperado);

            MinHeap heap = new MinHeap();
            heap.heapify(lista);
            todoBien = cumpleRegla(heap) && sacarTodo(heap).equals(esperado);
        }
        verificar("heapify con 300 listas al azar (con repetidos) siempre queda válido", todoBien);
    }

    // ---------------------------------------------------------- utilidades

    // Revisa que cada padre tenga una clave menor o igual que la de sus hijos
    private static boolean cumpleRegla(MinHeap heap) {
        List<NodoHeap> arreglo = heap.getMonticulo();
        for (int i = 1; i < arreglo.size(); i++) {
            int padre = (i - 1) / 2;
            if (arreglo.get(padre).getClave() > arreglo.get(i).getClave()) {
                return false;
            }
        }
        return true;
    }

    private static List<NodoHeap> nodos(int... claves) {
        List<NodoHeap> lista = new ArrayList<>();
        for (int c : claves) {
            lista.add(new NodoHeap(c, "d" + c));
        }
        return lista;
    }

    private static List<Integer> sacarTodo(MinHeap heap) {
        List<Integer> salida = new ArrayList<>();
        while (!heap.estaVacio()) {
            salida.add(heap.eliminarMin().getClave());
        }
        return salida;
    }

    private static void verificar(String descripcion, boolean condicion) {
        if (condicion) {
            aprobadas++;
            System.out.println("[OK]    " + descripcion);
        } else {
            fallidas++;
            System.out.println("[FALLA] " + descripcion);
        }
    }
}
