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
import modelo.registro;
import vista.registrovista;

public class controladorregistro implements ActionListener {

    registro registro = new registro();
    registrovista vista = new registrovista();
    DefaultTableModel modelotabla = new DefaultTableModel();
    ConexionBD conexion = new ConexionBD();
    Connection con;
    PreparedStatement ps;
    ResultSet rs;

    private int id;
    private String nombre;
    private String contra;
    private int rol;
    private int empleado;
    private String rolnombre;
    private String emple;

    public List listar() {
        List<registro> lista = new ArrayList<>();
        String sql = "SELECT u.Id, u.nombre AS nombre_usuario, u.contraseña,"
                + " r.nombre AS nombre_rol, p.nombre AS nombre_empleado FROM usuario"
                + " u LEFT JOIN rol r ON u.rol = r.id  LEFT JOIN empleado e ON u.empleado = e.No_empleado"
                + " LEFT JOIN persona p ON e.persona = p.Id;";

        try {
            con = conexion.conectarbasedatos();
            ps = con.prepareStatement(sql);
            rs = ps.executeQuery();

            while (rs.next()) {
                registro registro = new registro();
                registro.setId(rs.getInt("id"));
                registro.setNombre(rs.getString("nombre_usuario"));
                registro.setContra(rs.getString("contraseña"));
                registro.setEmple(rs.getString("nombre_empleado"));
                registro.setRolnombre(rs.getString("nombre_rol")); // Aquí establecemos el nombre del rol
                lista.add(registro);
            }
        } catch (SQLException e) {
            System.out.println("Error al listar: " + e);
        }

        return lista;
    }

    public void setUsuario(String nombre) {
        registro.setCont(nombre);
    }

