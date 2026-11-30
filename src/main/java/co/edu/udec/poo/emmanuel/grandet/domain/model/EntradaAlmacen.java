package co.edu.udec.poo.emmanuel.grandet.domain.model;
import java.time.LocalDate; import java.util.*;
public class EntradaAlmacen {
    private int numero; private LocalDate fecha; private String numeroFactura; private Proveedor proveedor; private List<DetalleEntrada> detalles=new ArrayList<>();
    public EntradaAlmacen(int numero,LocalDate fecha,String numeroFactura,Proveedor proveedor){this.numero=numero;this.fecha=fecha;this.numeroFactura=numeroFactura;this.proveedor=proveedor;}
    public void agregarDetalle(DetalleEntrada d){detalles.add(d);d.getBien().aumentarStock(d.getCantidad());} public int getNumero(){return numero;} public LocalDate getFecha(){return fecha;} public String getNumeroFactura(){return numeroFactura;} public Proveedor getProveedor(){return proveedor;} public List<DetalleEntrada> getDetalles(){return Collections.unmodifiableList(detalles);}
    public int getTotalBienes(){return detalles.stream().mapToInt(DetalleEntrada::getCantidad).sum();} public double getValorTotal(){return 0;}
    public String toString(){return "Entrada #"+numero+" | Factura "+numeroFactura+" | "+proveedor.getNombre()+" | Cantidad de bienes: "+getTotalBienes();}
}
