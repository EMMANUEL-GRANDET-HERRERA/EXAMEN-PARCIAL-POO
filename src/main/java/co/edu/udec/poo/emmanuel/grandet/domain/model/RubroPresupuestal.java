package co.edu.udec.poo.emmanuel.grandet.domain.model;
public class RubroPresupuestal {
    private String codigo,nombre; private double presupuesto;
    public RubroPresupuestal(String codigo,String nombre,double presupuesto){this.codigo=codigo;this.nombre=nombre;this.presupuesto=presupuesto;}
    public String getCodigo(){return codigo;} public String getNombre(){return nombre;} public double getPresupuesto(){return presupuesto;}
    public String toString(){return codigo+" - "+nombre+" | Presupuesto: $"+presupuesto;}
}
