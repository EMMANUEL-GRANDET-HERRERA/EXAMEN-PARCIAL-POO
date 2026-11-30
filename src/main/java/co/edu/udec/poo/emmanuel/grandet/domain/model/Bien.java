package co.edu.udec.poo.emmanuel.grandet.domain.model;
public class Bien {
    public enum Tipo { DEVOLUTIVO, INMUEBLE, CONSUMIBLE }
    private String codigoUniversal,nombre,unidadMedida; private Tipo tipo; private int stock;
    public Bien(String codigoUniversal,String nombre,String unidadMedida,Tipo tipo){this.codigoUniversal=codigoUniversal;this.nombre=nombre;this.unidadMedida=unidadMedida;this.tipo=tipo;this.stock=0;}
    public String getCodigoUniversal(){return codigoUniversal;} public String getNombre(){return nombre;} public String getUnidadMedida(){return unidadMedida;} public Tipo getTipo(){return tipo;} public int getStock(){return stock;}
    public void aumentarStock(int cantidad){if(cantidad>0)stock+=cantidad;} public boolean disminuirStock(int cantidad){if(cantidad>0&&stock>=cantidad){stock-=cantidad;return true;}return false;}
    public String toString(){return codigoUniversal+" - "+nombre+" ("+tipo+") | Stock: "+stock+" "+unidadMedida;}
}
