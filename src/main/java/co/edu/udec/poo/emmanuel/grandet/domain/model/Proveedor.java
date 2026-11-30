package co.edu.udec.poo.emmanuel.grandet.domain.model;
public class Proveedor {
    private String nit,nombre,telefono;
    public Proveedor(String nit,String nombre,String telefono){this.nit=nit;this.nombre=nombre;this.telefono=telefono;}
    public String getNit(){return nit;} public String getNombre(){return nombre;} public String getTelefono(){return telefono;}
    public String toString(){return nombre+" | NIT: "+nit+" | Tel: "+telefono;}
}
