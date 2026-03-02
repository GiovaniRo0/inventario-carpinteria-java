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
import modelo.cliente;
import vista.clientevista;

public class controladorcliente implements ActionListener {

    ConexionBD conexion = new ConexionBD();
    Connection con;
    PreparedStatement ps;
    ResultSet rs;

    public void setUsuario(String nombre) {
        cliente.setUsuario(nombre);
    }

    private int obtenerrol() {
        int idRol = 0;
        String nombreCompleto = cliente.getUsuario();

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

    public List listar() {
        String sql = "SELECT c.No_cliente, CONCAT(p.Nombre, ' ', p.appat, ' ', p.apmat) AS nombre_completo FROM cliente c INNER JOIN persona p ON c.persona = p.id;";
        List<cliente> lista = new ArrayList<>();
        try {
            con = conexion.conectarbasedatos();
            ps = con.prepareStatement(sql);
            rs = ps.executeQuery();
            while (rs.next()) {
                cliente cliente = new cliente();
                cliente.setNocliente(rs.getInt("No_cliente"));
                cliente.setNombre(rs.getString("nombre_completo"));

                lista.add(cliente);
            }
        } catch (SQLException e) {
            System.out.println("error al listar: " + e);
        }
        return lista;
    }

    public void listarcombo() {
        try {
            String snl = "SELECT CONCAT(Nombre, ' ', appat, ' ', apmat) AS nombre_completo FROM persona";
            try (PreparedStatement ps = con.prepareStatement(snl)) {
                try (ResultSet rs = ps.executeQuery()) {
                    while (rs.next()) {
                        vista.getPersonacombo().addItem(rs.getString("nombre_completo"));
                    }
                }
            }
        } catch (SQLException e) {
            System.out.println("error en listar rol" + e);
        }

    }

    private int obtenerIdRolSeleccionado() {
        int idRol = 0;
        String nombreCompleto = vista.getPersonacombo().getSelectedItem().toString();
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

    public void agregar(cliente cliente) {
        String sql = "insert into cliente(persona) values(?)";

        try {
            con = conexion.conectarbasedatos();
            ps = con.prepareStatement(sql);
            ps.setInt(1, cliente.getPersona());
            ps.executeUpdate();
            JOptionPane.showMessageDialog(null, "Registro exitoso");
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Se ingresaron demasiados caracteres o se repitieron datos ", "Error", JOptionPane.ERROR_MESSAGE);

        }
    }

    public void actualizar(cliente cliente) {
        String sql = "update cliente set persona=? where No_cliente=?";

        try {
            con = conexion.conectarbasedatos();
            ps = con.prepareStatement(sql);
            ps.setInt(1, cliente.getPersona());
            ps.setInt(2, cliente.getNocliente());

            ps.executeUpdate();

        } catch (SQLException e) {
            System.out.println("error en actualizardao: " + e);
        }

    }

    public void borrar(int nocliente) {
        String sql = "delete from cliente where No_cliente=" + nocliente;
        try {
            con = conexion.conectarbasedatos();
            ps = con.prepareStatement(sql);
            ps.executeUpdate();
            JOptionPane.showMessageDialog(null, "Registro borrado");
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "No se puede borrar ese cliente ", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
    cliente cliente = new cliente();
    clientevista vista = new clientevista();
    DefaultTableModel modelotabla = new DefaultTableModel();

    private int No_cliente = 0;
    private int persona;

    public controladorcliente(clientevista vista) {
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
            public void mouseClicked(MouseEvent e) {
                llenascampos(e);
            }
        });
    }

    private void listartabla() {
        String[] titulos = new String[]{"No_cliente", "Persona"};
        modelotabla = new DefaultTableModel(titulos, 0);
        List<cliente> listapersona = listar();
        for (cliente cli : listapersona) {
            modelotabla.addRow(new Object[]{cli.getNocliente(), cli.getNombre()});
        }
        vista.getTabla1().setModel(modelotabla);
        vista.getTabla1().setPreferredSize(new Dimension(450, modelotabla.getRowCount() * 16));
    }

    private void llenascampos(MouseEvent e) {
        try {
            JTable target = (JTable) e.getSource();
            int filaSeleccionada = target.getSelectedRow();
            if (filaSeleccionada != -1) { // Verificar si hay una fila seleccionada
                No_cliente = (int) vista.getTabla1().getModel().getValueAt(target.getSelectedRow(), 0);

            }
        } catch (Exception em) {

        }
    }

    private boolean validardatos() {
        if ("".equals(vista.getPersonacombo())) {
            JOptionPane.showMessageDialog(null, "Los campos no pueden estar vacios ", "Error", JOptionPane.ERROR_MESSAGE);
            return false;
        }
        return true;
    }

    private boolean cargardatos() {
        int jiji = obtenerIdRolSeleccionado();
        try {
            persona = jiji;
            return true;
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(null, "El campo debe ser numerico  ", "Error", JOptionPane.ERROR_MESSAGE);
            System.out.println("Error al cargar datos" + e);
            return false;
        }
    }

    private void limpiarcampos() {
        No_cliente = 0;
        persona = 0;
    }

    private void agregarcliente() {
        try {
            if (validardatos()) {
                if (cargardatos()) {
                    cliente cli = new cliente(No_cliente, persona);
                    agregar(cli);
                    limpiarcampos();
                }
            }
        } catch (HeadlessException e) {
            JOptionPane.showMessageDialog(null, "Este cliente ya esta registrado ", "Error", JOptionPane.ERROR_MESSAGE);
            System.out.println("Error al agregarC: " + e);
        } finally {
            listartabla();
        }
    }

    private void actualizarcliente() {
        try {
            if (validardatos()) {
                if (cargardatos()) {
                    cliente cli = new cliente(No_cliente, persona);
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
            borrar(No_cliente);
            if (No_cliente != 0) {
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
