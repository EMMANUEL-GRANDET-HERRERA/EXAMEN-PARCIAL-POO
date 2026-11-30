package co.edu.udec.poo.emmanuel.grandet.domain.model;
public class DetalleSolicitud {
    private Bien bien; private int cantidad; private double valorUnitario;
    public DetalleSolicitud(Bien bien,int cantidad,double valorUnitario){this.bien=bien;this.cantidad=cantidad;this.valorUnitario=valorUnitario;}
    public Bien getBien(){return bien;} public int getCantidad(){return cantidad;} public double getValorUnitario(){return valorUnitario;} public double getTotal(){return cantidad*valorUnitario;}
    public String toString(){return bien.getNombre()+" | Cantidad: "+cantidad+" | Unitario: $"+valorUnitario+" | Total: $"+getTotal();}
}
