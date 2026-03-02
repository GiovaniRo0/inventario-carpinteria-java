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
import modelo.materiaprima;
import modelo.producto;
import modelo.promat;
import vista.promatvista;

public class controladorpromat implements ActionListener {

    promat promat = new promat();
    promatvista vista = new promatvista();
    DefaultTableModel modelotabla = new DefaultTableModel();

    private int id = 0;
    private int producto;
    private int materia;

    ConexionBD conexion = new ConexionBD();
    Connection con;
    PreparedStatement ps;
    ResultSet rs;

    public List listar() {
        String sql = "SELECT hm.id, h.nombreproducto AS nombre_producto, mp.tipomadera AS tipo_madera "
                + "FROM producto_materiaprima hm "
                + "JOIN producto h ON hm.producto = h.No_producto "
                + "JOIN materiaprima mp ON hm.materiaprima = mp.id";
        List<promat> lista = new ArrayList<>();
        try {
            con = conexion.conectarbasedatos();
            ps = con.prepareStatement(sql);
            rs = ps.executeQuery();
            while (rs.next()) {
                promat promat = new promat();
                promat.setId(rs.getInt("id"));
                promat.setPro(rs.getString("nombre_producto"));
                promat.setMat(rs.getString("tipo_madera"));

                lista.add(promat);
            }
        } catch (SQLException e) {
            System.out.println("error al listardao: " + e);
        }
        return lista;
    }

    public void setUsuario(String nombre) {
        promat.setUsuario(nombre);
    }

    private int obtenerrol() {
        int idRol = 0;
        String nombreCompleto = promat.getUsuario();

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

    public List listarpro() {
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

    public List listarmat() {
        String sql = "select * from materiaprima";
        List<materiaprima> lista = new ArrayList<>();
        try {
            con = conexion.conectarbasedatos();
            ps = con.prepareStatement(sql);
            rs = ps.executeQuery();
            while (rs.next()) {
                materiaprima materiaprima = new materiaprima();
                materiaprima.setId(rs.getInt(1));
                materiaprima.setTamaño(rs.getString(2));
                materiaprima.setMadera(rs.getString(3));
                materiaprima.setPedido(rs.getInt(4));

                lista.add(materiaprima);
            }
        } catch (SQLException e) {
            System.out.println("error al listardao: " + e);
        }
        return lista;
    }

    public void listarcombopro() {
        try {
            String snl = "SELECT nombreproducto FROM producto";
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

    private int obtenerIdproSeleccionado() {
        int idRol = 0;
        String nombreCompleto = vista.getProductocombo().getSelectedItem().toString();

        String sql = "SELECT No_producto FROM producto WHERE nombreproducto = ?";
        try {
            ps = con.prepareStatement(sql);
            ps.setString(1, nombreCompleto);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                idRol = rs.getInt("No_producto");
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
                        vista.getMateriacombo().addItem(rs.getString("material"));
                    }
                }
            }
        } catch (SQLException e) {
            System.out.println("error en listar rol" + e);
        }

    }

    private int obtenerIdmatSeleccionado() {
        int idRol = 0;
        String material = vista.getMateriacombo().getSelectedItem().toString();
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

    public void agregar(promat promat) {
        String sql = "insert into producto_materiaprima(producto,materiaprima) values(?, ?)";

        try {
            con = conexion.conectarbasedatos();
            ps = con.prepareStatement(sql);
            ps.setInt(1, promat.getProducto());
            ps.setInt(2, promat.getMateria());

            ps.executeUpdate();

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Error al agregar datos: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            System.out.println("Error en agregardao" + e);

        }
    }

    public void actualizar(promat promat) {
        String sql = "UPDATE producto_materiaprima SET  producto = ?, materiaprima = ? WHERE id = ?";

        try {
            con = conexion.conectarbasedatos();
            ps = con.prepareStatement(sql);
            ps.setInt(1, promat.getProducto());
            ps.setInt(2, promat.getMateria());
            ps.setInt(3, promat.getId());

            ps.executeUpdate();

        } catch (SQLException e) {
            System.out.println("error en actualizardao: " + e);
        }

    }

    public void borrar(int id) {
        String sql = "delete from producto_materiaprima where id=" + id;
        try {
            con = conexion.conectarbasedatos();
            ps = con.prepareStatement(sql);
            ps.executeUpdate();
        } catch (SQLException e) {
            System.out.println("Error al borrardao: " + e);
        }
    }

    public controladorpromat(promatvista vista) {
        this.vista = vista;
        vista.setVisible(true);
        agregareventos();
        listartabla();
        listarcombomat();
        listarcombopro();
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
        String[] titulos = new String[]{"ID", "Producto", "Materia prima"};
        modelotabla = new DefaultTableModel(titulos, 0);
        List<promat> listamat = listar();
        for (promat ped : listamat) {
            modelotabla.addRow(new Object[]{ped.getId(), ped.getPro(), ped.getMat()});
        }
        vista.getTablahm().setModel(modelotabla);
        vista.getTablahm().setPreferredSize(new Dimension(450, modelotabla.getRowCount() * 16));
    }

    private void llenascampos(MouseEvent e) {
        JTable target = (JTable) e.getSource();
        int filaSeleccionada = target.getSelectedRow();
        if (filaSeleccionada != -1) { // Verificar si hay una fila seleccionada
            id = (int) vista.getTablahm().getModel().getValueAt(target.getSelectedRow(), 0);

        }
    }

    private boolean cargardatos() {
        int p = obtenerIdproSeleccionado();
        int m = obtenerIdmatSeleccionado();
        try {
            producto = p;
            materia = m;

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
                promat ped = new promat(producto, materia);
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
                promat personano = new promat(id, producto, materia);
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
