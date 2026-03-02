package modelo;

public class pedmat {

    private int id;
    private int proveedor;
    private int total;
    private int usuario;
    private String fecha;
    private String prov;
    private String usa;
    private String usuarios;

    public pedmat() {

    }

    public pedmat(int proveedor, int total, int usuario, String fecha) {
        this.proveedor = proveedor;
        this.total = total;
        this.usuario = usuario;
        this.fecha = fecha;
    }

    public pedmat(int id, int proveedor, int total, int usuario, String fecha) {
        this.id = id;
        this.proveedor = proveedor;
        this.total = total;
        this.usuario = usuario;
        this.fecha = fecha;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getProveedor() {
        return proveedor;
    }

    public void setProveedor(int proveedor) {
        this.proveedor = proveedor;
    }

    public int getTotal() {
        return total;
    }

    public void setTotal(int total) {
        this.total = total;
    }

    public int getUsuario() {
        return usuario;
    }

    public void setUsuario(int usuario) {
        this.usuario = usuario;
    }

    public String getFecha() {
        return fecha;
    }

    public void setFecha(String fecha) {
        this.fecha = fecha;
    }

    public String getProv() {
        return prov;
    }

    public void setProv(String prov) {
        this.prov = prov;
    }

    public String getUsa() {
        return usa;
    }

    public void setUsa(String usa) {
        this.usa = usa;
    }

    public String getUsuarios() {
        return usuarios;
    }

    public void setUsuarios(String usuarios) {
        this.usuarios = usuarios;
    }
    
}
