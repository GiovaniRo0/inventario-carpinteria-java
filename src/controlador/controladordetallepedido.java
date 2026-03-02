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
import modelo.detallepedido;
import vista.detallepedidovista;

public class controladordetallepedido implements ActionListener {

    detallepedido detallepedido = new detallepedido();
    detallepedidovista vista = new detallepedidovista();
    DefaultTableModel modelotabla = new DefaultTableModel();

    private int id = 0;
    private String nombre;
    private String descripcion;
    private int precio;
    private int total;
    private int pedido;
    private int cantidad;
    private int producto;

    ConexionBD conexion = new ConexionBD();
    Connection con;
    PreparedStatement ps;
    ResultSet rs;

    public List listar() {
        String sql = "SELECT dp.id, dp.pedido, p.nombreproducto AS nombre_producto, dp.precio, dp.cantidad,dp.nombre, dp.total, dp.desc"
                + "ripcion FROM detallepedido dp INNER JOIN producto p ON dp.producto = p.No_producto;";
        List<detallepedido> lista = new ArrayList<>();
        try {
            con = conexion.conectarbasedatos();
            ps = con.prepareStatement(sql);
            rs = ps.executeQuery();
            while (rs.next()) {
                detallepedido detallepedido = new detallepedido();
                detallepedido.setPedido(rs.getInt("pedido"));
                detallepedido.setId(rs.getInt("id"));
                detallepedido.setProdu(rs.getString("nombre_producto"));
                detallepedido.setPrecio(rs.getInt("precio"));
                detallepedido.setCantidad(rs.getInt("cantidad"));
                detallepedido.setTotal(rs.getInt("total"));
                detallepedido.setNombre(rs.getString("nombre"));
                detallepedido.setDescripcion(rs.getString("descripcion"));

                lista.add(detallepedido);
            }
        } catch (SQLException e) {
            System.out.println("error al listardao: " + e);
        }
        return lista;
    }

    public void setUsuario(String nombre) {
        detallepedido.setUsuario(nombre);
    }

