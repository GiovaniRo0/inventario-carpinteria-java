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
import modelo.persona;
import vista.personavista;

public class controladorpersona implements ActionListener {

    persona persona = new persona();
    personavista vista = new personavista();
    DefaultTableModel modelotabla = new DefaultTableModel();

    private int id = 0;
    private String curp;
    private String nombre;
    private String appat;
    private String apmat;
    private String telefono;
    private String usuario;
    private int direccion;
    ConexionBD conexion = new ConexionBD();
    Connection con;
    PreparedStatement ps;
    ResultSet rs;

    public List listar() {
        String sql = "SELECT p.id,p.curp, p.Nombre, p.appat, p.apmat,p.No_tel, CONCAT(d.Calle, ': ', d.No_edificio) AS "
                + "direccion_completa FROM persona p INNER JOIN direccion d ON p.Direccion = d.id";
        List<persona> lista = new ArrayList<>();
        try {
            con = conexion.conectarbasedatos();
            ps = con.prepareStatement(sql);
            rs = ps.executeQuery();
            while (rs.next()) {
                persona persona = new persona();
                persona.setId(rs.getInt("id"));
                persona.setCurp(rs.getString("curp"));
                persona.setNombre(rs.getString("Nombre"));
                persona.setAppat(rs.getString("appat"));
                persona.setApmat(rs.getString("apmat"));
                persona.setTelefono(rs.getString("No_tel"));
                persona.setDir(rs.getString("direccion_completa"));
                lista.add(persona);
            }
        } catch (SQLException e) {
            System.out.println("error al listar: " + e);
        }
        return lista;
    }

    public void setUsuario(String nombre) {
        persona.setUsuario(nombre);
    }

    private int obtenerrol() {
        int idRol = 0;
        String nombreCompleto = persona.getUsuario();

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

    public void listarcombodireccion() {
        try {
            String snl = "SELECT CONCAT(Calle,' ', No_edificio) AS direccion_completa FROM direccion";
            try (PreparedStatement ps = con.prepareStatement(snl)) {
                try (ResultSet rs = ps.executeQuery()) {
                    while (rs.next()) {
                        vista.getDireccioncombo().addItem(rs.getString("direccion_completa"));
                    }
                }
            }
        } catch (SQLException e) {
            System.out.println("error en listar rol" + e);
        }

    }

    private int obtenerIddireccionSeleccionado() {
        int idDireccion = 0;
        String material = vista.getDireccioncombo().getSelectedItem().toString();

        int lastSpaceIndex = material.lastIndexOf(' ');
        if (lastSpaceIndex == -1) {
            JOptionPane.showMessageDialog(null, "Error: Dirección seleccionada no es válida.");
            return idDireccion;
        }

        String Calle = material.substring(0, lastSpaceIndex);
        String No_edificio = material.substring(lastSpaceIndex + 1);

        String sql = "SELECT id FROM direccion WHERE Calle = ? AND No_edificio = ?";
        try {
            ps = con.prepareStatement(sql);
            ps.setString(1, Calle);
            ps.setString(2, No_edificio);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                idDireccion = rs.getInt("id");
            }
        } catch (SQLException e) {
            System.out.println("Error al obtener ID de dirección: " + e);
        }
        return idDireccion;
    }

    public void agregar(persona persona) {
        String sql = "insert into persona(Curp,Nombre,Appat,Apmat,No_tel,Direccion) values(?, ?, ?, ?, ?, ?)";

        try {
            con = conexion.conectarbasedatos();
            ps = con.prepareStatement(sql);
            ps.setString(1, persona.getCurp());
            ps.setString(2, persona.getNombre());
            ps.setString(3, persona.getAppat());
            ps.setString(4, persona.getApmat());
            ps.setString(5, persona.getTelefono());
            ps.setInt(6, persona.getDireccion());
            ps.executeUpdate();
            JOptionPane.showMessageDialog(null, "Registro exitoso");

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Se ingresaron demasiados caracteres o se repitieron datos ", "Error", JOptionPane.ERROR_MESSAGE);

        }
    }

    public void actualizar(persona persona) {
        String sql = "update persona set Curp=?,Nombre=?,Appat=?,Apmat=?,No_tel=?,Direccion=? where Id=?";

        try {
            con = conexion.conectarbasedatos();
            ps = con.prepareStatement(sql);
            ps.setString(1, persona.getCurp());
            ps.setString(2, persona.getNombre());
            ps.setString(3, persona.getAppat());
            ps.setString(4, persona.getApmat());
            ps.setString(5, persona.getTelefono());
            ps.setInt(6, persona.getDireccion());
            ps.setInt(7, persona.getId());
            ps.executeUpdate();

        } catch (SQLException e) {
            System.out.println("error en actualizardao: " + e);
        }

    }

