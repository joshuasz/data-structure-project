
package ProyectoFinal;

/**
 *
 * @author Joshua
 */
public class NodoCliente {
    private Cliente dato;
    private NodoCliente next;

    public NodoCliente() {
    }

    public NodoCliente(Cliente dato) {
        this.dato = dato;
    }

    public Cliente getDato() {
        return dato;
    }

    public void setDato(Cliente dato) {
        this.dato = dato;
    }

    public NodoCliente getNext() {
        return next;
    }

    public void setNext(NodoCliente next) {
        this.next = next;
    }

    @Override
    public String toString() {
        return "NodoCliente{" + "dato=" + dato + '}';
    }

    
    
    
}
