package co.edu.udec.poo.emmanuel.grandet.domain.model;
public class Empleado {
    private String cedula, nombre, cargo;
    private Area area;
    public Empleado(String cedula,String nombre,String cargo,Area area){this.cedula=cedula;this.nombre=nombre;this.cargo=cargo;this.area=area;}
    public String getCedula(){return cedula;} public String getNombre(){return nombre;} public String getCargo(){return cargo;} public Area getArea(){return area;}
    public String toString(){return nombre+" | CC: "+cedula+" | "+cargo+" | Área: "+(area==null?"Sin área":area.getNombre());}
}
