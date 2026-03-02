package carv1;

import controlador.controladorusuario;
import vista.login;

public class Carv1 {

    public static void main(String[] args) {

        login vistaLogin = new login();
        controladorusuario controladorregistro = new controladorusuario(vistaLogin);
    }

}