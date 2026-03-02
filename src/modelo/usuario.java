package modelo;

public class usuario {

    private int id;
    private String nombre;
    private String contra;
    private int rol;
    private int empleado;

    public usuario() {
        this.id = 0;
        this.nombre = "";
        this.contra = "";
        this.rol = 0;
        this.empleado = 0;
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

}
