package modelo;

public class detallepedido {

    private int id;
    private String nombre;
    private String descripcion;
    private int precio;
    private int total;
    private int pedido;
    private int cantidad;
    private int producto;
    private String produ;
    private String usuario;

    public detallepedido() {

    }

    public detallepedido(String descripcion, int precio, int total, int nopedido, int cantidad, String nombre, int producto) {
        this.descripcion = descripcion;
        this.precio = precio;
        this.total = total;
        this.pedido = nopedido;
        this.cantidad = cantidad;
        this.nombre = nombre;
        this.producto = producto;
    }

    public detallepedido(int id, String descripcion, int precio, int total, int nopedido, int cantidad, String nombre,int producto) {
        this.id = id;
        this.descripcion = descripcion;
        this.precio = precio;
        this.total = total;
        this.pedido = nopedido;
        this.cantidad = cantidad;
        this.nombre = nombre;
        this.producto = producto;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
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

    public int getPedido() {
        return pedido;
    }

    public void setPedido(int pedido) {
        this.pedido = pedido;
    }

    public int getCantidad() {
        return cantidad;
    }

    public void setCantidad(int cantidad) {
        this.cantidad = cantidad;
    }

    public int getProducto() {
        return producto;
    }

    public void setProducto(int producto) {
        this.producto = producto;
    }

    public String getProdu() {
        return produ;
    }

    public void setProdu(String produ) {
        this.produ = produ;
    }

    public String getUsuario() {
        return usuario;
    }

    public void setUsuario(String usuario) {
        this.usuario = usuario;
    }
    
    
}
