package co.edu.udec.poo.emmanuel.grandet.domain.model;
public class Area {
    private String nombre;
    private Empleado jefe;
    public Area(String nombre, Empleado jefe) { this.nombre=nombre; this.jefe=jefe; }
    public String getNombre(){return nombre;} public Empleado getJefe(){return jefe;}
    public String toString(){return nombre+(jefe==null?"":" (Jefe: "+jefe.getNombre()+")");}
}
