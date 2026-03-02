package modelo;

public class registro {

    private int id;
    private String nombre;
    private String contra;
    private int rol;
    private int empleado;
    private String rolnombre;
    private String emple;
    private String cont;

    public registro() {

    }

    public registro(String nombre, String contra, int rol, int empleado) {
        this.nombre = nombre;
        this.contra = contra;
        this.rol = rol;
        this.empleado = empleado;
    }

    public registro(int id, String nombre, String contra, int rol, int empleado) {
        this.id = id;
        this.nombre = nombre;
        this.contra = contra;
        this.rol = rol;
        this.empleado = empleado;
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

    public String getContra() {
        return contra;
    }

    public void setContra(String contra) {
        this.contra = contra;
    }

    public int getRol() {
        return rol;
    }

    public void setRol(int rol) {
        this.rol = rol;
    }

    public int getEmpleado() {
        return empleado;
    }

    public void setEmpleado(int empleado) {
        this.empleado = empleado;
    }

    public String getRolnombre() {
        return rolnombre;
    }

    public void setRolnombre(String rolnombre) {
        this.rolnombre = rolnombre;
    }

    public String getEmple() {
        return emple;
    }

    public void setEmple(String emple) {
        this.emple = emple;
    }

    public String getCont() {
        return cont;
    }

    public void setCont(String cont) {
        this.cont = cont;
    }

}
