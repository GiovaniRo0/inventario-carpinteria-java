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
import modelo.producto;
import vista.productovista;

public class controladorproducto implements ActionListener {

    producto producto = new producto();
    productovista vista = new productovista();
    DefaultTableModel modelotabla = new DefaultTableModel();

    private int noproducto = 0;
    private String nombre;
    private String descripcion;

    ConexionBD conexion = new ConexionBD();
    Connection con;
    PreparedStatement ps;
    ResultSet rs;

    public List listar() {
        String sql = "select * from producto";
        List<producto> lista = new ArrayList<>();
        try {
            con = conexion.conectarbasedatos();
            ps = con.prepareStatement(sql);
            rs = ps.executeQuery();
            while (rs.next()) {
                producto producto = new producto();
                producto.setNoproducto(rs.getInt(1));
                producto.setNombre(rs.getString(2));
                producto.setDescripcion(rs.getString(3));

                lista.add(producto);
            }
        } catch (SQLException e) {
            System.out.println("error al listardao: " + e);
        }
        return lista;
    }

    public void setUsuario(String nombre) {
        producto.setUsuario(nombre);
    }

    private int obtenerrol() {
        int idRol = 0;
        String nombreCompleto = producto.getUsuario();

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

    public void agregar(producto producto) {
        String sql = "insert into producto(nombreproducto,Descripcion) values(?, ?)";

        try {
            con = conexion.conectarbasedatos();
            ps = con.prepareStatement(sql);
            ps.setString(1, producto.getNombre());
            ps.setString(2, producto.getDescripcion());

            ps.executeUpdate();

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Error al agregar datos: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            System.out.println("Error en agregardao" + e);

        }
    }

    public void actualizar(producto producto) {
        String sql = "UPDATE producto SET  nombreproducto = ?, Descripcion = ? WHERE No_producto = ?";

        try {
            con = conexion.conectarbasedatos();
            ps = con.prepareStatement(sql);
            ps.setString(1, producto.getNombre());
            ps.setString(2, producto.getDescripcion());
            ps.setInt(3, producto.getNoproducto());

            ps.executeUpdate();

        } catch (SQLException e) {
            System.out.println("error en actualizardao: " + e);
        }

    }

    public void borrar(int noproducto) {
        String sql = "delete from producto where No_producto=" + noproducto;
        try {
            con = conexion.conectarbasedatos();
            ps = con.prepareStatement(sql);
            ps.executeUpdate();
        } catch (SQLException e) {
            System.out.println("Error al borrardao: " + e);
        }
    }

    public controladorproducto(productovista vista) {
        this.vista = vista;
        vista.setVisible(true);
        agregareventos();
        listartabla();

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
        String[] titulos = new String[]{"No. producto", "Nombre", "Descripcion"};
        modelotabla = new DefaultTableModel(titulos, 0);
        List<producto> listamat = listar();
        for (producto ped : listamat) {
            modelotabla.addRow(new Object[]{ped.getNoproducto(), ped.getNombre(), ped.getDescripcion()});
        }
        vista.getTabla1().setModel(modelotabla);
        vista.getTabla1().setPreferredSize(new Dimension(450, modelotabla.getRowCount() * 16));
    }

    private void llenascampos(MouseEvent e) {
        JTable target = (JTable) e.getSource();
        int filaSeleccionada = target.getSelectedRow();
        if (filaSeleccionada != -1) { // Verificar si hay una fila seleccionada
            noproducto = (int) vista.getTabla1().getModel().getValueAt(target.getSelectedRow(), 0);
            vista.getNombretext().setText(vista.getTabla1().getModel().getValueAt(filaSeleccionada, 1).toString());
            vista.getDescripciontext().setText(vista.getTabla1().getModel().getValueAt(filaSeleccionada, 2).toString());

        }
    }

    private boolean validardatos() {
        if ("".equals(vista.getNombretext().getText()) || "".equals(vista.getDescripciontext().getText())) {
            JOptionPane.showMessageDialog(null, "Los campos no pueden estar vacios ", "Error", JOptionPane.ERROR_MESSAGE);
            return false;
        }
        return true;
    }

    private boolean cargardatos() {
        try {
            nombre = vista.getNombretext().getText();
            descripcion = vista.getDescripciontext().getText();

            return true;
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(null, "Error al cargar datos: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            System.out.println("Error al cargar datos: " + e);
            return false;
        }
    }

    private void limpiarcampos() {
        vista.getNombretext().setText("");
        vista.getDescripciontext().setText("");

        noproducto = 0;
        nombre = "";
        descripcion = "";

    }

    private void agregarpersona() {
        try {
            if (validardatos()) {
                if (cargardatos()) {
                    producto ped = new producto(nombre, descripcion);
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
                    producto personano = new producto(noproducto, nombre, descripcion);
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
            borrar(noproducto);
            if (noproducto != 0) {
                JOptionPane.showMessageDialog(null, "Registro borrado");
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
