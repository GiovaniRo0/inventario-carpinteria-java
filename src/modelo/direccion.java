package modelo;

public class direccion {

    private int id;
    private String estado;
    private String municipio;
    private String colonia;
    private String calle;
    private int noedificio;
    private String usuario;

    public direccion() {

    }

    public direccion(String estado, String municipio, String colonia, String calle, int noedificio) {
        this.estado = estado;
        this.municipio = municipio;
        this.colonia = colonia;
        this.calle = calle;
        this.noedificio = noedificio;
    }

    public direccion(int id, String estado, String municipio, String colonia, String calle, int noedificio) {
        this.id = id;
        this.estado = estado;
        this.municipio = municipio;
        this.colonia = colonia;
        this.calle = calle;
        this.noedificio = noedificio;
        
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public String getMunicipio() {
        return municipio;
    }

    public void setMunicipio(String municipio) {
        this.municipio = municipio;
    }

    public String getColonia() {
        return colonia;
    }

    public void setColonia(String colonia) {
        this.colonia = colonia;
    }

    public String getCalle() {
        return calle;
    }

    public void setCalle(String calle) {
        this.calle = calle;
    }

    public int getNoedificio() {
        return noedificio;
    }

    public void setNoedificio(int noedificio) {
        this.noedificio = noedificio;
    }

    public String getUsuario() {
        return usuario;
    }

    public void setUsuario(String usuario) {
        this.usuario = usuario;
    }
    
}
