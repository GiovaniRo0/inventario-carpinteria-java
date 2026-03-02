package controlador;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import vista.menuvista;
import vista.clientevista;
import vista.direccionvista;
import vista.empleadovista;
import vista.hermatvista;
import vista.herramientasvista;
import vista.login;
import vista.materiaprimavista;
import vista.pedidovista;
import vista.pedmatvista;
import vista.personavista;
import vista.productovista;
import vista.promatvista;
import vista.proveedorvista;
import vista.registrovista;

public class controladormenu implements ActionListener {

    menuvista vista = new menuvista();

    public controladormenu(menuvista vista) {
        this.vista = vista;
        vista.setVisible(true);
        agregareventos();
    }

    public void setDatosusuario(String nombre) {
        vista.usu.setText(nombre);
    }

    private void agregareventos() {
        vista.getGpersonas().addActionListener(this);
        vista.getUsuarios().addActionListener(this);
        vista.getEmpleados().addActionListener(this);
        vista.getDireccion().addActionListener(this);
        vista.getProductos().addActionListener(this);
        vista.getClientes().addActionListener(this);
        vista.getPedidos().addActionListener(this);
        vista.getMatprim().addActionListener(this);
        vista.getHerra().addActionListener(this);
        vista.getProveedor().addActionListener(this);
        vista.getPedmat().addActionListener(this);
        vista.getHermat().addActionListener(this);
        vista.getMatprod().addActionListener(this);

        vista.getSalir().addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                login vista1 = new login();
                controladorusuario con = new controladorusuario(vista1);
                vista.dispose();
            }
        });

    }

    public void abrirVentanaPersona(String nombreUsuario) {
        personavista vista1 = new personavista();
        controladorpersona controlador = new controladorpersona(vista1);
        controlador.inicializarUsuario(nombreUsuario);
    }

    public void abrirVentanacliente(String nombreUsuario) {
        clientevista vista2 = new clientevista();
        controladorcliente controlador = new controladorcliente(vista2);
        controlador.inicializarUsuario(nombreUsuario);
    }

    public void abrirVentanadireccion(String nombreUsuario) {
        direccionvista vista3 = new direccionvista();
        controladordireccion controlador = new controladordireccion(vista3);
        controlador.inicializarUsuario(nombreUsuario);
    }

    public void abrirVentanaempleado(String nombreUsuario) {
        empleadovista vista2 = new empleadovista();
        controladorempleado controlador = new controladorempleado(vista2);
        controlador.inicializarUsuario(nombreUsuario);
    }

    public void abrirVentanahermat(String nombreUsuario) {
        hermatvista vista1 = new hermatvista();
        controladorhermat controlador = new controladorhermat(vista1);
        controlador.inicializarUsuario(nombreUsuario);
    }

    public void abrirVentanaherramientas(String nombreUsuario) {
        herramientasvista vista3 = new herramientasvista();
        controladorherramientas controlador = new controladorherramientas(vista3);
        controlador.inicializarUsuario(nombreUsuario);
    }

    public void abrirVentanamateriaprima(String nombreUsuario) {
        materiaprimavista vista1 = new materiaprimavista();
        controladormateriaprima controlador = new controladormateriaprima(vista1);
        controlador.inicializarUsuario(nombreUsuario);
    }

    public void abrirVentanapedido(String nombreUsuario) {
        pedidovista vista1 = new pedidovista();
        controladorpedido controlador = new controladorpedido(vista1);
        controlador.inicializarUsuario(nombreUsuario);
    }

    public void abrirVentanaPedidomat(String nombreUsuario) {
        pedmatvista vista1 = new pedmatvista();
        controladorpedmat controlador = new controladorpedmat(vista1);
        controlador.inicializarUsuario(nombreUsuario);
    }

    public void abrirVentanaProducto(String nombreUsuario) {
        productovista vista1 = new productovista();
        controladorproducto controlador = new controladorproducto(vista1);
        controlador.inicializarUsuario(nombreUsuario);
    }

    public void abrirVentanaPromat(String nombreUsuario) {
        promatvista vista1 = new promatvista();
        controladorpromat controlador = new controladorpromat(vista1);
        controlador.inicializarUsuario(nombreUsuario);
    }

    public void abrirVentanaProveedor(String nombreUsuario) {
        proveedorvista vista1 = new proveedorvista();
        controladorproveedor controlador = new controladorproveedor(vista1);
        controlador.inicializarUsuario(nombreUsuario);
    }

    public void abrirVentanaregistro(String nombreUsuario) {
        registrovista vista1 = new registrovista();
        controladorregistro controlador = new controladorregistro(vista1);
        controlador.inicializarUsuario(nombreUsuario);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == vista.gpersonas) {
            String fhh = vista.usu.getText();
            abrirVentanaPersona(fhh);
        }
        if (e.getSource() == vista.usuarios) {
            String fhh = vista.usu.getText();
            abrirVentanaregistro(fhh);
        }
        if (e.getSource() == vista.clientes) {
            String fhh = vista.usu.getText();
            abrirVentanacliente(fhh);

        }
        if (e.getSource() == vista.direccion) {
            String fhh = vista.usu.getText();
            abrirVentanadireccion(fhh);

        }
        if (e.getSource() == vista.empleados) {
            String fhh = vista.usu.getText();
            abrirVentanaempleado(fhh);

        }
        if (e.getSource() == vista.hermat) {
            String fhh = vista.usu.getText();
            abrirVentanahermat(fhh);

        }
        if (e.getSource() == vista.herra) {
            String fhh = vista.usu.getText();
            abrirVentanaherramientas(fhh);

        }
        if (e.getSource() == vista.matprim) {
            String fhh = vista.usu.getText();
            abrirVentanamateriaprima(fhh);

        }
        if (e.getSource() == vista.matprod) {
            String fhh = vista.usu.getText();
            abrirVentanaPromat(fhh);

        }
        if (e.getSource() == vista.pedidos) {
            String fhh = vista.usu.getText();
            abrirVentanapedido(fhh);

        }
        if (e.getSource() == vista.pedmat) {
            String fhh = vista.usu.getText();
            abrirVentanaPedidomat(fhh);
        }
        if (e.getSource() == vista.productos) {
            String fhh = vista.usu.getText();
            abrirVentanaProducto(fhh);

        }
        if (e.getSource() == vista.proveedor) {
            String fhh = vista.usu.getText();
            abrirVentanaProveedor(fhh);

        }

    }

}
