package ProyectoFinal;

public class Tienda{
    private double idTienda,cedulaTienda;
    private String nombreTienda, webTienda, direccionTienda, provinciaTienda;

    public Tienda(double idTienda, double cedulaTienda, String nombreTienda, String webTienda, String direccionTienda, String provinciaTienda) {
        this.idTienda = idTienda;
        this.cedulaTienda = cedulaTienda;
        this.nombreTienda = nombreTienda;
        this.webTienda = webTienda;
        this.direccionTienda = direccionTienda;
        this.provinciaTienda = provinciaTienda;
    }

    public double getIdTienda() {
        return idTienda;
    }

    public void setIdTienda(double idTienda) {
        this.idTienda = idTienda;
    }

    public double getCedulaTienda() {
        return cedulaTienda;
    }

    public void setCedulaTienda(double cedulaTienda) {
        this.cedulaTienda = cedulaTienda;
    }

    public String getNombreTienda() {
        return nombreTienda;
    }

    public void setNombreTienda(String nombreTienda) {
        this.nombreTienda = nombreTienda;
    }

    public String getWebTienda() {
        return webTienda;
    }

    public void setWebTienda(String webTienda) {
        this.webTienda = webTienda;
    }

    public String getDireccionTienda() {
        return direccionTienda;
    }

    public void setDireccionTienda(String direccionTienda) {
        this.direccionTienda = direccionTienda;
    }

    public String getProvinciaTienda() {
        return provinciaTienda;
    }

    public void setProvinciaTienda(String provinciaTienda) {
        this.provinciaTienda = provinciaTienda;
    }

    @Override
    public String toString() {
        return "Tienda{" + "idTienda=" + idTienda + ", cedulaTienda=" + cedulaTienda + ", nombreTienda=" + nombreTienda + ", webTienda=" + webTienda + ", direccionTienda=" + direccionTienda + ", provinciaTienda=" + provinciaTienda + '}';
    }
    
    
    
}
