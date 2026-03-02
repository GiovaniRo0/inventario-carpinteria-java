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
import modelo.detpedmat;
import vista.detpedmatvista;

public class controladordetpedmat implements ActionListener {

    detpedmat detpedmat = new detpedmat();
    detpedmatvista vista = new detpedmatvista();
    DefaultTableModel modelotabla = new DefaultTableModel();

    private int id = 0;
    private String nombre;
    private String descripcion;
    private int precio;
    private int total;
    private int nopedido;
    private int cantidad;

    ConexionBD conexion = new ConexionBD();
    Connection con;
    PreparedStatement ps;
    ResultSet rs;

    public List listar() {
        String sql = "select * from pedmatdetalle";
        List<detpedmat> lista = new ArrayList<>();
        try {
            con = conexion.conectarbasedatos();
            ps = con.prepareStatement(sql);
            rs = ps.executeQuery();
            while (rs.next()) {
                detpedmat detpedmat = new detpedmat();
                detpedmat.setId(rs.getInt(1));
                detpedmat.setDescripcion(rs.getString(2));
                detpedmat.setPrecio(rs.getInt(3));
                detpedmat.setTotal(rs.getInt(4));
                detpedmat.setNopedido(rs.getInt(5));
                detpedmat.setCantidad(rs.getInt(6));
                detpedmat.setNombre(rs.getString(7));

                lista.add(detpedmat);
            }
        } catch (SQLException e) {
            System.out.println("error al listardao: " + e);
        }
        return lista;
    }

    public void setUsuario(String nombre) {
        detpedmat.setUsuario(nombre);
    }

