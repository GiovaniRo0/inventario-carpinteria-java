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
import modelo.proveedor;
import vista.proveedorvista;

public class controladorproveedor implements ActionListener {

    proveedor proveedor = new proveedor();
    proveedorvista vista = new proveedorvista();
    DefaultTableModel modelotabla = new DefaultTableModel();

    private int noproveedor = 0;
    private int persona;
    private String empresa;
    ConexionBD conexion = new ConexionBD();
    Connection con;
    PreparedStatement ps;
    ResultSet rs;

    public List listar() {
        String sql = "SELECT c.noproveedor, CONCAT(p.Nombre, ' ', p.appat, ' ', p.apmat) AS nombre_completo,c.empresa"
                + " FROM proveedor c INNER JOIN persona p ON c.persona = p.id";
        List<proveedor> lista = new ArrayList<>();
        try {
            con = conexion.conectarbasedatos();
            ps = con.prepareStatement(sql);
            rs = ps.executeQuery();
            while (rs.next()) {
                proveedor proveedor = new proveedor();
                proveedor.setNoproveedor(rs.getInt("noproveedor"));
                proveedor.setPer(rs.getString("nombre_completo"));
                proveedor.setEmpresa(rs.getString("empresa"));

                lista.add(proveedor);
            }
        } catch (SQLException e) {
            System.out.println("error al listar: " + e);
        }
        return lista;
    }
    
    public void setUsuario(String nombre) {
        proveedor.setUsuarios(nombre);
    }

    private int obtenerrol() {
        int idRol = 0;
        String nombreCompleto = proveedor.getUsuarios();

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
                        vista.getPersonacombo().addItem(rs.getString("nombre_completo"));
                    }
                }
            }
        } catch (SQLException e) {
            System.out.println("error en listar rol" + e);
        }

    }

    private int obtenerIdpersonaSeleccionado() {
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

    public void agregar(proveedor proveedor) {
        String sql = "insert into proveedor(persona,empresa) values(?, ?)";

        try {
            con = conexion.conectarbasedatos();
            ps = con.prepareStatement(sql);
            ps.setInt(1, proveedor.getPersona());
            ps.setString(2, proveedor.getEmpresa());
            ps.executeUpdate();
            JOptionPane.showMessageDialog(null, "Registro exitoso");

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Se ingresaron demasiados caracteres o se repitieron datos ", "Error", JOptionPane.ERROR_MESSAGE);

        }
    }

    public void actualizar(proveedor proveedor) {
        String sql = "update proveedor set persona=?,empresa=? where noproveedor=?";

        try {
            con = conexion.conectarbasedatos();
            ps = con.prepareStatement(sql);
            ps.setInt(1, proveedor.getPersona());
            ps.setString(2, proveedor.getEmpresa());
            ps.setInt(3, proveedor.getNoproveedor());

            ps.executeUpdate();

        } catch (SQLException e) {
            System.out.println("error en actualizardao: " + e);
        }

    }

    public void borrar(int noproveedor) {
        String sql = "delete from proveedor where noproveedor=" + noproveedor;
        try {
            con = conexion.conectarbasedatos();
            ps = con.prepareStatement(sql);
            ps.executeUpdate();                
            JOptionPane.showMessageDialog(null, "Registro borrado");
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "No se puede borrar ese proveedor ", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    public controladorproveedor(proveedorvista vista) {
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
        vista.getTabla().addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent e) {
                llenascampos(e);
            }
        });
    }

    private void listartabla() {
        String[] titulos = new String[]{"No.proveedor", "persona", "empresa"};
        modelotabla = new DefaultTableModel(titulos, 0);
        List<proveedor> listaproveedor = listar();
        for (proveedor perso : listaproveedor) {
            modelotabla.addRow(new Object[]{perso.getNoproveedor(), perso.getPer(), perso.getEmpresa()});
        }
        vista.getTabla().setModel(modelotabla);
        vista.getTabla().setPreferredSize(new Dimension(450, modelotabla.getRowCount() * 16));
    }

    private void llenascampos(MouseEvent e) {
        JTable target = (JTable) e.getSource();
        int filaSeleccionada = target.getSelectedRow();
        if (filaSeleccionada != -1) { // Verificar si hay una fila seleccionada
            noproveedor = (int) vista.getTabla().getModel().getValueAt(target.getSelectedRow(), 0);
            vista.getEmpresatext().setText(vista.getTabla().getModel().getValueAt(filaSeleccionada, 2).toString());
        }
    }

    private boolean validardatos() {
        if ("".equals(vista.getEmpresatext().getText())) {
            JOptionPane.showMessageDialog(null, "Los campos no pueden estar vacios ", "Error", JOptionPane.ERROR_MESSAGE);
            return false;
        }
        return true;
    }

    private boolean cargardatos() {
        int pe=obtenerIdpersonaSeleccionado();
        try {
            persona =pe;
            empresa = vista.getEmpresatext().getText();
            return true;
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(null, "El campo persona debe ser numerico  ", "Error", JOptionPane.ERROR_MESSAGE);
            System.out.println("Error al cargar datos" + e);
            return false;
        }
    }

    private void limpiarcampos() {
        vista.getEmpresatext().setText("");

        noproveedor = 0;
        persona = 0;
        empresa = "";

    }

    private void agregarnoproveedor() {
        try {
            if (validardatos()) {
                if (cargardatos()) {
                    proveedor proveedor = new proveedor(persona, empresa);
                    agregar(proveedor);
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

    private void actualizarnoproveedor() {
        try {
            if (validardatos()) {
                if (cargardatos()) {
                    proveedor proveedor = new proveedor(noproveedor, persona, empresa);
                    actualizar(proveedor);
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

    private void borrarnoproveedor() {
        try {
            borrar(noproveedor);
            if (noproveedor != 0) {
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
            agregarnoproveedor();
        }
        if (e.getSource() == vista.actualizar) {
            actualizarnoproveedor();
        }
        if (e.getSource() == vista.borrar) {
            borrarnoproveedor();
        }
        if (e.getSource() == vista.limpiar) {
            limpiarcampos();
        }
    }
}
