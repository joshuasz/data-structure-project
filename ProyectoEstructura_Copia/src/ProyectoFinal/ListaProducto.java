
package ProyectoFinal;

public class ListaProducto {
    private NodoProducto inicio;
    
    
    public ListaProducto() {
        inicio = null;
       
    }
    
    public void insertarProducto(Producto p) {
        if (inicio == null){
            inicio = new NodoProducto(p);
            
        }else if (p.getIdProducto() < inicio.getDato().getIdProducto()){
            NodoProducto aux = new NodoProducto(p);
            aux.setNext(inicio);
            inicio = aux;
            
        } else if (inicio.getNext() == null){
            inicio.setNext(new NodoProducto(p));
            
        } else{
            NodoProducto aux = inicio;
            while (aux.getNext() != null && aux.getNext().getDato().getIdProducto() < p.getIdProducto()){
                aux = aux.getNext();
            }
            
            NodoProducto temp = new NodoProducto(p);
            temp.setNext(aux.getNext());
            aux.setNext(temp);
        }
    }
    
    
    
    
    @Override
    public String toString() {
       NodoProducto aux = inicio;
       String s = "";
       while (aux!=null){
           s+=aux+"\n";
           aux = aux.getNext();
       }
       return s;
    }

    
    
}
