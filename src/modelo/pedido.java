package modelo;


public class pedido {

    private int nopedido;
    private String fecha;
    private int cliente;
    private int valor;
    private int usuario;
    private String clien;
    private String usa;
    private String usuarios;

    public pedido() {

    }

    public pedido(String fecha, int cliente, int valor, int usuario) {
        this.fecha = fecha;
        this.cliente = cliente;
        this.valor = valor;
        this.usuario = usuario;
    }

    public pedido(int nopedido, String fecha, int cliente, int valor, int usuario) {
        this.nopedido = nopedido;
        this.fecha = fecha;
        this.cliente = cliente;
        this.valor = valor;
        this.usuario = usuario;
    }

    public int getNopedido() {
        return nopedido;
    }

    public void setNopedido(int nopedido) {
        this.nopedido = nopedido;
    }

    public String getFecha() {
        return fecha;
    }

    public void setFecha(String fecha) {
        this.fecha = fecha;
    }

    public int getCliente() {
        return cliente;
    }

    public void setCliente(int cliente) {
        this.cliente = cliente;
    }

    public int getValor() {
        return valor;
    }

    public void setValor(int valor) {
        this.valor = valor;
    }

    public int getUsuario() {
        return usuario;
    }

    public void setUsuario(int usuario) {
        this.usuario = usuario;
    }

    public String getClien() {
        return clien;
    }

    public void setClien(String clien) {
        this.clien = clien;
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
