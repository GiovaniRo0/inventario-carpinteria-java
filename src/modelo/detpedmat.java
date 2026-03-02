package modelo;

public class detpedmat {

    private int id;
    private String nombre;
    private String descripcion;
    private int precio;
    private int total;
    private int nopedido;
    private int cantidad;
    private String usuario;
    
    public detpedmat() {

    }

    public detpedmat(String descripcion, int precio, int total, int nopedido, int cantidad,String nombre) {
        this.descripcion = descripcion;
        this.precio = precio;
        this.total = total;
        this.nopedido = nopedido;
        this.cantidad = cantidad;
        this.nombre = nombre;
    }

    public detpedmat(int id, String descripcion, int precio, int total, int nopedido, int cantidad,String nombre) {
        this.id = id;
        this.descripcion = descripcion;
        this.precio = precio;
        this.total = total;
        this.nopedido = nopedido;
        this.cantidad = cantidad;
        this.nombre = nombre;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public int getPrecio() {
        return precio;
    }

    public void setPrecio(int precio) {
        this.precio = precio;
    }

    public int getTotal() {
        return total;
    }

    public void setTotal(int total) {
        this.total = total;
    }

    public int getNopedido() {
        return nopedido;
    }

    public void setNopedido(int nopedido) {
        this.nopedido = nopedido;
    }

    public int getCantidad() {
        return cantidad;
    }

    public void setCantidad(int cantidad) {
        this.cantidad = cantidad;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getUsuario() {
        return usuario;
    }

    public void setUsuario(String usuario) {
        this.usuario = usuario;
    }

}
