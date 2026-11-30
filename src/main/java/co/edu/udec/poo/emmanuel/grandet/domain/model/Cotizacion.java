package co.edu.udec.poo.emmanuel.grandet.domain.model;
import java.time.LocalDate; import java.util.*;
public class Cotizacion {
    private int numero; private LocalDate fecha; private Proveedor proveedor; private SolicitudCompra solicitud; private List<DetalleCotizacion> detalles=new ArrayList<>();
    public Cotizacion(int numero,LocalDate fecha,Proveedor proveedor,SolicitudCompra solicitud){this.numero=numero;this.fecha=fecha;this.proveedor=proveedor;this.solicitud=solicitud;}
    public void agregarDetalle(DetalleCotizacion d){detalles.add(d);} public int getNumero(){return numero;} public LocalDate getFecha(){return fecha;} public Proveedor getProveedor(){return proveedor;} public SolicitudCompra getSolicitud(){return solicitud;} public List<DetalleCotizacion> getDetalles(){return Collections.unmodifiableList(detalles);} public double getTotal(){return detalles.stream().mapToDouble(DetalleCotizacion::getTotal).sum();}
    public String toString(){return "Cotización #"+numero+" | "+proveedor.getNombre()+" | Solicitud #"+solicitud.getNumero()+" | Total: $"+getTotal();}
}
