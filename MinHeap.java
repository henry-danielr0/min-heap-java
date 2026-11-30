import java.util.ArrayList;
import java.util.List;

/**
 * Montículo mínimo (min-heap) implementado con un ArrayList.
 *
 * Regla de orden: la clave de cada nodo es menor o igual que la de sus hijos, así que
 * el elemento con la clave más pequeña siempre está en la cima (posición 0).
 * Se permiten claves repetidas.
 *
 * Aunque se dibuja como un árbol binario, se guarda en un arreglo. Para el nodo en la
 * posición i:
 *   - hijo izquierdo: 2i + 1
 *   - hijo derecho:   2i + 2
 *   - padre:          (i - 1) / 2   (la cima, i = 0, no tiene padre)
 */
public class MinHeap {

    // Atributo
    private ArrayList<NodoHeap> monticulo;

    // Constructor: el montículo empieza vacío
    public MinHeap() {
        monticulo = new ArrayList<>();
    }

    // ============================== CONSULTAS ==============================

    public boolean estaVacio() {
        return monticulo.isEmpty();
    }

    public int getTamano() {
        return monticulo.size();
    }

    // Devuelve una copia del contenido, en el orden del arreglo (para mostrarlo o probarlo)
    public List<NodoHeap> getMonticulo() {
        return new ArrayList<>(monticulo);
    }

    // Devuelve la cima (la clave más pequeña) sin quitarla, o null si está vacío
    public NodoHeap peek() {
        return estaVacio() ? null : monticulo.get(0);
    }

    // ============================== INSERCIÓN ==============================

    // Crea un nodo nuevo, lo pone al final del arreglo y lo sube hasta su lugar
    public void insertar(int clave, String dato) {
        monticulo.add(new NodoHeap(clave, dato));
        upHeapify(monticulo.size() - 1);
    }

    // Sube el nodo de la posición i: si es menor que su padre, se intercambian y se
    // vuelve a revisar desde la nueva posición, hasta que el orden se cumpla o llegue a la cima
    private void upHeapify(int i) {
        if (i == 0) {
            return; // la cima no tiene padre
        }
        int padre = (i - 1) / 2;
        if (clave(i) < clave(padre)) {
            intercambiar(i, padre);
            upHeapify(padre); // recursión: sigue subiendo
        }
    }

    // ============================== ELIMINACIÓN ==============================

    // Quita y devuelve la cima (la clave más pequeña), o null si el montículo está vacío.
    // El último elemento pasa a la cima y se baja hasta su lugar.
    public NodoHeap eliminarMin() {
        if (estaVacio()) {
            return null;
        }
        NodoHeap cima = monticulo.get(0);
        NodoHeap ultimo = monticulo.remove(monticulo.size() - 1);

        if (!estaVacio()) {
            monticulo.set(0, ultimo);
            downHeapify(0);
        }
        return cima;
    }

    // Baja el nodo de la posición i: si alguno de sus hijos es menor, se intercambia con
    // el hijo más pequeño y se vuelve a revisar desde la nueva posición, hasta que el
    // orden se cumpla o el nodo llegue a una hoja
    private void downHeapify(int i) {
        int izquierdo = 2 * i + 1;
        int derecho = 2 * i + 2;
        int menor = i;

        if (izquierdo < monticulo.size() && clave(izquierdo) < clave(menor)) {
            menor = izquierdo;
        }
        if (derecho < monticulo.size() && clave(derecho) < clave(menor)) {
            menor = derecho;
        }
        if (menor != i) {
            intercambiar(i, menor);
            downHeapify(menor); // recursión: sigue bajando
        }
    }

    // ============================== HEAPIFY ==============================

    // Convierte un arreglo desordenado en un montículo válido y reemplaza el contenido
    // anterior del montículo por ese resultado. Los elementos null se ignoran.
    //
    // Se recorren los nodos que tienen hijos, desde el último hasta la cima, y a cada uno
    // se le aplica downHeapify. Las hojas no se revisan porque, al no tener hijos, ya
    // cumplen la regla. Así se ordena todo el arreglo en tiempo O(n).
    public void heapify(List<NodoHeap> arreglo) {
        ArrayList<NodoHeap> nuevo = new ArrayList<>();
        if (arreglo != null) {
            for (NodoHeap nodo : arreglo) {
                if (nodo != null) {
                    nuevo.add(nodo);
                }
            }
        }
        monticulo = nuevo; // se trabaja sobre una copia, no sobre la lista recibida

        for (int i = monticulo.size() / 2 - 1; i >= 0; i--) {
            downHeapify(i);
        }
    }

    // ============================== AUXILIARES ==============================

    private int clave(int i) {
        return monticulo.get(i).getClave();
    }

    private void intercambiar(int a, int b) {
        NodoHeap temporal = monticulo.get(a);
        monticulo.set(a, monticulo.get(b));
        monticulo.set(b, temporal);
    }

    // ============================== IMPRESIÓN ==============================

    // Muestra el arreglo tal como está guardado, con la posición de cada elemento
    public void imprimirArreglo() {
        for (int i = 0; i < monticulo.size(); i++) {
            System.out.println("  [" + i + "] " + monticulo.get(i));
        }
    }

    // Muestra el montículo con forma de árbol, empezando por la cima
    public void imprimirArbol() {
        if (!estaVacio()) {
            imprimirNodo(0, "", true);
        }
    }

    // Impresión recursiva: cada nodo imprime a sus hijos (2i + 1 y 2i + 2) un nivel más adentro
    private void imprimirNodo(int i, String indentacion, boolean esUltimo) {
        System.out.println(indentacion + "+- " + monticulo.get(i));
        String nuevaIndentacion = indentacion + (esUltimo ? "   " : "|  ");

        int izquierdo = 2 * i + 1;
        int derecho = 2 * i + 2;
        if (izquierdo < monticulo.size()) {
            imprimirNodo(izquierdo, nuevaIndentacion, derecho >= monticulo.size());
        }
        if (derecho < monticulo.size()) {
            imprimirNodo(derecho, nuevaIndentacion, true);
        }
    }
}