    private int obtenerrol() {
        int idRol = 0;
        String nombreCompleto = detallepedido.getUsuario();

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

    public void listarcomboproducto() {
        try {
            String snl = "SELECT  nombreproducto FROM producto";
            try (PreparedStatement ps = con.prepareStatement(snl)) {
                try (ResultSet rs = ps.executeQuery()) {
                    while (rs.next()) {
                        vista.getProductocombo().addItem(rs.getString("nombreproducto"));
                    }
                }
            }
        } catch (SQLException e) {
            System.out.println("error en listar rol" + e);
        }

    }

    public void listarcombonopedido() {
        try {
            String snl = "SELECT  No_pedido FROM pedido";
            try (PreparedStatement ps = con.prepareStatement(snl)) {
                try (ResultSet rs = ps.executeQuery()) {
                    while (rs.next()) {
                        vista.getNopedidocombo().addItem(rs.getString("No_pedido"));
                    }
                }
            }
        } catch (SQLException e) {
            System.out.println("error en listar rol" + e);
        }

    }

    private int obtenerIdSeleccionadoproducto() {
        int idRol = 0;
        String rolSeleccionado = vista.getProductocombo().getSelectedItem().toString();
        String sql = "SELECT No_producto FROM producto WHERE nombreproducto = ?";
        try {
            ps = con.prepareStatement(sql);
            ps.setString(1, rolSeleccionado);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                idRol = rs.getInt("No_producto");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return idRol;
    }

    private int obtenerIdSeleccionadonopedido() {
        int idRol = 0;
        String rolSeleccionado = vista.getNopedidocombo().getSelectedItem().toString();
        String sql = "SELECT No_pedido FROM pedido WHERE No_pedido = ?";
        try {
            ps = con.prepareStatement(sql);
            ps.setString(1, rolSeleccionado);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                idRol = rs.getInt("No_pedido");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return idRol;
    }

    public void agregar(detallepedido detallepedido) {
        String sql = "insert into detallepedido(pedido,producto,precio,cantidad,total,nombre,descripcion) values(?, ?, ?, ?, ?, ?, ?)";

        try {
            con = conexion.conectarbasedatos();
            ps = con.prepareStatement(sql);
            ps.setInt(1, detallepedido.getPedido());
            ps.setInt(2, detallepedido.getProducto());
            ps.setInt(3, detallepedido.getPrecio());
            ps.setInt(4, detallepedido.getCantidad());
            ps.setInt(5, detallepedido.getTotal());
            ps.setString(6, detallepedido.getNombre());
            ps.setString(7, detallepedido.getDescripcion());
            ps.executeUpdate();

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Error al agregar datos: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            System.out.println("Error en agregardao" + e);

        }
    }

    public void actualizar(detallepedido detallepedido) {
        String sql = "UPDATE detallepedido SET  pedido = ?, producto = ?, precio = ?,cantidad = ?, total = ?,nombre = ?, descripcion = ? WHERE id = ?";

        try {
            con = conexion.conectarbasedatos();
            ps = con.prepareStatement(sql);
            ps.setInt(1, detallepedido.getPedido());
            ps.setInt(2, detallepedido.getProducto());
            ps.setInt(3, detallepedido.getPrecio());
            ps.setInt(4, detallepedido.getCantidad());
            ps.setInt(5, detallepedido.getTotal());
            ps.setString(6, detallepedido.getNombre());
            ps.setString(7, detallepedido.getDescripcion());
            ps.setInt(8, detallepedido.getId());

            ps.executeUpdate();

        } catch (SQLException e) {
            System.out.println("error en actualizardao: " + e);
        }

    }

    public void borrar(int id) {
        String sql = "delete from detallepedido where id=" + id;
        try {
            con = conexion.conectarbasedatos();
            ps = con.prepareStatement(sql);
            ps.executeUpdate();
            JOptionPane.showMessageDialog(null, "Registro borrado");

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "No se puede borrar es pedido ", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    public controladordetallepedido(detallepedidovista vista) {
        this.vista = vista;
        vista.setVisible(true);
        agregareventos();
        listartabla();
        listarcomboproducto();
        listarcombonopedido();
    }

    private void agregareventos() {
        vista.getAgregar().addActionListener(this);
        vista.getActualizar().addActionListener(this);
        vista.getBorrar().addActionListener(this);
        vista.getLimpiar().addActionListener(this);
        vista.getTabla1().addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent e) {
                llenascampos(e);
            }
        });
    }

    private void listartabla() {
        String[] titulos = new String[]{"ID", "Nombre", "Descripcion", "Precio", "Cantidad", "Total", " No.pedido", "Producto      "};
        modelotabla = new DefaultTableModel(titulos, 0);
        List<detallepedido> listamat = listar();
        for (detallepedido ped : listamat) {
            modelotabla.addRow(new Object[]{ped.getId(), ped.getNombre(), ped.getDescripcion(), ped.getPrecio(), ped.getCantidad(), ped.getTotal(), ped.getPedido(), ped.getProdu()});
        }
        vista.getTabla1().setModel(modelotabla);
        vista.getTabla1().setPreferredSize(new Dimension(450, modelotabla.getRowCount() * 16));
    }

    private void llenascampos(MouseEvent e) {
        JTable target = (JTable) e.getSource();
        int filaSeleccionada = target.getSelectedRow();
        if (filaSeleccionada != -1) {
            id = (int) vista.getTabla1().getModel().getValueAt(target.getSelectedRow(), 0);
            vista.getNombretext().setText(vista.getTabla1().getModel().getValueAt(filaSeleccionada, 1).toString());
            vista.getDescripcioentext().setText(vista.getTabla1().getModel().getValueAt(filaSeleccionada, 2).toString());
            vista.getPreciotext().setText(vista.getTabla1().getModel().getValueAt(filaSeleccionada, 3).toString());
            vista.getCantidadtext().setText(vista.getTabla1().getModel().getValueAt(filaSeleccionada, 4).toString());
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
        int produ = obtenerIdSeleccionadoproducto();
        int pedi = obtenerIdSeleccionadonopedido();
        int tol = Integer.parseInt(vista.getPreciotext().getText()) * Integer.parseInt(vista.getCantidadtext().getText());
        try {
            descripcion = vista.getDescripcioentext().getText();
            precio = Integer.parseInt(vista.getPreciotext().getText());
            total = tol;
            pedido = pedi;
            cantidad = Integer.parseInt(vista.getCantidadtext().getText());
            producto = produ;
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
        pedido = 0;
        cantidad = 0;
        nombre = "";
        producto = 0;
    }

    private void agregarpersona() {
        try {
            if (validardatos()) {
                if (cargardatos()) {
                    detallepedido ped = new detallepedido(descripcion, precio, total, pedido, cantidad, nombre, producto);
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
                    detallepedido personano = new detallepedido(id, descripcion, precio, total, pedido, cantidad, nombre, producto);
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
    }
}
