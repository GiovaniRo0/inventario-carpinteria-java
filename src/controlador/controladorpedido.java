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
import modelo.pedido;
import vista.detallepedidovista;
import vista.pedidovista;

public class controladorpedido implements ActionListener {

    pedido pedido = new pedido();
    pedidovista vista = new pedidovista();
    DefaultTableModel modelotabla = new DefaultTableModel();

    private int nopedido = 0;
    private String fecha;
    private int cliente;
    private int valor;
    private int usuario;

    ConexionBD conexion = new ConexionBD();
    Connection con;
    PreparedStatement ps;
    ResultSet rs;

    public List listar() {
        String sql = "SELECT p.No_pedido, p.Fecha, pe.Nombre AS nombre_cliente, u.nombre AS nombre_usuario, p.Valor "
                + "FROM pedido p "
                + "JOIN cliente c ON p.Cliente = c.No_cliente "
                + "JOIN persona pe ON c.persona = pe.id "
                + "JOIN usuario u ON p.usuario = u.Id";
        List<pedido> lista = new ArrayList<>();
        try {
            con = conexion.conectarbasedatos();
            ps = con.prepareStatement(sql);
            rs = ps.executeQuery();
            while (rs.next()) {
                pedido pedido = new pedido();
                pedido.setNopedido(rs.getInt("No_pedido"));
                pedido.setFecha(rs.getString("Fecha"));
                pedido.setClien(rs.getString("nombre_cliente"));
                pedido.setValor(rs.getInt("Valor"));
                pedido.setUsa(rs.getString("nombre_usuario"));

                lista.add(pedido);
            }
        } catch (SQLException e) {
            System.out.println("error al listardao: " + e);
        }
        return lista;
    }

    public void setUsuario(String nombre) {
        pedido.setUsuarios(nombre);
    }

