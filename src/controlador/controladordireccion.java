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
import modelo.direccion;
import vista.direccionvista;

public class controladordireccion implements ActionListener {

    direccion direccion = new direccion();
    direccionvista vista = new direccionvista();
    DefaultTableModel modelotabla = new DefaultTableModel();
    ConexionBD conexion = new ConexionBD();
    Connection con;
    PreparedStatement ps;
    ResultSet rs;

    public List listar() {
        String sql = "select * from direccion";
        List<direccion> lista = new ArrayList<>();
        try {
            con = conexion.conectarbasedatos();
            ps = con.prepareStatement(sql);
            rs = ps.executeQuery();
            while (rs.next()) {
                direccion direccion = new direccion();
                direccion.setId(rs.getInt(1));
                direccion.setEstado(rs.getString(2));
                direccion.setMunicipio(rs.getString(3));
                direccion.setColonia(rs.getString(4));
                direccion.setCalle(rs.getString(5));
                direccion.setNoedificio(rs.getInt(6));
                lista.add(direccion);
            }
        } catch (SQLException e) {
            System.out.println("error al listar: " + e);
        }
        return lista;
    }

    public void setUsuario(String nombre) {
        direccion.setUsuario(nombre);
    }

    private int obtenerrol() {
        int idRol = 0;
        String nombreCompleto = direccion.getUsuario();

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

    public void agregar(direccion direccion) {
        String sql = "insert into direccion(Estado,Municipio,Colonia,Calle,No_edificio) values(?, ?, ?, ?, ?)";

        try {
            con = conexion.conectarbasedatos();
            ps = con.prepareStatement(sql);
            ps.setString(1, direccion.getEstado());
            ps.setString(2, direccion.getMunicipio());
            ps.setString(3, direccion.getColonia());
            ps.setString(4, direccion.getCalle());
            ps.setInt(5, direccion.getNoedificio());
            ps.executeUpdate();

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Se ingresaron demasiados caracteres ", "Error", JOptionPane.ERROR_MESSAGE);
            System.out.println("Error en agregar" + e);

        }
    }

    public void actualizar(direccion direccion) {
        String sql = "update direccion set Estado=?,Municipio=?,Colonia=?,Calle=?,No_edificio=? where Id=?";

        try {
            con = conexion.conectarbasedatos();
            ps = con.prepareStatement(sql);
            ps.setString(1, direccion.getEstado());
            ps.setString(2, direccion.getMunicipio());
            ps.setString(3, direccion.getColonia());
            ps.setString(4, direccion.getCalle());
            ps.setInt(5, direccion.getNoedificio());
            ps.setInt(6, direccion.getId());

            ps.executeUpdate();

        } catch (SQLException e) {
            System.out.println("error en actualizardao: " + e);
        }

    }

    public void borrar(int id) {
        String sql = "delete from direccion where id=" + id;
        try {
            con = conexion.conectarbasedatos();
            ps = con.prepareStatement(sql);
            ps.executeUpdate();
        } catch (SQLException e) {
            System.out.println("Error al borrardao: " + e);
        }
    }

    private int id = 0;
    private String estado;
    private String municipio;
    private String colonia;
    private String calle;
    private int noedificio;

    public controladordireccion(direccionvista vista) {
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
        String[] titulos = new String[]{"ID", "Estado", "Municipio", "Colonia", "Calle", "No.edificio"};
        modelotabla = new DefaultTableModel(titulos, 0);
        List<direccion> listadireccion = listar();
        for (direccion dire : listadireccion) {
            modelotabla.addRow(new Object[]{dire.getId(), dire.getEstado(), dire.getMunicipio(), dire.getColonia(), dire.getCalle(), dire.getNoedificio()});
        }
        vista.getTabla1().setModel(modelotabla);
        vista.getTabla1().setPreferredSize(new Dimension(450, modelotabla.getRowCount() * 16));
    }

    private void llenascampos(MouseEvent e) {
        JTable target = (JTable) e.getSource();
        int filaSeleccionada = target.getSelectedRow();
        if (filaSeleccionada != -1) { // Verificar si hay una fila seleccionada
            id = (int) vista.getTabla1().getModel().getValueAt(target.getSelectedRow(), 0);
            vista.getEstadotext().setText(vista.getTabla1().getModel().getValueAt(filaSeleccionada, 1).toString());
            vista.getMunicipiotext().setText(vista.getTabla1().getModel().getValueAt(filaSeleccionada, 2).toString());
            vista.getColoniatext().setText(vista.getTabla1().getModel().getValueAt(filaSeleccionada, 3).toString());
            vista.getCalletext().setText(vista.getTabla1().getModel().getValueAt(filaSeleccionada, 4).toString());
            vista.getEdificiotext().setText(vista.getTabla1().getModel().getValueAt(filaSeleccionada, 5).toString());
        }
    }

    private boolean validardatos() {
        if ("".equals(vista.getEstadotext().getText()) || "".equals(vista.getMunicipiotext().getText())
                || "".equals(vista.getColoniatext().getText()) || "".equals(vista.getCalletext().getText())
                || "".equals(vista.getEdificiotext().getText())) {
            JOptionPane.showMessageDialog(null, "Los campos no pueden estar vacios ", "Error", JOptionPane.ERROR_MESSAGE);
            return false;
        }
        return true;
    }

    private boolean cargardatos() {
        try {
            estado = vista.getEstadotext().getText();
            municipio = vista.getMunicipiotext().getText();
            colonia = vista.getColoniatext().getText();
            calle = vista.getCalletext().getText();
            noedificio = Integer.parseInt(vista.getEdificiotext().getText());
            return true;
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(null, "El campo direccion debe ser numerico  ", "Error", JOptionPane.ERROR_MESSAGE);
            System.out.println("Error al cargar datos" + e);
            return false;
        }
    }

    private void limpiarcampos() {
        vista.getEstadotext().setText("");
        vista.getMunicipiotext().setText("");
        vista.getColoniatext().setText("");
        vista.getCalletext().setText("");
        vista.getEdificiotext().setText("");
        id = 0;
        estado = "";
        municipio = "";
        colonia = "";
        calle = "";
        noedificio = 0;
    }

    private void agregardireccion() {
        try {
            if (validardatos()) {
                if (cargardatos()) {
                    direccion dire = new direccion(estado, municipio, colonia, calle, noedificio);
                    agregar(dire);
                    JOptionPane.showMessageDialog(null, "Registro exitoso");
                    limpiarcampos();
                }
            }
        } catch (HeadlessException e) {
            JOptionPane.showMessageDialog(null, "Esa direccion ya esta registrada ", "Error", JOptionPane.ERROR_MESSAGE);
            System.out.println("Error al agregarC: " + e);
        } finally {
            listartabla();
        }
    }

    private void actualizardireccion() {
        try {
            if (validardatos()) {
                if (cargardatos()) {
                    direccion dire = new direccion(id, estado, municipio, colonia, calle, noedificio);
                    actualizar(dire);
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

    private void borrardireccion() {
        try {
            borrar(id);
            if (id != 0) {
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
            agregardireccion();
        }
        if (e.getSource() == vista.actualizar) {
            actualizardireccion();
        }
        if (e.getSource() == vista.borrar) {
            borrardireccion();
        }
        if (e.getSource() == vista.limpiar) {
            limpiarcampos();
        }
    }
}
