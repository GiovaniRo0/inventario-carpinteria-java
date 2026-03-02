package modelo;

public class cliente {

    private int nocliente;
    private int persona;
    private String nombre;
    private String usuario;

    public cliente() {

    }

    public cliente(int nocliente) {
        this.nocliente = nocliente;

    }

    public cliente(int nocliente, int persona) {
        this.nocliente = nocliente;
        this.persona = persona;

    }

    public int getNocliente() {
        return nocliente;
    }

    public void setNocliente(int nocliente) {
        this.nocliente = nocliente;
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
