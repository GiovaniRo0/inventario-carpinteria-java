package modelo;

public class proveedor {

    private int noproveedor;
    private int persona;
    private String empresa;
    private String per;
    private String usuarios;

    public proveedor() {

    }

    public proveedor(int persona, String empresa) {
        this.persona = persona;
        this.empresa = empresa;
    }

    public proveedor(int noproveedor, int persona, String empresa) {
        this.noproveedor = noproveedor;
        this.persona = persona;
        this.empresa = empresa;

    }

    public int getNoproveedor() {
        return noproveedor;
    }

    public void setNoproveedor(int noproveedor) {
        this.noproveedor = noproveedor;
    }

    public int getPersona() {
        return persona;
    }

    public void setPersona(int persona) {
        this.persona = persona;
    }

    public String getEmpresa() {
        return empresa;
    }

    public void setEmpresa(String empresa) {
        this.empresa = empresa;
    }

    public String getPer() {
        return per;
    }

    public void setPer(String per) {
        this.per = per;
    }

    public String getUsuarios() {
        return usuarios;
    }

    public void setUsuarios(String usuarios) {
        this.usuarios = usuarios;
    }

    
}
