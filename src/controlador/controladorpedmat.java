package controlador;

import java.awt.Dimension;
import java.awt.HeadlessException;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JOptionPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;
import modelo.pedmat;
import vista.detpedmatvista;
import vista.pedmatvista;

public class controladorpedmat implements ActionListener {

    pedmat pedmat = new pedmat();
    pedmatvista vista = new pedmatvista();
    DefaultTableModel modelotabla = new DefaultTableModel();

    private int id = 0;
    private int proveedor;
    private int total;
    private int usuario;
    private String fecha;

    ConexionBD conexion = new ConexionBD();
    Connection con;
    PreparedStatement ps;
    ResultSet rs;

    public List listar() {
        String sql = "SELECT pm.id, per.Nombre AS nombre_proveedor, pm.total, u.nombre AS nombre_usuario, pm.fechadellegada "
                + "FROM pedmat pm "
                + "INNER JOIN proveedor p ON pm.proveedor = p.noproveedor "
                + "INNER JOIN persona per ON p.persona = per.id "
                + "INNER JOIN usuario u ON pm.usuario = u.Id";
        List<pedmat> lista = new ArrayList<>();
        try {
            con = conexion.conectarbasedatos();
            ps = con.prepareStatement(sql);
            rs = ps.executeQuery();
            while (rs.next()) {
                pedmat pedmat = new pedmat();
                pedmat.setId(rs.getInt("id"));
                pedmat.setProv(rs.getString("nombre_proveedor"));
                pedmat.setTotal(rs.getInt("total"));
                pedmat.setUsa(rs.getString("nombre_usuario"));
                pedmat.setFecha(rs.getString("fechadellegada"));

                lista.add(pedmat);
            }
        } catch (SQLException e) {
            System.out.println("error al listardao: " + e);
        }
        return lista;
    }
    public void setUsuario(String nombre) {
        pedmat.setUsuarios(nombre);
    }

