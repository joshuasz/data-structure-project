
package ProyectoFinal;


public class ListaClientes {
    NodoCliente inicio;
    public void inertarCliente(Cliente c){
        if (inicio == null) {
            inicio = new NodoCliente(c);
        } else if (c.getCedula() < inicio.getDato().getCedula()) {
            NodoCliente aux = new NodoCliente(c);
            aux.setNext(inicio);
            inicio = aux;
        }else if (inicio.getNext() == null) {
            inicio.setNext(new NodoCliente(c));
        }else {
            NodoCliente aux = inicio;
            while (aux.getNext() != null && aux.getNext().getDato().getCedula() < c.getCedula()) {
                aux = aux.getNext();
            }
            
            NodoCliente temp = new NodoCliente(c);
            temp.setNext(aux.getNext());
            aux.setNext(temp);
        }
    }

    @Override
    public String toString() {
        NodoCliente aux = inicio;
        String s = "";
        while (aux != null) {
            s += aux +"\n";
            aux = aux.getNext();
        }
        return s;
    }
    
    
}
