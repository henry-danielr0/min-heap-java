/**
 * Elemento del montículo: una clave numérica (la prioridad) y un dato asociado.
 * Mientras más pequeña la clave, más cerca de la cima queda el nodo.
 */
public class NodoHeap {

    // Atributos
    private final int clave;
    private final String dato;

    // Constructor
    public NodoHeap(int clave, String dato) {
        this.clave = clave;
        this.dato = dato;
    }

    // Getters
    public int getClave() {
        return clave;
    }

    public String getDato() {
        return dato;
    }

    @Override
    public String toString() {
        return clave + " (" + dato + ")";
    }
}
