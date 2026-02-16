/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ProyectoFinal;

public class Factura {

    private double ccedula;
    private String ccliente;
    private double iidProducto;
    private String pproducto;
    private double pprecio;
    private double iidVendedor;
    private String vvendedor;

    public Factura(double ccedula, String ccliente, double iidProducto, String pproducto, double pprecio, double iidVendedor, String vvendedor) {
        this.ccedula = ccedula;
        this.ccliente = ccliente;
        this.iidProducto = iidProducto;
        this.pproducto = pproducto;
        this.pprecio = pprecio;
        this.iidVendedor = iidVendedor;
        this.vvendedor = vvendedor;
    }

    public double getCcedula() {
        return ccedula;
    }

    public void setCcedula(double ccedula) {
        this.ccedula = ccedula;
    }

    public String getCcliente() {
        return ccliente;
    }

    public void setCcliente(String ccliente) {
        this.ccliente = ccliente;
    }

    public double getIidProducto() {
        return iidProducto;
    }

    public void setIidProducto(double iidProducto) {
        this.iidProducto = iidProducto;
    }

    public String getPproducto() {
        return pproducto;
    }

    public void setPproducto(String pproducto) {
        this.pproducto = pproducto;
    }

    public double getPprecio() {
        return pprecio;
    }

    public void setPprecio(double pprecio) {
        this.pprecio = pprecio;
    }

    public double getIidVendedor() {
        return iidVendedor;
    }

    public void setIidVendedor(double iidVendedor) {
        this.iidVendedor = iidVendedor;
    }

    public String getVvendedor() {
        return vvendedor;
    }

    public void setVvendedor(String vvendedor) {
        this.vvendedor = vvendedor;
    }

    @Override
    public String toString() {
        return "Factura{" + "ccedula=" + ccedula + ", ccliente=" + ccliente + ", iidProducto=" + iidProducto + ", pproducto=" + pproducto + ", pprecio=" + pprecio + ", iidVendedor=" + iidVendedor + ", vvendedor=" + vvendedor + '}';
    }
    
    
}