    private int obtenerrol() {
        int idRol = 0;
        String nombreCompleto = pedido.getUsuarios();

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

    public void listarcombocliente() {
        try {
            String snl = "SELECT p.Nombre FROM cliente e INNER JOIN persona p ON e.persona = p.id";
            try (PreparedStatement ps = con.prepareStatement(snl)) {
                try (ResultSet rs = ps.executeQuery()) {
                    while (rs.next()) {
                        vista.getClientebox().addItem(rs.getString("Nombre"));
                    }
                }
            }
        } catch (SQLException e) {
            System.out.println("error en listar rol" + e);
        }

    }

    private int obtenerIdclienteSeleccionado() {
        int idRol = 0;
        String nombreCompleto = vista.getClientebox().getSelectedItem().toString();

        String sql = "SELECT e.No_cliente FROM cliente e INNER JOIN persona p ON e.persona = p.id WHERE p.Nombre = ?";
        try {
            ps = con.prepareStatement(sql);
            ps.setString(1, nombreCompleto);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                idRol = rs.getInt("No_cliente");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return idRol;
    }

    public void listarcombousuario() {
        try {
            String snl = "SELECT nombre FROM usuario";
            try (PreparedStatement ps = con.prepareStatement(snl)) {
                try (ResultSet rs = ps.executeQuery()) {
                    while (rs.next()) {
                        vista.getUsariobox().addItem(rs.getString("nombre"));
                    }
                }
            }
        } catch (SQLException e) {
            System.out.println("error en listar rol" + e);
        }

    }

    private int obtenerIdusuarioSeleccionado() {
        int idRol = 0;
        String nombreCompleto = vista.getUsariobox().getSelectedItem().toString();

        String sql = "SELECT id FROM usuario WHERE nombre = ?";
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

    public void agregar(pedido pedido) {
        String sql = "insert into pedido(Fecha,Cliente,Valor,usuario) values(?, ?, ?, ?)";

        try {
            con = conexion.conectarbasedatos();
            ps = con.prepareStatement(sql);
            ps.setString(1, pedido.getFecha());
            ps.setInt(2, pedido.getCliente());
            ps.setInt(3, pedido.getValor());
            ps.setInt(4, pedido.getUsuario());
            ps.executeUpdate();

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Error al agregar cliente: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            System.out.println("Error en agregardao" + e);

        }
    }

    public void actualizar(pedido pedido) {
        String sql = "UPDATE pedido SET Fecha = ?, Cliente = ?, Valor = ?,usuario = ? WHERE No_pedido = ?";

        try {
            con = conexion.conectarbasedatos();
            ps = con.prepareStatement(sql);
            ps.setString(1, pedido.getFecha());
            ps.setInt(2, pedido.getCliente());
            ps.setInt(3, pedido.getValor());
            ps.setInt(4, pedido.getUsuario());
            ps.setInt(5, pedido.getNopedido());
            ps.executeUpdate();

            ps.executeUpdate();

        } catch (SQLException e) {
            System.out.println("error en actualizardao: " + e);
        }

    }

    public void borrar(int nopedido) {
        String sql = "delete from pedido where No_pedido=" + nopedido;
        try {
            con = conexion.conectarbasedatos();
            ps = con.prepareStatement(sql);
            ps.executeUpdate();
            JOptionPane.showMessageDialog(null, "Registro borrado");
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "No se puede borrar ese pedido ", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    public controladorpedido(pedidovista vista) {
        this.vista = vista;
        vista.setVisible(true);
        agregareventos();
        listartabla();
        listarcombocliente();
        listarcombousuario();
    }

    private void agregareventos() {
        vista.getAgregar().addActionListener(this);
        vista.getActualizar().addActionListener(this);
        vista.getBorrar().addActionListener(this);
        vista.getLimpiar().addActionListener(this);
        vista.detallepedido.addActionListener(this);
        vista.getTabla1().addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent e) {
                llenascampos(e);
            }
        });
    }

    private void listartabla() {
        String[] titulos = new String[]{"No.pedido", "Fecha", "Cliente", "Valor", "Usuario"};
        modelotabla = new DefaultTableModel(titulos, 0);
        List<pedido> listapersona = listar();
        for (pedido ped : listapersona) {
            modelotabla.addRow(new Object[]{ped.getNopedido(), ped.getFecha(), ped.getClien(), ped.getValor(), ped.getUsa()});
        }
        vista.getTabla1().setModel(modelotabla);
        vista.getTabla1().setPreferredSize(new Dimension(450, modelotabla.getRowCount() * 16));
    }

    private void llenascampos(MouseEvent e) {
        JTable target = (JTable) e.getSource();
        int filaSeleccionada = target.getSelectedRow();
        if (filaSeleccionada != -1) { // Verificar si hay una fila seleccionada
            nopedido = (int) vista.getTabla1().getModel().getValueAt(target.getSelectedRow(), 0);
            vista.getFechatext().setText(vista.getTabla1().getModel().getValueAt(filaSeleccionada, 1).toString());
            vista.getValortext().setText(vista.getTabla1().getModel().getValueAt(filaSeleccionada, 3).toString());

        }
    }

    private boolean validardatos() {
        if ("".equals(vista.getFechatext().getText())
                || "".equals(vista.getValortext().getText())) {
            JOptionPane.showMessageDialog(null, "Los campos no pueden estar vacios ", "Error", JOptionPane.ERROR_MESSAGE);
            return false;
        }
        return true;
    }

    private boolean cargardatos() {
        int cli = obtenerIdclienteSeleccionado();
        int us = obtenerIdusuarioSeleccionado();
        try {
            fecha = vista.getFechatext().getText();
            cliente = cli;
            valor = Integer.parseInt(vista.getValortext().getText());
            usuario = us;

            return true;
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(null, "Error al cargar datos: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            System.out.println("Error al cargar datos aqui: " + e);
            System.out.println(cli);
            return false;
        }
    }

    private void limpiarcampos() {
        vista.getFechatext().setText("");
        vista.getValortext().setText("");

        nopedido = 0;
        fecha = "";
        cliente = 0;
        valor = 0;
        usuario = 0;

    }

    private void agregarpersona() {
        try {
            if (validardatos()) {
                if (cargardatos()) {
                    pedido ped = new pedido(fecha, cliente, valor, usuario);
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
                    pedido personano = new pedido(nopedido, fecha, cliente, valor, usuario);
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
            borrar(nopedido);
            if (nopedido != 0) {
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

    public void abrirVentanadetallepedido(String nombreUsuario) {
        detallepedidovista vista1 = new detallepedidovista();
        controladordetallepedido controlador = new controladordetallepedido(vista1);
        controlador.inicializarUsuario(nombreUsuario);
        vista1.setVisible(true);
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
        if (e.getSource() == vista.detallepedido) {
            String gg = pedido.getUsuarios();
            abrirVentanadetallepedido(gg);
        }
    }
}
