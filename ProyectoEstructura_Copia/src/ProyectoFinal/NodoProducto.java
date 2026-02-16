
package ProyectoFinal;


public class NodoProducto {
    private Producto dato;
    private NodoProducto next;

    public NodoProducto() {
    }

    public NodoProducto(Producto dato) {
        this.dato = dato;
    }

    public Producto getDato() {
        return dato;
    }

    public void setDato(Producto dato) {
        this.dato = dato;
    }

    public NodoProducto getNext() {
        return next;
    }

    public void setNext(NodoProducto next) {
        this.next = next;
    }

    @Override
    public String toString() {
        return "NodoProducto{" + "dato=" + dato + '}';
    }
    
    
    
}
