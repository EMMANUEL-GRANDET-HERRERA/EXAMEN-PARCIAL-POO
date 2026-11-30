package co.edu.udec.poo.emmanuel.grandet.domain.model;
import java.time.LocalDate; import java.util.*;
public class SolicitudCompra {
    public enum Estado { PENDIENTE_JEFE, PENDIENTE_FINANCIERO, AUTORIZADA, RECHAZADA }
    private int numero; private LocalDate fecha; private Empleado responsable; private CentroCosto centroCosto; private RubroPresupuestal rubro;
    private List<DetalleSolicitud> detalles=new ArrayList<>(); private Estado estado=Estado.PENDIENTE_JEFE; private boolean jefeAprobo,financieroAprobo;
    public SolicitudCompra(int numero,LocalDate fecha,Empleado responsable,CentroCosto centroCosto,RubroPresupuestal rubro){this.numero=numero;this.fecha=fecha;this.responsable=responsable;this.centroCosto=centroCosto;this.rubro=rubro;}
    public void agregarDetalle(DetalleSolicitud d){detalles.add(d);} public void aprobarJefe(){jefeAprobo=true;estado=Estado.PENDIENTE_FINANCIERO;} public void aprobarFinanciero(){if(jefeAprobo){financieroAprobo=true;estado=Estado.AUTORIZADA;}} public void rechazar(){estado=Estado.RECHAZADA;}
    public int getNumero(){return numero;} public LocalDate getFecha(){return fecha;} public Empleado getResponsable(){return responsable;} public CentroCosto getCentroCosto(){return centroCosto;} public RubroPresupuestal getRubro(){return rubro;} public List<DetalleSolicitud> getDetalles(){return Collections.unmodifiableList(detalles);} public Estado getEstado(){return estado;} public double getTotal(){return detalles.stream().mapToDouble(DetalleSolicitud::getTotal).sum();}
    public String toString(){return "Solicitud #"+numero+" | "+fecha+" | "+responsable.getNombre()+" | "+estado+" | Total: $"+getTotal();}
}
