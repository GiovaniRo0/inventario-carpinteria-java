package vista;

import controlador.RelojDigital;
import java.awt.Dimension;
import javax.swing.JMenu;
import javax.swing.JMenuItem;

public class menuvista extends javax.swing.JFrame {

    public menuvista() {
        initComponents();
        this.setSize(new Dimension(1200, 700));
        this.setExtendedState(this.MAXIMIZED_BOTH);
        this.setLocationRelativeTo(null);
        this.setTitle("Inventario para carpinteria");
        RelojDigital r = new RelojDigital(labelreloj);
        r.start();
    }



    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jMenuItem1 = new javax.swing.JMenuItem();
        jMenuItem2 = new javax.swing.JMenuItem();
        jMenuItem10 = new javax.swing.JMenuItem();
        jPanel1 = new javax.swing.JPanel();
        jPanel2 = new javax.swing.JPanel();
        jPanel3 = new javax.swing.JPanel();
        labelreloj = new javax.swing.JLabel();
        usu = new javax.swing.JLabel();
        jLabel1 = new javax.swing.JLabel();
        jMenuBar1 = new javax.swing.JMenuBar();
        jMenu1 = new javax.swing.JMenu();
        usuarios = new javax.swing.JMenuItem();
        empleados = new javax.swing.JMenuItem();
        jMenu2 = new javax.swing.JMenu();
        gpersonas = new javax.swing.JMenuItem();
        direccion = new javax.swing.JMenuItem();
        jMenu3 = new javax.swing.JMenu();
        productos = new javax.swing.JMenuItem();
        jMenu4 = new javax.swing.JMenu();
        clientes = new javax.swing.JMenuItem();
        pedidos = new javax.swing.JMenuItem();
        jMenu6 = new javax.swing.JMenu();
        matprim = new javax.swing.JMenuItem();
        herra = new javax.swing.JMenuItem();
        proveedor = new javax.swing.JMenuItem();
        pedmat = new javax.swing.JMenuItem();
        jMenu7 = new javax.swing.JMenu();
        hermat = new javax.swing.JMenuItem();
        matprod = new javax.swing.JMenuItem();
        salir = new javax.swing.JMenu();

        jMenuItem1.setText("jMenuItem1");

        jMenuItem2.setText("jMenuItem2");

        jMenuItem10.setText("jMenuItem10");

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jPanel1.setBackground(new java.awt.Color(0, 0, 0));

        jPanel2.setBackground(new java.awt.Color(0, 0, 0));

