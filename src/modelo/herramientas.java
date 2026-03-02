package modelo;

public class herramientas {

    private int noherramienta;
    private String marca;
    private int cantidad;
    private String Nombre;
    private String usuario;
    
    public herramientas() {

    }

    public herramientas(String marca, int cantidad, String Nombre) {
        this.marca = marca;
        this.cantidad = cantidad;
        this.Nombre = Nombre;
    }

    public herramientas(int noherramienta, String marca, int cantidad, String Nombre) {
        this.noherramienta = noherramienta;
        this.marca = marca;
        this.cantidad = cantidad;
        this.Nombre = Nombre;
    }

    public int getNoherramienta() {
        return noherramienta;
    }

    public void setNoherramienta(int noherramienta) {
        this.noherramienta = noherramienta;
    }

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public int getCantidad() {
        return cantidad;
    }

    public void setCantidad(int cantidad) {
        this.cantidad = cantidad;
    }

    public String getNombre() {
        return Nombre;
    }

    public void setNombre(String Nombre) {
        this.Nombre = Nombre;
    }

    public String getUsuario() {
        return usuario;
    }

    public void setUsuario(String usuario) {
        this.usuario = usuario;
    }

}
