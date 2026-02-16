package ProyectoFinal;
import Tienda.*;

public class Main {
public static Shop shop = new Shop();
    public static void main(String[] args) {
        AgregarCliente cliente = new AgregarCliente();
        AgregarProducto producto = new AgregarProducto();
        PilaEmpleado empleado = new PilaEmpleado();
        AgregarFactura factura = new AgregarFactura();
        AgregarNumEnvios envio = new AgregarNumEnvios();
        shop.setVisible(true);
    }

}
