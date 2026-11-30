package co.edu.udec.poo.emmanuel.grandet.domain.model;
public class DetalleEntrada {
    private Bien bien; private int cantidad;
    public DetalleEntrada(Bien bien,int cantidad){this.bien=bien;this.cantidad=cantidad;}
    public Bien getBien(){return bien;} public int getCantidad(){return cantidad;}
    public String toString(){return bien.getNombre()+" | Recibido: "+cantidad;}
}
