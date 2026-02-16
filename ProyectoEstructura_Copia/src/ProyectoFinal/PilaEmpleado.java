package ProyectoFinal;
import java.util.ArrayList;


public class PilaEmpleado {

    
    public void Push(Empleado e){
    pila.add(e);
    }
    
    
    public void Pop(){
        if(!pila.isEmpty()){
            
            pila.remove(0);
             
        }
    }
    
    
    
    public int Items(){
    return pila.size();
    }
    
    public void VaciarPila(){
        pila.clear();
    }
    public Empleado Ultimo(){
    Empleado eu=null;
    if(pila.size()>0)
    eu=pila.get(pila.size()-1);
    return eu;
    }
    public Empleado Primero(){
    Empleado ep=null;
    if(pila.size()>0)
    ep=pila.get(0);
    return ep;
        }
    
    public String esVacia(){
        String e="";
        
        if (pila.size()==0){
            e="si";
        }else{
        e="no";        
        }
        return e;
    }
    public Empleado getEmpleado(int i){
    Empleado ee;
    ee=pila.get(i);
        return ee;
    }
    
    public ArrayList Verpila(){
    return pila;
    }

    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    ArrayList<Empleado> pila = new ArrayList<Empleado>();
}