    private int obtenerrol() {
        int idRol = 0;
        String nombreCompleto = registro.getCont();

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
            String snl = "SELECT nombre FROM rol";
            try (PreparedStatement ps = con.prepareStatement(snl)) {
                try (ResultSet rs = ps.executeQuery()) {
                    while (rs.next()) {
                        vista.getComborol().addItem(rs.getString("nombre"));
                    }
                }
            }
        } catch (SQLException e) {
            System.out.println("error en listar rol" + e);
        }

    }

    public void listarcomboemple() {
        try {
            String snl = "SELECT p.Nombre FROM empleado e INNER JOIN persona p ON e.persona = p.id";
            try (PreparedStatement ps = con.prepareStatement(snl)) {
                try (ResultSet rs = ps.executeQuery()) {
                    while (rs.next()) {
                        vista.getEmpleadocombo().addItem(rs.getString("Nombre"));
                    }
                }
            }
        } catch (SQLException e) {
            System.out.println("Error en listar empleado: " + e);
        }
    }

    private int obtenerIdRolSeleccionado() {
        int idRol = 0;
        String rolSeleccionado = vista.getComborol().getSelectedItem().toString();
        String sql = "SELECT id FROM rol WHERE nombre = ?";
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

    private int obtenerIdEmpleadoSeleccionado() {
        int idEmpleado = 0;
        String empleadoSeleccionado = vista.getEmpleadocombo().getSelectedItem().toString();
        String sql = "SELECT e.No_empleado FROM empleado e INNER JOIN persona p ON e.persona = p.id WHERE p.Nombre = ?";
        try {
            ps = con.prepareStatement(sql);
            ps.setString(1, empleadoSeleccionado);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                idEmpleado = rs.getInt("No_empleado");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return idEmpleado;
    }

    public void agregar(registro registro) {
        String sql = "insert into usuario(nombre,contraseña,rol,empleado) values(?, ?, ?, ?)";

        try {
            con = conexion.conectarbasedatos();
            ps = con.prepareStatement(sql);
            ps.setString(1, registro.getNombre());
            ps.setString(2, registro.getContra());
            ps.setInt(3, registro.getRol());
            ps.setInt(4, registro.getEmpleado());
            ps.executeUpdate();

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Se ingresaron demasiados caracteres ", "Error", JOptionPane.ERROR_MESSAGE);
            System.out.println("Error en agregar" + e);

        }
    }

    public void actualizar(registro registro) {
        String sql = "update usuario set nombre=?,contraseña=?,rol=?,empleado=? where Id=?";

        try {
            con = conexion.conectarbasedatos();
            ps = con.prepareStatement(sql);
            ps.setString(1, registro.getNombre());
            ps.setString(2, registro.getContra());
            ps.setInt(3, registro.getRol());
            ps.setInt(4, registro.getEmpleado());
            ps.setInt(5, registro.getId());

            ps.executeUpdate();

        } catch (SQLException e) {
            System.out.println("error en actualizardao: " + e);
        }

    }

    public void borrar(int id) {
        String sql = "delete from usuario where id=" + id;
        try {
            con = conexion.conectarbasedatos();
            ps = con.prepareStatement(sql);
            ps.executeUpdate();                
            JOptionPane.showMessageDialog(null, "Registro borrado");
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "No se puede borrar ese usuario ", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    public controladorregistro(registrovista vista) {
        this.vista = vista;
        vista.setVisible(true);
        agregareventos();
        listartabla();
        listarcombo();
        listarcomboemple();
    }

    private void agregareventos() {
        vista.getAgregar().addActionListener(this);
        vista.getActualizar().addActionListener(this);
        vista.getBorrar().addActionListener(this);
        vista.getLimpiar().addActionListener(this);
        vista.getTabla().addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                llenascampos(e);
            }
        });
    }

    private void listartabla() {
        String[] titulos = new String[]{"ID", "Usuario", "Contraseña", "rol", "empleado"};
        modelotabla = new DefaultTableModel(titulos, 0);
        List<registro> listadireccion = listar();
        for (registro dire : listadireccion) {
            modelotabla.addRow(new Object[]{dire.getId(), dire.getNombre(), "*****", dire.getRolnombre(), dire.getEmple()});
        }
        vista.getTabla().setModel(modelotabla);
        vista.getTabla().setPreferredSize(new Dimension(450, modelotabla.getRowCount() * 16));
    }

    private void llenascampos(MouseEvent e) {
        JTable target = (JTable) e.getSource();
        int filaSeleccionada = target.getSelectedRow();
        if (filaSeleccionada != -1) { // Verificar si hay una fila seleccionada
            id = (int) vista.getTabla().getModel().getValueAt(target.getSelectedRow(), 0);
            vista.getNombretxt().setText(vista.getTabla().getModel().getValueAt(filaSeleccionada, 1).toString());
            vista.getContratxt().setText(vista.getTabla().getModel().getValueAt(filaSeleccionada, 2).toString());
            Object valorAColocar = vista.getTabla().getModel().getValueAt(filaSeleccionada, 2);
        }
    }

    private boolean validardatos() {
        if ("".equals(vista.getNombretxt().getText()) || "".equals(vista.getContratxt().getText())) {
            JOptionPane.showMessageDialog(null, "Los campos no pueden estar vacios ", "Error", JOptionPane.ERROR_MESSAGE);
            return false;
        }
        return true;
    }

    private boolean cargardatos() {
        try {
            int emp = obtenerIdEmpleadoSeleccionado();
            int intento = obtenerIdRolSeleccionado();
            nombre = vista.getNombretxt().getText();
            contra = vista.getContratxt().getText();
            rol = intento;
            empleado = emp;
            return true;
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(null, "El campo direccion debe ser numerico  ", "Error", JOptionPane.ERROR_MESSAGE);
            System.out.println("Error al cargar datos" + e);
            return false;
        }
    }

    private void limpiarcampos() {
        vista.getNombretxt().setText("");
        vista.getContratxt().setText("");

        id = 0;
        nombre = "";
        contra = "";
        rol = 0;
        empleado = 0;
    }

    private void agregardireccion() {
        try {
            if (validardatos()) {
                if (cargardatos()) {
                    registro registro = new registro(nombre, contra, rol, empleado);
                    agregar(registro);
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

    private void actualizardireccion() {
        try {
            if (validardatos()) {
                if (cargardatos()) {
                    registro registro = new registro(id, nombre, contra, rol, empleado);
                    actualizar(registro);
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
