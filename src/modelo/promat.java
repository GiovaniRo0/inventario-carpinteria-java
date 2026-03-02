package modelo;

public class promat {

    private int id;
    private int producto;
    private int materia;
    private String pro;
    private String mat;
    private String usuario;
    
    public promat() {

    }

    public promat(int producto, int materia) {
        this.producto = producto;
        this.materia = materia;

    }

    public promat(int id, int producto, int materia) {
        this.id = id;
        this.producto = producto;
        this.materia = materia;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getProducto() {
        return producto;
    }

    public void setProducto(int producto) {
        this.producto = producto;
    }

    public int getMateria() {
        return materia;
    }

    public void setMateria(int materia) {
        this.materia = materia;
    }

    public String getPro() {
        return pro;
    }

    public void setPro(String pro) {
        this.pro = pro;
    }

    public String getMat() {
        return mat;
    }

    public void setMat(String mat) {
        this.mat = mat;
    }

    public String getUsuario() {
        return usuario;
    }

    public void setUsuario(String usuario) {
        this.usuario = usuario;
    }
    
    
    
}
