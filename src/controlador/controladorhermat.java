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
import modelo.hermat;
import modelo.herramientas;
import vista.hermatvista;

public class controladorhermat implements ActionListener {

    herramientas herramientas = new herramientas();
    hermat hermat = new hermat();
    hermatvista vista = new hermatvista();
    DefaultTableModel modelotabla = new DefaultTableModel();

    private int id = 0;
    private int herramienta;
    private int materia;

    ConexionBD conexion = new ConexionBD();
    Connection con;
    PreparedStatement ps;
    ResultSet rs;

    public List listar() {
        String sql = "SELECT hm.id, h.nombre AS nombre_herramienta, mp.tipomadera AS tipo_madera "
                + "FROM herramientasmateriaprima hm "
                + "JOIN herramientas h ON hm.herramientas = h.no_herramienta "
                + "JOIN materiaprima mp ON hm.materiaprima = mp.id";
        List<hermat> lista = new ArrayList<>();
        try {
            con = conexion.conectarbasedatos();
            ps = con.prepareStatement(sql);
            rs = ps.executeQuery();
            while (rs.next()) {
                hermat hermat = new hermat();
                hermat.setId(rs.getInt("id"));
                hermat.setHerram(rs.getString("nombre_herramienta"));
                hermat.setMateriap(rs.getString("tipo_madera"));

                lista.add(hermat);
            }
        } catch (SQLException e) {
            System.out.println("error al listardao: " + e);
        }
        return lista;
    }

    public void setUsuario(String nombre) {
        hermat.setUsuario(nombre);
    }

    private int obtenerrol() {
        int idRol = 0;
        String nombreCompleto = hermat.getUsuario();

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
            String snl = "SELECT nombre FROM herramientas";
            try (PreparedStatement ps = con.prepareStatement(snl)) {
                try (ResultSet rs = ps.executeQuery()) {
                    while (rs.next()) {
                        vista.getHerramientacombo().addItem(rs.getString("nombre"));
                    }
                }
            }
        } catch (SQLException e) {
            System.out.println("error en listar rol" + e);
        }

    }

    private int obtenerIdherSeleccionado() {
        int idRol = 0;
        String nombreCompleto = vista.getHerramientacombo().getSelectedItem().toString();

        String sql = "SELECT no_herramienta FROM herramientas WHERE nombre = ?";
        try {
            ps = con.prepareStatement(sql);
            ps.setString(1, nombreCompleto);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                idRol = rs.getInt("no_herramienta");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return idRol;
    }

    public void listarcombomat() {
        try {
            String snl = "SELECT CONCAT(tipomadera, ' ', tamaño) AS material FROM materiaprima";
            try (PreparedStatement ps = con.prepareStatement(snl)) {
                try (ResultSet rs = ps.executeQuery()) {
                    while (rs.next()) {
                        vista.getMateriaprimacombo().addItem(rs.getString("material"));
                    }
                }
            }
        } catch (SQLException e) {
            System.out.println("error en listar rol" + e);
        }

    }

    private int obtenerIdmatSeleccionado() {
        int idRol = 0;
        String material = vista.getMateriaprimacombo().getSelectedItem().toString();
        String[] mat = material.split(" ");
        String tipomadera = mat[0];
        String tamaño = mat[1];

        String sql = "SELECT id FROM materiaprima WHERE tipomadera = ? AND tamaño = ?";
        try {
            ps = con.prepareStatement(sql);
            ps.setString(1, tipomadera);
            ps.setString(2, tamaño);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                idRol = rs.getInt("id");
            }
        } catch (SQLException e) {
        }
        return idRol;
    }

    public void agregar(hermat hermat) {
        String sql = "insert into herramientasmateriaprima(herramientas,materiaprima) values(?, ?)";

        try {
            con = conexion.conectarbasedatos();
            ps = con.prepareStatement(sql);
            ps.setInt(1, hermat.getHerramienta());
            ps.setInt(2, hermat.getMateria());

            ps.executeUpdate();

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Error al agregar datos: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            System.out.println("Error en agregardao" + e);

        }
    }

    public void actualizar(hermat hermat) {
        String sql = "UPDATE herramientasmateriaprima SET  herramientas = ?, materiaprima = ? WHERE id = ?";

        try {
            con = conexion.conectarbasedatos();
            ps = con.prepareStatement(sql);
            ps.setInt(1, hermat.getHerramienta());
            ps.setInt(2, hermat.getMateria());
            ps.setInt(3, hermat.getId());

            ps.executeUpdate();

        } catch (SQLException e) {
            System.out.println("error en actualizardao: " + e);
        }

    }

    public void borrar(int id) {
        String sql = "delete from herramientasmateriaprima where id=" + id;
        try {
            con = conexion.conectarbasedatos();
            ps = con.prepareStatement(sql);
            ps.executeUpdate();
        } catch (SQLException e) {
            System.out.println("Error al borrardao: " + e);
        }
    }

    public controladorhermat(hermatvista vista) {
        this.vista = vista;
        vista.setVisible(true);
        agregareventos();
        listartabla();
        listarcombo();
        listarcombomat();

    }

    private void agregareventos() {
        vista.getAgregar().addActionListener(this);
        vista.getActualizar().addActionListener(this);
        vista.getBorrar().addActionListener(this);
        vista.getTablahm().addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent e) {
                llenascampos(e);
            }
        });
    }

    private void listartabla() {
        String[] titulos = new String[]{"ID", "Herramienta", "Materia prima"};
        modelotabla = new DefaultTableModel(titulos, 0);
        List<hermat> listamat = listar();
        for (hermat ped : listamat) {
            modelotabla.addRow(new Object[]{ped.getId(), ped.getHerram(), ped.getMateriap()});
        }
        vista.getTablahm().setModel(modelotabla);
        vista.getTablahm().setPreferredSize(new Dimension(450, modelotabla.getRowCount() * 16));
    }

    private void llenascampos(MouseEvent e) {
        JTable target = (JTable) e.getSource();
        int filaSeleccionada = target.getSelectedRow();
        if (filaSeleccionada != -1) {
            id = (int) vista.getTablahm().getModel().getValueAt(target.getSelectedRow(), 0);

        }
    }

    private boolean cargardatos() {
        int mat = obtenerIdmatSeleccionado();
        int her = obtenerIdherSeleccionado();
        try {
            herramienta = her;
            materia = mat;

            return true;
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(null, "Error al cargar datos: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            System.out.println("Error al cargar datos: " + e);
            return false;
        }
    }

    private void agregarpersona() {
        try {

            if (cargardatos()) {
                hermat ped = new hermat(herramienta, materia);
                agregar(ped);
                JOptionPane.showMessageDialog(null, "Registro exitoso");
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

            if (cargardatos()) {
                hermat personano = new hermat(id, herramienta, materia);
                actualizar(personano);
                JOptionPane.showMessageDialog(null, "Registro actualizado");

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
                JOptionPane.showMessageDialog(null, "Registro borrado");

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
    }
}
