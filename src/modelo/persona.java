package modelo;

public class persona {

    private int id;
    private String curp;
    private String nombre;
    private String appat;
    private String apmat;
    private String telefono;
    private int direccion;
    private String dir;
    private String usuario;

    public persona() {

    }

    public persona(String curp, String nombre, String appat, String apmat, String telefono, int direccion) {
        this.curp = curp;
        this.nombre = nombre;
        this.appat = appat;
        this.apmat = apmat;
        this.telefono = telefono;
        this.direccion = direccion;
    }

    public persona(int id, String curp, String nombre, String appat, String apmat, String telefono, int direccion) {
        this.id = id;
        this.curp = curp;
        this.nombre = nombre;
        this.appat = appat;
        this.apmat = apmat;
        this.telefono = telefono;
        this.direccion = direccion;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getCurp() {
        return curp;
    }

    public void setCurp(String curp) {
        this.curp = curp;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getAppat() {
        return appat;
    }

    public void setAppat(String appat) {
        this.appat = appat;
    }

    public String getApmat() {
        return apmat;
    }

    public void setApmat(String apmat) {
        this.apmat = apmat;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public int getDireccion() {
        return direccion;
    }

    public void setDireccion(int direccion) {
        this.direccion = direccion;
    }

    public String getDir() {
        return dir;
    }

    public void setDir(String dir) {
        this.dir = dir;
    }

    public String getUsuario() {
        return usuario;
    }

    public void setUsuario(String usuario) {
        this.usuario = usuario;
    }

}
