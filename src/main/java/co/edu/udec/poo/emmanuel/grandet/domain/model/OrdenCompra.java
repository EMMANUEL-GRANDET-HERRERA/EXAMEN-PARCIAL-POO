package co.edu.udec.poo.emmanuel.grandet.domain.model;
import java.time.LocalDate; import java.util.*;
public class OrdenCompra {
    public enum Estado { PENDIENTE_APROBACION, APROBADA, RECHAZADA, EN_ENTREGA, COMPLETADA }
    private int numero; private Proveedor proveedor; private LocalDate fecha,fechaEntrega; private List<DetalleOrden> detalles=new ArrayList<>(); private Estado estado=Estado.PENDIENTE_APROBACION;
    public OrdenCompra(int numero,Proveedor proveedor,LocalDate fecha,LocalDate fechaEntrega){this.numero=numero;this.proveedor=proveedor;this.fecha=fecha;this.fechaEntrega=fechaEntrega;}
    public void agregarDetalle(DetalleOrden d){detalles.add(d);} public void aprobar(){estado=Estado.APROBADA;} public void rechazar(){estado=Estado.RECHAZADA;}
    public int getNumero(){return numero;} public Proveedor getProveedor(){return proveedor;} public LocalDate getFecha(){return fecha;} public LocalDate getFechaEntrega(){return fechaEntrega;} public List<DetalleOrden> getDetalles(){return Collections.unmodifiableList(detalles);} public Estado getEstado(){return estado;} public double getTotal(){return detalles.stream().mapToDouble(DetalleOrden::getTotal).sum();}
    public String toString(){return "Orden #"+numero+" | "+proveedor.getNombre()+" | "+estado+" | Entrega: "+fechaEntrega+" | Total: $"+getTotal();}
}
