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
import modelo.herramientas;
import vista.herramientasvista;

public class controladorherramientas implements ActionListener {

    herramientas herramientas = new herramientas();
    herramientasvista vista = new herramientasvista();
    DefaultTableModel modelotabla = new DefaultTableModel();

    private int noherramienta = 0;
    private String marca;
    private int cantidad;
    private String Nombre;

    ConexionBD conexion = new ConexionBD();
    Connection con;
    PreparedStatement ps;
    ResultSet rs;

    public List listar() {
        String sql = "select * from herramientas";
        List<herramientas> lista = new ArrayList<>();
        try {
            con = conexion.conectarbasedatos();
            ps = con.prepareStatement(sql);
            rs = ps.executeQuery();
            while (rs.next()) {
                herramientas herra = new herramientas();
                herra.setNoherramienta(rs.getInt(1));
                herra.setMarca(rs.getString(2));
                herra.setCantidad(rs.getInt(3));
                herra.setNombre(rs.getString(4));

                lista.add(herra);
            }
        } catch (SQLException e) {
            System.out.println("error al listardao: " + e);
        }
        return lista;
    }

    public void setUsuario(String nombre) {
        herramientas.setUsuario(nombre);
    }

    private int obtenerrol() {
        int idRol = 0;
        String nombreCompleto = herramientas.getUsuario();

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
            vista.agregar1.setEnabled(false);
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

    public void agregar(herramientas herramientas) {
        String sql = "insert into herramientas(marca,cantidad,nombre) values(?, ?, ?)";

        try {
            con = conexion.conectarbasedatos();
            ps = con.prepareStatement(sql);
            ps.setString(1, herramientas.getMarca());
            ps.setInt(2, herramientas.getCantidad());
            ps.setString(3, herramientas.getNombre());
            ps.executeUpdate();

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Error al agregar cliente: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            System.out.println("Error en agregardao" + e);

        }
    }

    public void actualizar(herramientas herramientas) {
        String sql = "UPDATE herramientas SET marca = ?, cantidad = ?, nombre = ?  WHERE no_herramienta = ?";

        try {
            con = conexion.conectarbasedatos();
            ps = con.prepareStatement(sql);
            ps.setString(1, herramientas.getMarca());
            ps.setInt(2, herramientas.getCantidad());
            ps.setString(3, herramientas.getNombre());
            ps.setInt(4, herramientas.getNoherramienta());

            ps.executeUpdate();

        } catch (SQLException e) {
            System.out.println("error en actualizardao: " + e);
        }

    }

    public void borrar(int noherramientas) {
        String sql = "delete from herramientas where no_herramienta=" + noherramientas;
        try {
            con = conexion.conectarbasedatos();
            ps = con.prepareStatement(sql);
            ps.executeUpdate();
            JOptionPane.showMessageDialog(null, "Registro borrado");
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "No se puede borrar esa heramienta ", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    public controladorherramientas(herramientasvista vista) {
        this.vista = vista;
        vista.setVisible(true);
        agregareventos();
        listartabla();
    }

    private void agregareventos() {
        vista.getAgregar1().addActionListener(this);
        vista.getActualizar().addActionListener(this);
        vista.getBorrar().addActionListener(this);
        vista.getLimpiar().addActionListener(this);
        vista.getTablaher().addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                llenascampos(e);
            }
        });
    }

    private void listartabla() {
        String[] titulos = new String[]{"No.herramienta", "Nombre", "Marca", "Cantidad"};
        modelotabla = new DefaultTableModel(titulos, 0);
        List<herramientas> listaherramientas = listar();
        for (herramientas ped : listaherramientas) {
            modelotabla.addRow(new Object[]{ped.getNoherramienta(), ped.getNombre(), ped.getMarca(), ped.getCantidad()});
        }
        vista.getTablaher().setModel(modelotabla);
        vista.getTablaher().setPreferredSize(new Dimension(450, modelotabla.getRowCount() * 16));
    }

    private void llenascampos(MouseEvent e) {
        JTable target = (JTable) e.getSource();
        int filaSeleccionada = target.getSelectedRow();
        if (filaSeleccionada != -1) { // Verificar si hay una fila seleccionada
            noherramienta = (int) vista.getTablaher().getModel().getValueAt(target.getSelectedRow(), 0);
            vista.getNombre().setText(vista.getTablaher().getModel().getValueAt(filaSeleccionada, 1).toString());
            vista.getMarcatxt().setText(vista.getTablaher().getModel().getValueAt(filaSeleccionada, 2).toString());
            vista.getCantidadtxt().setText(vista.getTablaher().getModel().getValueAt(filaSeleccionada, 3).toString());

        }
    }

    private boolean validardatos() {
        if ("".equals(vista.getMarcatxt().getText()) || "".equals(vista.getCantidadtxt().getText())
                || "".equals(vista.getNombre().getText())) {
            JOptionPane.showMessageDialog(null, "Los campos no pueden estar vacios ", "Error", JOptionPane.ERROR_MESSAGE);
            return false;
        }
        return true;
    }

    private boolean cargardatos() {
        try {
            marca = vista.getMarcatxt().getText();
            cantidad = Integer.parseInt(vista.getCantidadtxt().getText());
            Nombre = vista.getNombre().getText();

            return true;
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(null, "Error al cargar datos: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            System.out.println("Error al cargar datos: " + e);
            return false;
        }
    }

    private void limpiarcampos() {
        vista.getMarcatxt().setText("");
        vista.getCantidadtxt().setText("");
        vista.getNombre().setText("");

        noherramienta = 0;
        marca = "";
        cantidad = 0;
        Nombre = "";
    }

    private void agregarpersona() {
        try {
            if (validardatos()) {
                if (cargardatos()) {
                    herramientas ped = new herramientas(marca, cantidad, Nombre);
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
                    herramientas personano = new herramientas(noherramienta, marca, cantidad, Nombre);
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
            borrar(noherramienta);
            if (noherramienta != 0) {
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
        if (e.getSource() == vista.agregar1) {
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
