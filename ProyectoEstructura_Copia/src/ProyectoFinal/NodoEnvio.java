package ProyectoFinal;

public class NodoEnvio {

    private int dato;
    NodoEnvio next;
    NodoEnvio anterior;

    public NodoEnvio(int dato) {
        this.dato = dato;
        this.next = null;
        this.anterior = null;
    }

    @Override
    public String toString() {
        return "-Numero : "+dato+"\n";
    }


}
