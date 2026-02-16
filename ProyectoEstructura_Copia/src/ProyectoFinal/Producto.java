package ProyectoFinal;

public class Producto{
    
    private String modeloproducto;
    private double idProducto;
    private String talla;
    private double precioProducto;
    private double cantidadProducto;

    public Producto(String modeloproducto, double idProducto, String talla, double precioProducto, double cantidadProducto) {
        this.modeloproducto = modeloproducto;
        this.idProducto = idProducto;
        this.talla = talla;
        this.precioProducto = precioProducto;
        this.cantidadProducto = cantidadProducto;
    }

    public String getModeloproducto() {
        return modeloproducto;
    }

    public void setModeloproducto(String modeloproducto) {
        this.modeloproducto = modeloproducto;
    }

    public double getIdProducto() {
        return idProducto;
    }

    public void setIdProducto(double idProducto) {
        this.idProducto = idProducto;
    }

    public String getTalla() {
        return talla;
    }

    public void setTalla(String talla) {
        this.talla = talla;
    }

    public double getPrecioProducto() {
        return precioProducto;
    }

    public void setPrecioProducto(double precioProducto) {
        this.precioProducto = precioProducto;
    }

    public double getCantidadProducto() {
        return cantidadProducto;
    }

    public void setCantidadProducto(double cantidadProducto) {
        this.cantidadProducto = cantidadProducto;
    }

    @Override
    public String toString() {
        return "Producto{" + "modeloproducto=" + modeloproducto + ", idProducto=" + idProducto + ", talla=" + talla + ", precioProducto=" + precioProducto + ", cantidadProducto=" + cantidadProducto + '}';
    }
    
    
}
