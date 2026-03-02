package controlador;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConexionBD {

    Connection con;
    String driver = "com.mysql.cj.jdbc.Driver";
    String dbName = "carv1";
    String url = "jdbc:mysql://localhost:3306/" + dbName + "?useSSL=false&serverTimezone=UTC";
    String usuario = "root";
    String clave = "1234";

    public Connection conectarbasedatos() throws SQLException {
        try {
            Class.forName(driver);
            con = DriverManager.getConnection(url, usuario, clave);
        } catch (ClassNotFoundException | SQLException e) {
            System.out.println("No conecto " + e);
        }
        return con;
    }
}