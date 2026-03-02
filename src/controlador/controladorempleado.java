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
import modelo.empleado;
import vista.empleadovista;

public class controladorempleado implements ActionListener {

    ConexionBD conexion = new ConexionBD();
    Connection con;
    PreparedStatement ps;
    ResultSet rs;
    empleado empleado = new empleado();
    empleadovista vista = new empleadovista();
    DefaultTableModel modelotabla = new DefaultTableModel();

    private int No_empleado = 0;
    private int persona;

    public List listar() {
        String sql = "SELECT c.No_empleado, CONCAT(p.Nombre, ' ', p.appat, ' ', p.apmat) AS nombre_completo FROM empleado c INNER JOIN persona p ON c.persona = p.id;";
        List<empleado> lista = new ArrayList<>();
        try {
            con = conexion.conectarbasedatos();
            ps = con.prepareStatement(sql);
            rs = ps.executeQuery();
            while (rs.next()) {
                empleado empleado = new empleado();
                empleado.setNoempleado(rs.getInt("No_empleado"));
                empleado.setNombre(rs.getString("nombre_completo"));

                lista.add(empleado);
            }
        } catch (SQLException e) {
            System.out.println("error al listar: " + e);
        }
        return lista;
    }

    public void setUsuario(String nombre) {
        empleado.setUsuario(nombre);
    }

    private int obtenerrol() {
        int idRol = 0;
        String nombreCompleto = empleado.getUsuario();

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

    public void listarcombo() {
        try {
            String snl = "SELECT CONCAT(Nombre, ' ', appat, ' ', apmat) AS nombre_completo FROM persona";
            try (PreparedStatement ps = con.prepareStatement(snl)) {
                try (ResultSet rs = ps.executeQuery()) {
                    while (rs.next()) {
                        vista.getPerosonacombo().addItem(rs.getString("nombre_completo"));
                    }
                }
            }
        } catch (SQLException e) {
            System.out.println("error en listar rol" + e);
        }

    }

    private int obtenerIdRolSeleccionado() {
        int idRol = 0;
        String nombreCompleto = vista.getPerosonacombo().getSelectedItem().toString();
        String[] nombres = nombreCompleto.split(" ");
        String nombre = nombres[0];
        String appat = nombres[1];
        String apmat = nombres[2];

        String sql = "SELECT id FROM persona WHERE Nombre = ? AND appat = ? AND apmat = ?";
        try {
            ps = con.prepareStatement(sql);
            ps.setString(1, nombre);
            ps.setString(2, appat);
            ps.setString(3, apmat);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                idRol = rs.getInt("id");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return idRol;
    }

    public void agregar(empleado empleado) {
        String sql = "insert into empleado(persona) values(?)";

        try {
            con = conexion.conectarbasedatos();
            ps = con.prepareStatement(sql);
            ps.setInt(1, empleado.getPersona());
            ps.executeUpdate();
            JOptionPane.showMessageDialog(null, "Registro exitoso");

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Se ingresaron demasiados caracteres o se repitieron datos ", "Error", JOptionPane.ERROR_MESSAGE);

        }
    }

    public void actualizar(empleado empleado) {
        String sql = "update empleado set persona=? where No_empleado=?";

        try {
            con = conexion.conectarbasedatos();
            ps = con.prepareStatement(sql);
            ps.setInt(1, empleado.getPersona());
            ps.setInt(2, empleado.getNoempleado());

            ps.executeUpdate();

        } catch (SQLException e) {
            System.out.println("error en actualizardao: " + e);
        }

    }

    public void borrar(int noempleado) {
        String sql = "delete from empleado where No_empleado=" + noempleado;
        try {
            con = conexion.conectarbasedatos();
            ps = con.prepareStatement(sql);
            ps.executeUpdate();
            JOptionPane.showMessageDialog(null, "Registro borrado");
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "No se puede borrar ese empleado ", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    public controladorempleado(empleadovista vista) {
        this.vista = vista;
        vista.setVisible(true);
        agregareventos();
        listartabla();
        listarcombo();
    }

    private void agregareventos() {
        vista.getAgregar().addActionListener(this);
        vista.getActualizar().addActionListener(this);
        vista.getBorrar().addActionListener(this);
        vista.getLimpiar().addActionListener(this);
        vista.getTabla1().addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                llenascampos(e);
            }
        });
    }

    private void listartabla() {
        String[] titulos = new String[]{"No_empleado", "Persona"};
        modelotabla = new DefaultTableModel(titulos, 0);
        List<empleado> listapersona = listar();
        for (empleado cli : listapersona) {
            modelotabla.addRow(new Object[]{cli.getNoempleado(), cli.getNombre()});
        }
        vista.getTabla1().setModel(modelotabla);
        vista.getTabla1().setPreferredSize(new Dimension(450, modelotabla.getRowCount() * 16));
    }

    private void llenascampos(MouseEvent e) {
        JTable target = (JTable) e.getSource();
        int filaSeleccionada = target.getSelectedRow();
        if (filaSeleccionada != -1) { // Verificar si hay una fila seleccionada
            No_empleado = (int) vista.getTabla1().getModel().getValueAt(target.getSelectedRow(), 0);

        }
    }

    private boolean validardatos() {
        if ("".equals(vista.getPerosonacombo())) {
            JOptionPane.showMessageDialog(null, "Los campos no pueden estar vacios ", "Error", JOptionPane.ERROR_MESSAGE);
            return false;
        }
        return true;
    }

    private boolean cargardatos() {
        int ji = obtenerIdRolSeleccionado();
        try {
            persona = ji;
            return true;
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(null, "El campo debe ser numerico  ", "Error", JOptionPane.ERROR_MESSAGE);
            System.out.println("Error al cargar datos" + e);
            return false;
        }
    }

    private void limpiarcampos() {
        No_empleado = 0;
        persona = 0;
    }

    private void agregarcliente() {
        try {
            if (validardatos()) {
                if (cargardatos()) {
                    empleado cli = new empleado(No_empleado, persona);
                    agregar(cli);
                    limpiarcampos();
                }
            }
        } catch (HeadlessException e) {
            JOptionPane.showMessageDialog(null, "Ese empleado ya esta registrado ", "Error", JOptionPane.ERROR_MESSAGE);
            System.out.println("Error al agregarC: " + e);
        } finally {
            listartabla();
        }
    }

    private void actualizarcliente() {
        try {
            if (validardatos()) {
                if (cargardatos()) {
                    empleado cli = new empleado(No_empleado, persona);
                    actualizar(cli);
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

    private void borrarcliente() {
        try {
            borrar(No_empleado);
            if (No_empleado != 0) {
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
            agregarcliente();
        }
        if (e.getSource() == vista.actualizar) {
            actualizarcliente();
        }
        if (e.getSource() == vista.borrar) {
            borrarcliente();
        }
        if (e.getSource() == vista.limpiar) {
            limpiarcampos();
        }
    }
}
