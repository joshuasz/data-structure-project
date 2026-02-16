
package ProyectoFinal;

import javax.swing.JOptionPane;


public class ColaEnvios {
    private NodoEnvio inicio;
    private NodoEnvio ultimo;
    private int tamano;
    
    public ColaEnvios(){
        this.inicio = null;
        this.ultimo = null;
        this.tamano = 0;
    }
    
    
    
    public boolean esVacia(){
        return (inicio == null);
    }
    
    public ColaEnvios insertarFinal(int dato){
        if(esVacia()){
            NodoEnvio ne = new NodoEnvio(dato);
            inicio = ne;
            ultimo = ne;
            ne.anterior = null;
            ne.next = null;
        } else {
            NodoEnvio ne = new NodoEnvio(dato);
            inicio.next = null;
            ne.anterior = ultimo;
            ultimo.next = ne;
            ultimo = ne;
        } this.tamano++;
        return this;
    }
    
    public ColaEnvios insertarInicio(int dato) {
        if(esVacia()){
            NodoEnvio ne = new NodoEnvio(dato);
            inicio = ne;
            ultimo = ne;
            ne.anterior = null;
            ne.next = null;
        } else {
            NodoEnvio ne = new NodoEnvio(dato);
            ne.next = inicio;
            inicio.anterior = ne;
            ne.anterior = null;
            inicio = ne;
        } this.tamano++;
        return this;
    }
    
    public NodoEnvio eliminarFinal(){
        NodoEnvio eliminar = null;
        if(this.inicio == null) {
            JOptionPane.showMessageDialog(null, "La lista se encuentra vacia", "Mensaje", JOptionPane.ERROR_MESSAGE);
            return null;
        } if (inicio == ultimo) {
            inicio = null;
            ultimo = null;
        } else {
            NodoEnvio actual = inicio;
            while (actual.next != ultimo){
                actual = actual.next;
            } 
            eliminar = actual.next;
            actual.next = null;
            eliminar.anterior = null;
            ultimo = actual;
        }
        this.tamano++;
        return eliminar;
    }
    
    public NodoEnvio eliminarInicio(){
        NodoEnvio eliminar = null;
        if(this.inicio == null) {
            JOptionPane.showMessageDialog(null, "La lista se encuentra vacia", "Mensaje", JOptionPane.ERROR_MESSAGE);
            return null;
        }
        if (inicio == ultimo) {
            inicio = null;
            ultimo = null;
        } else {
            NodoEnvio actual = inicio.next;
            inicio = null;
            inicio = actual;
        }
        this.tamano++;
        return eliminar;
    }
    
    public String imprimirSiguiente(){
        if(this.tamano!=0){
            NodoEnvio temp = inicio;
            String str="";
            for (int i=0;i<this.tamano;i++){
                str+=temp.toString();
                temp=temp.next;
            }
            return str;
        }
        return null;
    }
    public String imprimirAnterior(){
        if(this.tamano!=0){
            NodoEnvio temp = ultimo;
            String str="";
            for (int i=0;i<this.tamano;i++){
                str+=temp.toString();
                temp=temp.anterior;
            }
            return str;
        }
        return null;
    }
    
//    public void insertarFinal(NodoEnvio ne){
//        if (esVacia()){
//            inicio = ne;
//            ultimo = ne;
//            ultimo.setNext(inicio);
////            inicio.setAnterior(null);
//        } else {
//            ultimo.setNext(ne);
//            ne.setNext(inicio);
//            ultimo = ne;
//        }
//    }
//    
//    public void agregarInicio(NodoEnvio ne) {
//        if (esVacia()) {
//            inicio = ne;
//            ultimo = ne;
//            ne.setNext(inicio);
//        } else {
//            inicio.setNext(ne);
//            ne.setNext(inicio);
//            inicio = ne;
//        }
//    }
//    
//    public void eliminarFinal() throws Exception{
//        if (esVacia()){
//            throw new Exception("La lista se encuentra vacia!");
//        } else {
//            if ( this.ultimo == this.inicio) {
//                ultimo = null;
//                inicio = null;
//                throw new Exception("No hay mas nodos que eliminar!");
//            } else {
//                NodoEnvio aux = inicio;
//                while (aux.getNext() != ultimo) {
//                    aux = aux.getNext();
//                }
//                aux.setNext(inicio);
//                ultimo = aux;
//                JOptionPane.showConfirmDialog(null, "El nodo ha sido eliminado!");
//            }
//        }
//    }
//    
//    public void eliminarInicio() throws Exception{
//        if(esVacia()) {
//            throw new Exception("La lista se encuentra Vacia!");
//        } else {
//            if (this.inicio == this.ultimo) {
//                inicio = null;
//                ultimo = null;
//                throw new Exception("No hay mas nodos que eliminar!");
//            } else {
//                NodoEnvio aux = inicio;
//                while(aux.getNext() != ultimo) {
//                    aux = aux.getNext();
//                }
//                aux.setNext(inicio);
//                ultimo = aux;
//                JOptionPane.showMessageDialog(null, "El nodo ha sido eliminado!");
//                tamano--;
//            }
//        }
//    }
//    
//    public String mostrarLista() throws Exception {
//        String resultado = "";
//        if (esVacia()) {
//            throw new Exception("La lista se encuentra vacia!");
//        } else {
//            int contador = 0;
//            NodoEnvio aux = inicio;
//            while (contador < gettamano()) {
//                resultado += aux.getDato();
//                aux = aux.getNext();
//                contador++;
//            }
//        }
//        return resultado;
//    }
//
//    public NodoEnvio getInicio() {
//        return inicio;
//    }
//
//    public void setInicio(NodoEnvio inicio) {
//        this.inicio = inicio;
//    }
//
//    public NodoEnvio getUltimo() {
//        return ultimo;
//    }
//
//    public void setUltimo(NodoEnvio ultimo) {
//        this.ultimo = ultimo;
//    }
//
//    public int gettamano() {
//        return tamano;
//    }
//
//    public void settamano(int tamano) {
//        this.tamano = tamano;
//    }

    
}
