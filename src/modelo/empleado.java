package modelo;

public class empleado {

    private int noempleado;
    private int persona;
    private String nombre;
    private String usuario;

    public empleado() {

    }

    public empleado(int noempleado) {
        this.noempleado = noempleado;

    }

    public empleado(int noempleado, int persona) {
        this.noempleado = noempleado;
        this.persona = persona;

    }

    public int getNoempleado() {
        return noempleado;
    }

    public void setNoempleado(int noempleado) {
        this.noempleado = noempleado;
    }

    public int getPersona() {
        return persona;
    }

    public void setPersona(int persona) {
        this.persona = persona;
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
