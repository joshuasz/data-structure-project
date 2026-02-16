
package ProyectoFinal;


public class NodoEmpleado {
    private Empleado e;
    private NodoEmpleado next;

    public NodoEmpleado(Empleado e){
        this.e = e;
    }

    public Empleado getE() {
        return this.e;
    }

    public void setE(Empleado e) {
        this.e = e;
    }

    public NodoEmpleado getNext() {
        return next;
    }

    public void setNext(NodoEmpleado next) {
        this.next = next;
    }

    @Override
    public String toString() {
        return e.toString();
    }

    
    
    

    
    
}
