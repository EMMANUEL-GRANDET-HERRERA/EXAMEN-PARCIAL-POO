package co.edu.udec.poo.emmanuel.grandet.domain.model;
public class DetalleOrden {
    private Bien bien; private int cantidad; private int despachada; private double precioUnitario;
    public DetalleOrden(Bien bien,int cantidad,double precioUnitario){this.bien=bien;this.cantidad=cantidad;this.precioUnitario=precioUnitario;}
    public Bien getBien(){return bien;} public int getCantidad(){return cantidad;} public int getDespachada(){return despachada;} public double getPrecioUnitario(){return precioUnitario;} public double getTotal(){return cantidad*precioUnitario;}
    public void registrarDespacho(int n){if(n>0&&despachada+n<=cantidad)despachada+=n;}
    public String toString(){return bien.getNombre()+" | Solicitada: "+cantidad+" | Despachada: "+despachada+" | Total: $"+getTotal();}
}