        javax.swing.GroupLayout jPanel3Layout = new javax.swing.GroupLayout(jPanel3);
        jPanel3.setLayout(jPanel3Layout);
        jPanel3Layout.setHorizontalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(labelreloj, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, 106, Short.MAX_VALUE)
        );
        jPanel3Layout.setVerticalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel3Layout.createSequentialGroup()
                .addGap(0, 0, Short.MAX_VALUE)
                .addComponent(labelreloj, javax.swing.GroupLayout.PREFERRED_SIZE, 26, javax.swing.GroupLayout.PREFERRED_SIZE))
        );

        usu.setForeground(new java.awt.Color(255, 255, 255));

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jPanel3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 913, Short.MAX_VALUE)
                .addComponent(usu, javax.swing.GroupLayout.PREFERRED_SIZE, 169, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(jPanel3, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(usu, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap(12, Short.MAX_VALUE))
        );

        jLabel1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/img/carpinteria.jpg"))); // NOI18N

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel1)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(jLabel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
        );

        jMenu1.setText("Usuario");
        jMenu1.setPreferredSize(new java.awt.Dimension(170, 50));

        usuarios.setText("Gestionar usuarios");
        jMenu1.add(usuarios);

        empleados.setText("Empleados");
        jMenu1.add(empleados);

        jMenuBar1.add(jMenu1);

        jMenu2.setText("Personas");
        jMenu2.setPreferredSize(new java.awt.Dimension(170, 50));

        gpersonas.setText("Gestionar personas");
        gpersonas.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                gpersonasMouseClicked(evt);
            }
        });
        jMenu2.add(gpersonas);

        direccion.setText("Gestionar direcciones");
        jMenu2.add(direccion);

        jMenuBar1.add(jMenu2);

        jMenu3.setText("Productos");
        jMenu3.setPreferredSize(new java.awt.Dimension(170, 50));

        productos.setText("Gestionar");
        jMenu3.add(productos);

        jMenuBar1.add(jMenu3);

        jMenu4.setText("Cliente");
        jMenu4.setPreferredSize(new java.awt.Dimension(170, 50));

        clientes.setText("Agregar clientes");
        jMenu4.add(clientes);

        pedidos.setText("Gestionar pedidos");
        jMenu4.add(pedidos);

        jMenuBar1.add(jMenu4);

        jMenu6.setText("Materia P. y herramientas");
        jMenu6.setPreferredSize(new java.awt.Dimension(170, 50));

        matprim.setText("Materia Prima");
        jMenu6.add(matprim);

        herra.setText("Herramientas");
        jMenu6.add(herra);

        proveedor.setText("Proveedor");
        proveedor.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                proveedorActionPerformed(evt);
            }
        });
        jMenu6.add(proveedor);

        pedmat.setText("Pedidos");
        jMenu6.add(pedmat);

        jMenuBar1.add(jMenu6);

        jMenu7.setText("Usos");
        jMenu7.setPreferredSize(new java.awt.Dimension(170, 50));

        hermat.setText("Herr-Mat. P");
        jMenu7.add(hermat);

        matprod.setText("Mat. P-Prod.");
        jMenu7.add(matprod);

        jMenuBar1.add(jMenu7);

        salir.setIcon(new javax.swing.ImageIcon(getClass().getResource("/img/cerrar-sesion.png"))); // NOI18N
        salir.setText("Cerrar sesion");
        salir.setPreferredSize(new java.awt.Dimension(170, 50));
        jMenuBar1.add(salir);

        setJMenuBar(jMenuBar1);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void proveedorActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_proveedorActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_proveedorActionPerformed

    private void gpersonasMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_gpersonasMouseClicked
        // TODO add your handling code here:
    }//GEN-LAST:event_gpersonasMouseClicked

    public static void main(String args[]) {

        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new menuvista().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    public javax.swing.JMenuItem clientes;
    public javax.swing.JMenuItem direccion;
    public javax.swing.JMenuItem empleados;
    public javax.swing.JMenuItem gpersonas;
    public javax.swing.JMenuItem hermat;
    public javax.swing.JMenuItem herra;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JMenu jMenu1;
    private javax.swing.JMenu jMenu2;
    private javax.swing.JMenu jMenu3;
    private javax.swing.JMenu jMenu4;
    private javax.swing.JMenu jMenu6;
    private javax.swing.JMenu jMenu7;
    private javax.swing.JMenuBar jMenuBar1;
    private javax.swing.JMenuItem jMenuItem1;
    private javax.swing.JMenuItem jMenuItem10;
    private javax.swing.JMenuItem jMenuItem2;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JLabel labelreloj;
    public javax.swing.JMenuItem matprim;
    public javax.swing.JMenuItem matprod;
    public javax.swing.JMenuItem pedidos;
    public javax.swing.JMenuItem pedmat;
    public javax.swing.JMenuItem productos;
    public javax.swing.JMenuItem proveedor;
    public javax.swing.JMenu salir;
    public javax.swing.JLabel usu;
    public javax.swing.JMenuItem usuarios;
    // End of variables declaration//GEN-END:variables

    public JMenuItem getGpersonas() {
        return gpersonas;
    }

    public JMenuItem getClientes() {
        return clientes;
    }

    public JMenuItem getDireccion() {
        return direccion;
    }

    public JMenuItem getEmpleados() {
        return empleados;
    }

    public JMenuItem getHermat() {
        return hermat;
    }

    public JMenuItem getHerra() {
        return herra;
    }

    public JMenuItem getMatprim() {
        return matprim;
    }

    public JMenuItem getMatprod() {
        return matprod;
    }

    public JMenuItem getPedidos() {
        return pedidos;
    }

    public JMenuItem getPedmat() {
        return pedmat;
    }

    public JMenuItem getProductos() {
        return productos;
    }

    public JMenuItem getProveedor() {
        return proveedor;
    }

    public JMenuItem getUsuarios() {
        return usuarios;
    }

    public JMenu getSalir() {
        return salir;
    }

}
