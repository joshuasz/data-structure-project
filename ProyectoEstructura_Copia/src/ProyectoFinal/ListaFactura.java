
package ProyectoFinal;


public class ListaFactura {
     NodoFactura inicio;
    public void insertarFactura(Factura f){
        if (inicio == null) {
            inicio = new NodoFactura(f);
        } else if (f.getCcedula()< inicio.getDato().getCcedula()) {
            NodoFactura aux = new NodoFactura(f);
            aux.setNext(inicio);;
            inicio = aux;
            
        } else if (inicio.getNext() == null) {
            inicio.setNext(new NodoFactura(f));
        } else {
            NodoFactura aux = inicio;
            while (aux.getNext() != null && aux.getNext().getDato().getCcedula() < f.getCcedula()) {
                aux = aux.getNext();
            }
            NodoFactura temp = new NodoFactura(f);
            temp.setNext(aux.getNext());
            aux.setNext(temp);
        }
        
    }
    
    @Override
    public String toString() {
        NodoFactura aux = inicio;
        String s = "";
        while (aux != null) {
            s += aux +"\n";
            aux = aux.getNext();
        }
        return s;
    }
    

    
}
