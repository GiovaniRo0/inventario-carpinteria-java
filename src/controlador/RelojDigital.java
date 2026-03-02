package controlador;

import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import javax.swing.JLabel;

public class RelojDigital extends Thread {

    private JLabel labelTiempo;

    public RelojDigital(JLabel labelTiempo) {
        this.labelTiempo = labelTiempo;
    }

    public void run() {
        while (true) {
            try {
                LocalTime horaActual = LocalTime.now();

                String tiempo = horaActual.format(DateTimeFormatter.ofPattern("HH:mm:ss"));

                labelTiempo.setText(tiempo);

                Thread.sleep(1000);
            } catch (InterruptedException ex) {
                System.err.println("Error del sistema: " + ex.getMessage());
            }
        }
    }

}