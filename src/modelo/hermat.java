package modelo;

public class hermat {

    private int id;
    private int herramienta;
    private int materia;
    private String herram;
    private String materiap;
    private String usuario;

    public hermat() {

    }

    public hermat(int herramienta, int materia) {
        this.herramienta = herramienta;
        this.materia = materia;

    }

    public hermat(int id, int herramienta, int materia) {
        this.id = id;
        this.herramienta = herramienta;
        this.materia = materia;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getHerramienta() {
        return herramienta;
    }

    public void setHerramienta(int herramienta) {
        this.herramienta = herramienta;
    }

    public int getMateria() {
        return materia;
    }

    public void setMateria(int materia) {
        this.materia = materia;
    }

    public String getHerram() {
        return herram;
    }

    public void setHerram(String herram) {
        this.herram = herram;
    }

    public String getMateriap() {
        return materiap;
    }

    public void setMateriap(String materiap) {
        this.materiap = materiap;
    }

    public String getUsuario() {
        return usuario;
    }

    public void setUsuario(String usuarios) {
        this.usuario = usuarios;
    }

    
    
}
