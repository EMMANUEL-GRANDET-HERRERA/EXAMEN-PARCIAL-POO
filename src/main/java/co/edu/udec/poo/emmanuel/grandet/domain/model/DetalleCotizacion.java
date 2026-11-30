package co.edu.udec.poo.emmanuel.grandet.domain.model;
public class DetalleCotizacion {
    private Bien bien; private int cantidad; private double precioUnitario;
    public DetalleCotizacion(Bien bien,int cantidad,double precioUnitario){this.bien=bien;this.cantidad=cantidad;this.precioUnitario=precioUnitario;}
    public Bien getBien(){return bien;} public int getCantidad(){return cantidad;} public double getPrecioUnitario(){return precioUnitario;} public double getTotal(){return cantidad*precioUnitario;}
    public String toString(){return bien.getNombre()+" | "+cantidad+" x $"+precioUnitario;}
}
