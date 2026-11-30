package co.edu.udec.poo.emmanuel.grandet.domain.model;
import java.time.LocalDate;
public class UbicacionInventario {
    private String codigoInterno,direccion; private Bien bien; private Empleado responsable; private LocalDate fechaEntrega;
    public UbicacionInventario(String codigoInterno,Bien bien,Empleado responsable,LocalDate fechaEntrega,String direccion){this.codigoInterno=codigoInterno;this.bien=bien;this.responsable=responsable;this.fechaEntrega=fechaEntrega;this.direccion=direccion;}
    public String getCodigoInterno(){return codigoInterno;} public Bien getBien(){return bien;} public Empleado getResponsable(){return responsable;} public LocalDate getFechaEntrega(){return fechaEntrega;} public String getDireccion(){return direccion;}
    public String toString(){return codigoInterno+" | "+bien.getNombre()+" | Ubicación: "+direccion+" | Responsable: "+responsable.getNombre();}
}
