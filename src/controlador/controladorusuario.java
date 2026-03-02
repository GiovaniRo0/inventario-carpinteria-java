package controlador;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import javax.swing.JOptionPane;
import modelo.usuario;
import vista.login;
import vista.menuvista;

public class controladorusuario implements ActionListener {

    ConexionBD conexion = new ConexionBD();
    Connection con;
    PreparedStatement ps;
    ResultSet rs;

    login vista = new login();


   
   
    public controladorusuario(login vista) {
        this.vista = vista;
        vista.setVisible(true);
        agregareventos();
    }

    private void agregareventos() {
        vista.getBotoin().addActionListener(this);

    }

    public boolean loginusuario(usuario objeto) {

        boolean respuesta = false;

        String sql = "SELECT nombre,contraseña FROM usuario where nombre='" + objeto.getNombre() + "' and contraseña='" + objeto.getContra() + "'";

        try {
            con = conexion.conectarbasedatos();
            ps = con.prepareStatement(sql);
            rs = ps.executeQuery();
            while (rs.next()) {
                respuesta = true;
            }

        } catch (SQLException e) {
            System.out.println("Error al iniciar sesion");
        }
        return respuesta;
    }

    private void login() {
        usuario usuario = new usuario();
        if (!vista.txtusuario.getText().isEmpty() && !vista.txtcontra.getText().isEmpty()) {

            usuario.setNombre(vista.txtusuario.getText().trim());
            usuario.setContra(vista.txtcontra.getText().trim());
            if (loginusuario(usuario)) {

                menuvista menu = new menuvista();
                controladormenu hfh = new controladormenu(menu);
                hfh.setDatosusuario(usuario.getNombre());
                vista.dispose();

            } else {
                JOptionPane.showMessageDialog(null, "Usuario o clave incorectos");

            }
        } else {
            JOptionPane.showMessageDialog(null, "ingrese sus credenciales");
        }

    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == vista.botoin) {
            login();
        }

    }
}