    private int obtenerrol() {
        int idRol = 0;
        String nombreCompleto = detpedmat.getUsuario();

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
            vista.agreg.setEnabled(false);
            vista.bor.setEnabled(false);
            vista.actual.setEnabled(false);
        } else if (obtenerrol() == 3) {
            vista.actual.setEnabled(false);
            vista.bor.setEnabled(false);
        }
    }

    public void inicializarUsuario(String nombreUsuario) {
        setUsuario(nombreUsuario);
        control();
    }

    public void listarcombonopedido() {
        try {
            String snl = "SELECT  id FROM pedmat";
            try (PreparedStatement ps = con.prepareStatement(snl)) {
                try (ResultSet rs = ps.executeQuery()) {
                    while (rs.next()) {
                        vista.getPedidocombo().addItem(rs.getString("id"));
                    }
                }
            }
        } catch (SQLException e) {
            System.out.println("error en listar rol" + e);
        }

    }

    private int obtenerIdSeleccionadonopedido() {
        int idRol = 0;
        String rolSeleccionado = vista.getPedidocombo().getSelectedItem().toString();
        String sql = "SELECT id FROM pedmat WHERE id = ?";
        try {
            ps = con.prepareStatement(sql);
            ps.setString(1, rolSeleccionado);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                idRol = rs.getInt("id");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return idRol;
    }

    public void agregar(detpedmat detpedmat) {
        String sql = "insert into pedmatdetalle(descripcion,precio,total,nopedido,cantidad,nombre) values(?, ?, ?, ?, ?, ?)";

        try {
            con = conexion.conectarbasedatos();
            ps = con.prepareStatement(sql);
            ps.setString(1, detpedmat.getDescripcion());
            ps.setInt(2, detpedmat.getPrecio());
            ps.setInt(3, detpedmat.getTotal());
            ps.setInt(4, detpedmat.getNopedido());
            ps.setInt(5, detpedmat.getCantidad());
            ps.setString(6, detpedmat.getNombre());
            ps.executeUpdate();

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Error al agregar datos: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            System.out.println("Error en agregardao" + e);

        }
    }

    public void actualizar(detpedmat detpedmat) {
        String sql = "UPDATE pedmatdetalle SET  descripcion = ?, precio = ?, total = ?,nopedido = ?, cantidad = ?,nombre = ? WHERE id = ?";

        try {
            con = conexion.conectarbasedatos();
            ps = con.prepareStatement(sql);
            ps.setString(1, detpedmat.getDescripcion());
            ps.setInt(2, detpedmat.getPrecio());
            ps.setInt(3, detpedmat.getTotal());
            ps.setInt(4, detpedmat.getNopedido());
            ps.setInt(5, detpedmat.getCantidad());
            ps.setString(6, detpedmat.getNombre());
            ps.setInt(7, detpedmat.getId());

            ps.executeUpdate();

        } catch (SQLException e) {
            System.out.println("error en actualizardao: " + e);
        }

    }

    public void borrar(int id) {
        String sql = "delete from pedmatdetalle where id=" + id;
        try {
            con = conexion.conectarbasedatos();
            ps = con.prepareStatement(sql);
            ps.executeUpdate();
            JOptionPane.showMessageDialog(null, "Registro borrado");

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "No se puede borrar ese pedido ", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    public controladordetpedmat(detpedmatvista vista) {
        this.vista = vista;
        vista.setVisible(true);
        agregareventos();
        listartabla();
        listarcombonopedido();
    }

    private void agregareventos() {
        vista.getAgreg().addActionListener(this);
        vista.getLimpiar().addActionListener(this);
        vista.getActual().addActionListener(this);
        vista.getBor().addActionListener(this);
        vista.getTabla1().addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent e) {
                llenascampos(e);
            }
        });
    }

    private void listartabla() {
        String[] titulos = new String[]{"ID", "Nombre", "Descripcion", "Precio", "Total", "No pedido", "Cantidad"};
        modelotabla = new DefaultTableModel(titulos, 0);
        List<detpedmat> listamat = listar();
        for (detpedmat ped : listamat) {
            modelotabla.addRow(new Object[]{ped.getId(), ped.getNombre(), ped.getDescripcion(), ped.getPrecio(), ped.getTotal(), ped.getNopedido(), ped.getCantidad()});
        }
        vista.getTabla1().setModel(modelotabla);
        vista.getTabla1().setPreferredSize(new Dimension(450, modelotabla.getRowCount() * 16));
    }

    private void llenascampos(MouseEvent e) {
        JTable target = (JTable) e.getSource();
        int filaSeleccionada = target.getSelectedRow();
        if (filaSeleccionada != -1) { // Verificar si hay una fila seleccionada
            id = (int) vista.getTabla1().getModel().getValueAt(target.getSelectedRow(), 0);
            vista.getNombretext().setText(vista.getTabla1().getModel().getValueAt(filaSeleccionada, 1).toString());
            vista.getDescripcioentext().setText(vista.getTabla1().getModel().getValueAt(filaSeleccionada, 2).toString());
            vista.getPreciotext().setText(vista.getTabla1().getModel().getValueAt(filaSeleccionada, 3).toString());
            vista.getCantidadtext().setText(vista.getTabla1().getModel().getValueAt(filaSeleccionada, 6).toString());

        }
    }

    private boolean validardatos() {
        if ("".equals(vista.getDescripcioentext().getText()) || "".equals(vista.getPreciotext().getText())
                || "".equals(vista.getCantidadtext().getText()) || "".equals(vista.getNombretext().getText())) {
            JOptionPane.showMessageDialog(null, "Los campos no pueden estar vacios ", "Error", JOptionPane.ERROR_MESSAGE);
            return false;
        }
        return true;
    }

    private boolean cargardatos() {
        int ped = obtenerIdSeleccionadonopedido();
        int to = Integer.parseInt(vista.getPreciotext().getText()) * Integer.parseInt(vista.getCantidadtext().getText());
        try {
            descripcion = vista.getDescripcioentext().getText();
            precio = Integer.parseInt(vista.getPreciotext().getText());
            total = to;
            nopedido = ped;
            cantidad = Integer.parseInt(vista.getCantidadtext().getText());
            nombre = vista.getNombretext().getText();
            return true;
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(null, "Error al cargar datos: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            System.out.println("Error al cargar datos: " + e);
            return false;
        }
    }

    private void limpiarcampos() {
        vista.getDescripcioentext().setText("");
        vista.getPreciotext().setText("");
        vista.getCantidadtext().setText("");
        vista.getNombretext().setText("");

        id = 0;
        descripcion = "";
        precio = 0;
        total = 0;
        nopedido = 0;
        cantidad = 0;
        nombre = "";
    }

    private void agregarpersona() {
        try {
            if (validardatos()) {
                if (cargardatos()) {
                    detpedmat ped = new detpedmat(descripcion, precio, total, nopedido, cantidad, nombre);
                    agregar(ped);
                    JOptionPane.showMessageDialog(null, "Registro exitoso");
                    limpiarcampos();
                }
            }
        } catch (HeadlessException e) {
            JOptionPane.showMessageDialog(null, "Ese pedido ya esta registrado ", "Error", JOptionPane.ERROR_MESSAGE);
            System.out.println("Error al agregarC: " + e);
        } finally {
            listartabla();
        }
    }

    private void actualizarpersona() {
        try {
            if (validardatos()) {
                if (cargardatos()) {
                    detpedmat personano = new detpedmat(id, descripcion, precio, total, nopedido, cantidad, nombre);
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

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == vista.agreg) {
            agregarpersona();
        }
        if (e.getSource() == vista.actual) {
            actualizarpersona();
        }
        if (e.getSource() == vista.bor) {
            borrarpersona();
        }
        if (e.getSource() == vista.limpiar) {
            limpiarcampos();
        }

    }
}
