package modelo;

public class producto {
    private int noproducto;
    private String nombre;
    private String descripcion;
    private String usuario;
    
    public producto() {

    }

    public producto(String nombre, String descripcion) {
        this.nombre = nombre;
        this.descripcion = descripcion;
   
    }

    public producto(int noproducto, String nombre, String descripcion) {
        this.noproducto = noproducto;
        this.nombre = nombre;
        this.descripcion = descripcion;

    }

    public int getNoproducto() {
        return noproducto;
    }

    public void setNoproducto(int noproducto) {
        this.noproducto = noproducto;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public String getUsuario() {
        return usuario;
    }

    public void setUsuario(String usuario) {
        this.usuario = usuario;
    }
    
}