    private int obtenerrol() {
        int idRol = 0;
        String nombreCompleto = pedmat.getUsuarios();

        String sql = "SELECT rol FROM usuario WHERE nombre =?";
        try {
            ps = con.prepareStatement(sql);
            ps.setString(1, nombreCompleto);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                idRol = rs.getInt("rol");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return idRol;
    }

    public void control() {
        if (obtenerrol() == 1) {
        } else if (obtenerrol() == 2) {
            vista.agregar.setEnabled(false);
            vista.borrar.setEnabled(false);
            vista.actualizar.setEnabled(false);
        } else if (obtenerrol() == 3) {
            vista.actualizar.setEnabled(false);
            vista.borrar.setEnabled(false);
        }
    }
    public void inicializarUsuario(String nombreUsuario) {
        setUsuario(nombreUsuario);
        control();
    }

    public void listarcomboproveedor() {
        try {
            String snl = "SELECT p.Nombre FROM proveedor e INNER JOIN persona p ON e.persona = p.id";
            try (PreparedStatement ps = con.prepareStatement(snl)) {
                try (ResultSet rs = ps.executeQuery()) {
                    while (rs.next()) {
                        vista.getProveedorcombo().addItem(rs.getString("Nombre"));
                    }
                }
            }
        } catch (SQLException e) {
            System.out.println("error en listar rol" + e);
        }

    }

    private int obtenerIdproveedorSeleccionado() {
        int idRol = 0;
        String nombreCompleto = vista.getProveedorcombo().getSelectedItem().toString();

        String sql = "SELECT e.noproveedor FROM proveedor e INNER JOIN persona p ON e.persona = p.id WHERE p.Nombre = ?";
        try {
            ps = con.prepareStatement(sql);
            ps.setString(1, nombreCompleto);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                idRol = rs.getInt("noproveedor");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return idRol;
    }

    public void listarcombousuario() {
        try {
            String snl = "SELECT nombre FROM usuario";
            try (PreparedStatement ps = con.prepareStatement(snl)) {
                try (ResultSet rs = ps.executeQuery()) {
                    while (rs.next()) {
                        vista.getUsuariocombo().addItem(rs.getString("nombre"));
                    }
                }
            }
        } catch (SQLException e) {
            System.out.println("error en listar rol" + e);
        }

    }

    private int obtenerIdusuarioSeleccionado() {
        int idRol = 0;
        String nombreCompleto = vista.getUsuariocombo().getSelectedItem().toString();

        String sql = "SELECT id FROM usuario WHERE nombre = ?";
        try {
            ps = con.prepareStatement(sql);
            ps.setString(1, nombreCompleto);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                idRol = rs.getInt("id");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return idRol;
    }

    public void agregar(pedmat pedmat) {
        String sql = "insert into pedmat(proveedor,total,usuario,fechadellegada) values(?, ?, ?, ?)";

        try {
            con = conexion.conectarbasedatos();
            ps = con.prepareStatement(sql);
            ps.setInt(1, pedmat.getProveedor());
            ps.setInt(2, pedmat.getTotal());
            ps.setInt(3, pedmat.getUsuario());
            ps.setString(4, pedmat.getFecha());
            ps.executeUpdate();

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Error al agregar cliente: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            System.out.println("Error en agregardao" + e);

        }
    }

    public void actualizar(pedmat pedmat) {
        String sql = "UPDATE pedmat SET proveedor = ?, total = ?, usuario = ?,fechadellegada = ? WHERE id = ?";

        try {
            con = conexion.conectarbasedatos();
            ps = con.prepareStatement(sql);
            ps.setInt(1, pedmat.getProveedor());
            ps.setInt(2, pedmat.getTotal());
            ps.setInt(3, pedmat.getUsuario());
            ps.setString(4, pedmat.getFecha());
            ps.setInt(5, pedmat.getId());

            ps.executeUpdate();

        } catch (SQLException e) {
            System.out.println("error en actualizardao: " + e);
        }

    }

    public void borrar(int id) {
        String sql = "delete from pedmat where id=" + id;
        try {
            con = conexion.conectarbasedatos();
            ps = con.prepareStatement(sql);
            ps.executeUpdate();           
            JOptionPane.showMessageDialog(null, "Registro borrado");
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "No se puede borrar ese pedido ", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    public controladorpedmat(pedmatvista vista) {
        this.vista = vista;
        vista.setVisible(true);
        agregareventos();
        listartabla();
        listarcomboproveedor();
        listarcombousuario();
    }

    private void agregareventos() {
        vista.getAgregar().addActionListener(this);
        vista.getActualizar().addActionListener(this);
        vista.getBorrar().addActionListener(this);
        vista.getLimpiar().addActionListener(this);
        vista.detallepedmat.addActionListener(this);
        vista.getTabla1().addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent e) {
                llenascampos(e);
            }
        });
    }

    private void listartabla() {
        String[] titulos = new String[]{"ID", "Proveedor", "Total", "Usuario", "Fecha de llegada"};
        modelotabla = new DefaultTableModel(titulos, 0);
        List<pedmat> listamat = listar();
        for (pedmat ped : listamat) {
            modelotabla.addRow(new Object[]{ped.getId(), ped.getProv(), ped.getTotal(), ped.getUsa(), ped.getFecha()});
        }
        vista.getTabla1().setModel(modelotabla);
        vista.getTabla1().setPreferredSize(new Dimension(450, modelotabla.getRowCount() * 16));
    }

    private void llenascampos(MouseEvent e) {
        JTable target = (JTable) e.getSource();
        int filaSeleccionada = target.getSelectedRow();
        if (filaSeleccionada != -1) { // Verificar si hay una fila seleccionada
            id = (int) vista.getTabla1().getModel().getValueAt(target.getSelectedRow(), 0);
            vista.getTotaltext().setText(vista.getTabla1().getModel().getValueAt(filaSeleccionada, 2).toString());
            vista.getFechatext().setText(vista.getTabla1().getModel().getValueAt(filaSeleccionada, 4).toString());

        }
    }

    private boolean validardatos() {
        if ("".equals(vista.getTotaltext().getText()) || "".equals(vista.getFechatext().getText())) {
            JOptionPane.showMessageDialog(null, "Los campos no pueden estar vacios ", "Error", JOptionPane.ERROR_MESSAGE);
            return false;
        }
        return true;
    }

    private boolean cargardatos() {
        int pro = obtenerIdproveedorSeleccionado();
        int us = obtenerIdusuarioSeleccionado();
        try {
            proveedor = pro;
            total = Integer.parseInt(vista.getTotaltext().getText());
            usuario = us;
            fecha = vista.getFechatext().getText();

            return true;
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(null, "Error al cargar datos: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            System.out.println("Error al cargar datos: " + e);
            return false;
        }
    }

    private void limpiarcampos() {
        vista.getTotaltext().setText("");
        vista.getFechatext().setText("");

        id = 0;
        total = 0;
        proveedor = 0;
        usuario = 0;
        fecha = "";

    }

    private void agregarpersona() {
        try {
            if (validardatos()) {
                if (cargardatos()) {
                    pedmat ped = new pedmat(proveedor, total, usuario, fecha);
                    agregar(ped);
                    JOptionPane.showMessageDialog(null, "Registro exitoso");
                    limpiarcampos();
                }
            }
        } catch (HeadlessException e) {
            JOptionPane.showMessageDialog(null, "Esa persona ya esta registrada ", "Error", JOptionPane.ERROR_MESSAGE);
            System.out.println("Error al agregarC: " + e);
        } finally {
            listartabla();
        }
    }

    private void actualizarpersona() {
        try {
            if (validardatos()) {
                if (cargardatos()) {
                    pedmat personano = new pedmat(id, proveedor, total, usuario, fecha);
                    actualizar(personano);
                    JOptionPane.showMessageDialog(null, "Registro actualizado");
                    limpiarcampos();
                }
            }
        } catch (HeadlessException e) {
            System.out.println("Error actualizarC: " + e);
        } finally {
            listartabla();
        }
    }

    private void borrarpersona() {
        try {
            borrar(id);
            if (id != 0) {
                limpiarcampos();
            } else {
                JOptionPane.showMessageDialog(null, "Debe seleccionar un campo ", "Error", JOptionPane.ERROR_MESSAGE);

            }
        } catch (HeadlessException e) {
            System.out.println("Error en borrarC: " + e);
        } finally {
            listartabla();
        }
    }
    public void abrirVentanadetallepedido(String nombreUsuario) {
        detpedmatvista vista1 = new detpedmatvista();
        controladordetpedmat controlador = new controladordetpedmat(vista1);
        controlador.inicializarUsuario(nombreUsuario);
    }
    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == vista.agregar) {
            agregarpersona();
        }
        if (e.getSource() == vista.actualizar) {
            actualizarpersona();
        }
        if (e.getSource() == vista.borrar) {
            borrarpersona();
        }
        if (e.getSource() == vista.limpiar) {
            limpiarcampos();
        }
        if(e.getSource() == vista.detallepedmat){
           String gg = pedmat.getUsuarios();
            abrirVentanadetallepedido(gg);
        }
    }
}
