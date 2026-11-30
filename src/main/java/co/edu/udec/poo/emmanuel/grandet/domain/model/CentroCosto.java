package co.edu.udec.poo.emmanuel.grandet.domain.model;
public class CentroCosto {
    private String codigo,nombre; private Empleado responsable;
    public CentroCosto(String codigo,String nombre,Empleado responsable){this.codigo=codigo;this.nombre=nombre;this.responsable=responsable;}
    public String getCodigo(){return codigo;} public String getNombre(){return nombre;} public Empleado getResponsable(){return responsable;}
    public String toString(){return codigo+" - "+nombre+" (Responsable: "+(responsable==null?"N/A":responsable.getNombre())+")";}
}
