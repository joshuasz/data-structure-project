package ProyectoFinal;

public class Empleado{
    private String idEmpleado;
    private String nombre;
    private String apellido;

    public Empleado(String id, String nom, String ape) {
        idEmpleado = id;
        nombre = nom;
        apellido = ape;
    }

    Empleado(){
        
    }
    public String getIdEmpleado() {
        return idEmpleado;
    }


    public String getNombre() {
        return nombre;
    }


    public String getApellido() {
        return apellido;
    }

    @Override
    public String toString() {
        return "Empleado{" + "idEmpleado=" + idEmpleado + ", nombre=" + nombre + ", apellido=" + apellido + '}';
    }
    
}
