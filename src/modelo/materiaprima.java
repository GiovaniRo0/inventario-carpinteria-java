package modelo;

public class materiaprima {

    private int id;
    private String tamaño;
    private String madera;
    private int pedido;
    private String usuario;

    public materiaprima() {

    }

    public materiaprima(String tamaño, String madera, int pedido) {
        this.tamaño = tamaño;
        this.madera = madera;
        this.pedido = pedido;
   
    }

    public materiaprima(int id, String tamaño, String madera, int pedido) {
        this.id = id;
        this.tamaño = tamaño;
        this.madera = madera;
        this.pedido = pedido;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getTamaño() {
        return tamaño;
    }

    public void setTamaño(String tamaño) {
        this.tamaño = tamaño;
    }

    public String getMadera() {
        return madera;
    }

    public void setMadera(String madera) {
        this.madera = madera;
    }

    public int getPedido() {
        return pedido;
    }

    public void setPedido(int pedido) {
        this.pedido = pedido;
    }

    public String getUsuario() {
        return usuario;
    }

    public void setUsuario(String usuario) {
        this.usuario = usuario;
    }
    
}
