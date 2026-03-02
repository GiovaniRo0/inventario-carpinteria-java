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
import vista.materiaprimavista;

public class controladormateriaprima implements ActionListener {

    materiaprima materiaprima = new materiaprima();
    materiaprimavista vista = new materiaprimavista();
    DefaultTableModel modelotabla = new DefaultTableModel();

    private int id = 0;
    private String tamaño;
    private String madera;
    private int pedido;

    ConexionBD conexion = new ConexionBD();
    Connection con;
    PreparedStatement ps;
    ResultSet rs;

    public List listar() {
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

    public void setUsuario(String nombre) {
        materiaprima.setUsuario(nombre);
    }

    private int obtenerrol() {
        int idRol = 0;
        String nombreCompleto = materiaprima.getUsuario();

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

    public void listarcombomat() {
        try {
            String snl = "SELECT id FROM pedmatdetalle";
            try (PreparedStatement ps = con.prepareStatement(snl)) {
                try (ResultSet rs = ps.executeQuery()) {
                    while (rs.next()) {
                        vista.getPedidocombo().addItem(rs.getString("id"));
                    }
                }
            }
        } catch (SQLException e) {
            System.out.println("error en listar rol" + e);
        }

    }

    private int obtenerIdmatSeleccionado() {
        int idRol = 0;
        String nombreCompleto = vista.getPedidocombo().getSelectedItem().toString();

        String sql = "SELECT id FROM pedmatdetalle WHERE id = ?";
        try {
            ps = con.prepareStatement(sql);
            ps.setString(1, nombreCompleto);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                idRol = rs.getInt("id");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return idRol;
    }

    public void agregar(materiaprima materiaprima) {
        String sql = "insert into materiaprima(tamaño,tipomadera,pedido) values(?, ?, ?)";

        try {
            con = conexion.conectarbasedatos();
            ps = con.prepareStatement(sql);
            ps.setString(1, materiaprima.getTamaño());
            ps.setString(2, materiaprima.getMadera());
            ps.setInt(3, materiaprima.getPedido());

            ps.executeUpdate();

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Error al agregar datos: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            System.out.println("Error en agregardao" + e);

        }
    }

    public void actualizar(materiaprima materiaprima) {
        String sql = "UPDATE materiaprima SET  tamaño = ?, tipomadera = ?, pedido = ? WHERE id = ?";

        try {
            con = conexion.conectarbasedatos();
            ps = con.prepareStatement(sql);
            ps.setString(1, materiaprima.getTamaño());
            ps.setString(2, materiaprima.getMadera());
            ps.setInt(3, materiaprima.getPedido());
            ps.setInt(4, materiaprima.getId());

            ps.executeUpdate();

        } catch (SQLException e) {
            System.out.println("error en actualizardao: " + e);
        }

    }

    public void borrar(int id) {
        String sql = "delete from materiaprima where id=" + id;
        try {
            con = conexion.conectarbasedatos();
            ps = con.prepareStatement(sql);
            ps.executeUpdate();
            JOptionPane.showMessageDialog(null, "Registro borrado");
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "No se puede borrar esa materia ", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    public controladormateriaprima(materiaprimavista vista) {
        this.vista = vista;
        vista.setVisible(true);
        agregareventos();
        listartabla();
        listarcombomat();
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
        String[] titulos = new String[]{"ID", "Tamaño", "Madera", "Pedido"};
        modelotabla = new DefaultTableModel(titulos, 0);
        List<materiaprima> listamat = listar();
        for (materiaprima ped : listamat) {
            modelotabla.addRow(new Object[]{ped.getId(), ped.getTamaño(), ped.getMadera(), ped.getPedido()});
        }
        vista.getTabla1().setModel(modelotabla);
        vista.getTabla1().setPreferredSize(new Dimension(450, modelotabla.getRowCount() * 16));
    }

    private void llenascampos(MouseEvent e) {
        JTable target = (JTable) e.getSource();
        int filaSeleccionada = target.getSelectedRow();
        if (filaSeleccionada != -1) { // Verificar si hay una fila seleccionada
            id = (int) vista.getTabla1().getModel().getValueAt(target.getSelectedRow(), 0);
            vista.getTamañotext().setText(vista.getTabla1().getModel().getValueAt(filaSeleccionada, 1).toString());
            vista.getMaderatext().setText(vista.getTabla1().getModel().getValueAt(filaSeleccionada, 2).toString());

        }
    }

    private boolean validardatos() {
        if ("".equals(vista.getTamañotext().getText()) || "".equals(vista.getMaderatext().getText())) {
            JOptionPane.showMessageDialog(null, "Los campos no pueden estar vacios ", "Error", JOptionPane.ERROR_MESSAGE);
            return false;
        }
        return true;
    }

    private boolean cargardatos() {
        int ma = obtenerIdmatSeleccionado();
        try {
            tamaño = vista.getTamañotext().getText();
            madera = vista.getMaderatext().getText();
            pedido = ma;

            return true;
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(null, "Error al cargar datos: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            System.out.println("Error al cargar datos: " + e);
            return false;
        }
    }

    private void limpiarcampos() {
        vista.getTamañotext().setText("");
        vista.getMaderatext().setText("");

        id = 0;
        tamaño = "";
        madera = "";
        pedido = 0;

    }

    private void agregarpersona() {
        try {
            if (validardatos()) {
                if (cargardatos()) {
                    materiaprima ped = new materiaprima(tamaño, madera, pedido);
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
                    materiaprima personano = new materiaprima(id, tamaño, madera, pedido);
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
