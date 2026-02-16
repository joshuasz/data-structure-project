
package ProyectoFinal;

public class NodoFactura {
    private Factura dato;
    private NodoFactura next;

    public NodoFactura() {
    }

    public NodoFactura(Factura dato) {
        this.dato = dato;
    }

    public Factura getDato() {
        return dato;
    }

    public void setDato(Factura dato) {
        this.dato = dato;
    }

    public NodoFactura getNext() {
        return next;
    }

    public void setNext(NodoFactura next) {
        this.next = next;
    }

    @Override
    public String toString() {
        return "NodoFactura{" + "dato=" + dato + '}';
    }

    

    
    
    
}