    public void borrar(int id) {
        String sql = "delete from persona where id=" + id;
        try {
            con = conexion.conectarbasedatos();
            ps = con.prepareStatement(sql);
            ps.executeUpdate();
            JOptionPane.showMessageDialog(null, "Registro borrado");

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "No se puede borrar esa persona ", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    public controladorpersona(personavista vista) {
        this.vista = vista;
        this.persona.setUsuario(usuario);
        vista.setVisible(true);
        agregareventos();
        listartabla();
        listarcombodireccion();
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
        String[] titulos = new String[]{"ID", "CURP", "Nombre", "Ap. paterno", "Ap. materno", "Telefono", "Direccion"};
        modelotabla = new DefaultTableModel(titulos, 0);
        List<persona> listapersona = listar();
        for (persona perso : listapersona) {
            modelotabla.addRow(new Object[]{perso.getId(), perso.getCurp(), perso.getNombre(), perso.getAppat(), perso.getApmat(), perso.getTelefono(), perso.getDir()});
        }
        vista.getTabla1().setModel(modelotabla);
        vista.getTabla1().setPreferredSize(new Dimension(450, modelotabla.getRowCount() * 16));
    }

    private void llenascampos(MouseEvent e) {
        JTable target = (JTable) e.getSource();
        int filaSeleccionada = target.getSelectedRow();
        if (filaSeleccionada != -1) { // Verificar si hay una fila seleccionada
            id = (int) vista.getTabla1().getModel().getValueAt(target.getSelectedRow(), 0);
            vista.getCurptext().setText(vista.getTabla1().getModel().getValueAt(filaSeleccionada, 1).toString());
            vista.getNombretext().setText(vista.getTabla1().getModel().getValueAt(filaSeleccionada, 2).toString());
            vista.getAppattext().setText(vista.getTabla1().getModel().getValueAt(filaSeleccionada, 3).toString());
            vista.getApmattext().setText(vista.getTabla1().getModel().getValueAt(filaSeleccionada, 4).toString());
            vista.getTeltext().setText(vista.getTabla1().getModel().getValueAt(filaSeleccionada, 5).toString());
        }
    }

    private boolean validardatos() {
        if ("".equals(vista.getCurptext().getText()) || "".equals(vista.getNombretext().getText())
                || "".equals(vista.getAppattext().getText()) || "".equals(vista.getApmattext().getText())
                || "".equals(vista.getTeltext().getText())) {
            JOptionPane.showMessageDialog(null, "Los campos no pueden estar vacios ", "Error", JOptionPane.ERROR_MESSAGE);
            return false;
        }
        return true;
    }

    private boolean cargardatos() {
        int direc = obtenerIddireccionSeleccionado();
        try {
            curp = vista.getCurptext().getText();
            nombre = vista.getNombretext().getText();
            appat = vista.getAppattext().getText();
            apmat = vista.getApmattext().getText();
            telefono = vista.getTeltext().getText();
            direccion = direc;
            return true;

        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(null, "El campo direccion debe ser numerico  ", "Error", JOptionPane.ERROR_MESSAGE);
            System.out.println("Error al cargar datos" + e);
            return false;
        }
    }

    private void limpiarcampos() {
        vista.getCurptext().setText("");
        vista.getNombretext().setText("");
        vista.getAppattext().setText("");
        vista.getApmattext().setText("");
        vista.getTeltext().setText("");
        id = 0;
        curp = "";
        nombre = "";
        appat = "";
        apmat = "";
        telefono = "";
        direccion = 0;
        control();
    }

    private void agregarpersona() {
        try {
            if (validardatos()) {
                if (cargardatos()) {
                    persona personano = new persona(curp, nombre, appat, apmat, telefono, direccion);
                    agregar(personano);
                    limpiarcampos();
                }
            }
        } catch (HeadlessException e) {
            JOptionPane.showMessageDialog(null, "Esa persona ya esta registrada ", "Error", JOptionPane.ERROR_MESSAGE);
        } finally {
            listartabla();
        }
    }

    private void actualizarpersona() {
        try {
            if (validardatos()) {
                if (cargardatos()) {
                    persona personano = new persona(id, curp, nombre, appat, apmat, telefono, direccion);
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
