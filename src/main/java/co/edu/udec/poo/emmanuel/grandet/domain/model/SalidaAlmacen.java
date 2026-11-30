package co.edu.udec.poo.emmanuel.grandet.domain.model;
import java.time.LocalDate; import java.util.*;
public class SalidaAlmacen {
    private int numero; private Empleado responsable; private LocalDate fechaSalida,fechaEntrega; private Area destino; private List<DetalleSalida> detalles=new ArrayList<>();
    public SalidaAlmacen(int numero,Empleado responsable,LocalDate fechaSalida,LocalDate fechaEntrega,Area destino){this.numero=numero;this.responsable=responsable;this.fechaSalida=fechaSalida;this.fechaEntrega=fechaEntrega;this.destino=destino;}
    public boolean agregarDetalle(DetalleSalida d){if(d.getBien().disminuirStock(d.getCantidad())){detalles.add(d);return true;}return false;}
    public int getNumero(){return numero;} public Empleado getResponsable(){return responsable;} public LocalDate getFechaSalida(){return fechaSalida;} public LocalDate getFechaEntrega(){return fechaEntrega;} public Area getDestino(){return destino;} public List<DetalleSalida> getDetalles(){return Collections.unmodifiableList(detalles);}
    public String toString(){return "Salida #"+numero+" | "+destino.getNombre()+" | Responsable: "+responsable.getNombre()+" | "+fechaSalida;}
}
