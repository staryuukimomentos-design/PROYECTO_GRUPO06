package vista;
import DAO.EmpleadoDAO;
import personas.Vendedor;
import accesos.AccesoMenu;
import accesos.Autenticacion;
import java.awt.Color;
import java.awt.Font;
import javax.swing.BorderFactory;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import personas.Administrador;
import personas.Empleado;
import javax.swing.JPasswordField;
import javax.swing.JTextField;

public class Login_ extends javax.swing.JFrame {

        jBienvenidoAdmin adminPanel = new jBienvenidoAdmin();
    jBienvenidoVendedor vendedorPanel = new jBienvenidoVendedor();
    JPanel errorPanel = new JPanel();
    EmpleadoDAO dao_empleado = new EmpleadoDAO();
    private static final Autenticacion autenticacion = new Autenticacion();

    // Admin único
    private static final Administrador admin = new Administrador("David", "A00001", "admin123", "001", "ADMIN");
    private static final Administrador vendedor = new Administrador("David", "V00001", "123", "002", "VENDEDOR");

    private int intentosFallidos = 0;
    static {
        autenticacion.agregarEmpleado(admin);
        autenticacion.agregarEmpleado(vendedor);
    }
public Login_() {
        initComponents();
        this.setLocationRelativeTo(null);
        }
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jTabbedPane2 = new javax.swing.JTabbedPane();
        jiniciosesionpanel = new javax.swing.JPanel();
        jpanelLogin = new javax.swing.JPanel();
        jLabel2 = new javax.swing.JLabel();
        jUsuarioIngresado = new javax.swing.JTextField();
        jContraseñaIngresada = new javax.swing.JPasswordField();
        jbotonInicioSesion = new javax.swing.JButton();
        jLabel1 = new javax.swing.JLabel();
        jregistrovendedor = new javax.swing.JPanel();
        jLabel3 = new javax.swing.JLabel();
        jNewnombre = new javax.swing.JTextField();
        jNewUser = new javax.swing.JTextField();
        jregsistrovendedorboton = new javax.swing.JButton();
        jnewContraseña = new javax.swing.JPasswordField();
        jLabel5 = new javax.swing.JLabel();
        jPanel2 = new javax.swing.JPanel();
        jPanel3 = new javax.swing.JPanel();
        Fondo_Login = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jTabbedPane2.setBackground(new java.awt.Color(67, 111, 171));
        jTabbedPane2.setForeground(new java.awt.Color(255, 255, 255));
        jTabbedPane2.setFont(new java.awt.Font("Segoe UI Semibold", 1, 15)); // NOI18N

        jiniciosesionpanel.setOpaque(false);
        jiniciosesionpanel.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jpanelLogin.setBackground(new java.awt.Color(255, 255, 255));
        jpanelLogin.setOpaque(false);
        jpanelLogin.setPreferredSize(new java.awt.Dimension(470, 480));
        jpanelLogin.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel2.setFont(new java.awt.Font("Segoe UI Emoji", 1, 26)); // NOI18N
        jLabel2.setForeground(new java.awt.Color(255, 255, 255));
        jLabel2.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel2.setText("BIENVENIDO");
        jpanelLogin.add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(140, 150, 180, 37));

        jUsuarioIngresado.setFont(new java.awt.Font("Myanmar Text", 0, 14)); // NOI18N
        jUsuarioIngresado.setForeground(new java.awt.Color(0, 51, 102));
        jUsuarioIngresado.setBorder(javax.swing.BorderFactory.createTitledBorder(null, "Usuario", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("sansserif", 0, 14), new java.awt.Color(0, 102, 153))); // NOI18N
        jUsuarioIngresado.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jUsuarioIngresadoActionPerformed(evt);
            }
        });
        jpanelLogin.add(jUsuarioIngresado, new org.netbeans.lib.awtextra.AbsoluteConstraints(130, 250, 219, 62));

        jContraseñaIngresada.setFont(new java.awt.Font("Myanmar Text", 0, 14)); // NOI18N
        jContraseñaIngresada.setBorder(javax.swing.BorderFactory.createTitledBorder(null, "Contraseña", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("sansserif", 0, 14), new java.awt.Color(0, 102, 153))); // NOI18N
        jpanelLogin.add(jContraseñaIngresada, new org.netbeans.lib.awtextra.AbsoluteConstraints(130, 330, 219, 62));

        jbotonInicioSesion.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        jbotonInicioSesion.setForeground(new java.awt.Color(0, 102, 204));
        jbotonInicioSesion.setText("Iniciar Sesion");
        jbotonInicioSesion.setToolTipText("");
        jbotonInicioSesion.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(0, 102, 204), 1, true));
        jbotonInicioSesion.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        jbotonInicioSesion.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        jbotonInicioSesion.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jbotonInicioSesionActionPerformed(evt);
            }
        });
        jpanelLogin.add(jbotonInicioSesion, new org.netbeans.lib.awtextra.AbsoluteConstraints(170, 420, 131, 31));

        jLabel1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagenes/fondoPanelLogin.png"))); // NOI18N
        jpanelLogin.add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, -10, 480, 510));

        jiniciosesionpanel.add(jpanelLogin, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, -30, 470, 500));

        jTabbedPane2.addTab("Iniciar Sesion", jiniciosesionpanel);

        jregistrovendedor.setBackground(new java.awt.Color(255, 255, 255));
        jregistrovendedor.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel3.setFont(new java.awt.Font("Segoe UI Light", 1, 26)); // NOI18N
        jLabel3.setForeground(new java.awt.Color(0, 102, 204));
        jLabel3.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel3.setText("Registro");
        jregistrovendedor.add(jLabel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(140, 80, 176, 37));

        jNewnombre.setFont(new java.awt.Font("Myanmar Text", 0, 14)); // NOI18N
        jNewnombre.setForeground(new java.awt.Color(0, 51, 102));
        jNewnombre.setBorder(javax.swing.BorderFactory.createTitledBorder(null, "Nombre", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("sansserif", 0, 14), new java.awt.Color(0, 102, 153))); // NOI18N
        jNewnombre.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jNewnombreActionPerformed(evt);
            }
        });
        jregistrovendedor.add(jNewnombre, new org.netbeans.lib.awtextra.AbsoluteConstraints(120, 140, 209, -1));

        jNewUser.setFont(new java.awt.Font("Myanmar Text", 0, 14)); // NOI18N
        jNewUser.setForeground(new java.awt.Color(0, 51, 102));
        jNewUser.setBorder(javax.swing.BorderFactory.createTitledBorder(null, "Usuario", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("sansserif", 0, 14), new java.awt.Color(0, 102, 153))); // NOI18N
        jNewUser.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jNewUserActionPerformed(evt);
            }
        });
        jregistrovendedor.add(jNewUser, new org.netbeans.lib.awtextra.AbsoluteConstraints(120, 210, 209, -1));

        jregsistrovendedorboton.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        jregsistrovendedorboton.setForeground(new java.awt.Color(0, 102, 204));
        jregsistrovendedorboton.setText("Registrar Vendedor");
        jregsistrovendedorboton.setToolTipText("");
        jregsistrovendedorboton.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(0, 102, 204), 1, true));
        jregsistrovendedorboton.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        jregsistrovendedorboton.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        jregsistrovendedorboton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jregsistrovendedorbotonActionPerformed(evt);
            }
        });
        jregistrovendedor.add(jregsistrovendedorboton, new org.netbeans.lib.awtextra.AbsoluteConstraints(140, 390, 166, 31));

        jnewContraseña.setFont(new java.awt.Font("Myanmar Text", 0, 14)); // NOI18N
        jnewContraseña.setBorder(javax.swing.BorderFactory.createTitledBorder(null, "Contraseña", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("sansserif", 0, 14), new java.awt.Color(0, 102, 153))); // NOI18N
        jregistrovendedor.add(jnewContraseña, new org.netbeans.lib.awtextra.AbsoluteConstraints(120, 290, 209, -1));

        jLabel5.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagenes/fondo_RegistroPanel.png"))); // NOI18N
        jregistrovendedor.add(jLabel5, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, -30, 470, 500));

        jTabbedPane2.addTab("Registrar Vendedor", jregistrovendedor);

        jPanel2.setBackground(new java.awt.Color(255, 255, 255));
        jPanel2.setBorder(javax.swing.BorderFactory.createEtchedBorder(new java.awt.Color(153, 153, 255), new java.awt.Color(153, 204, 255)));

        jPanel3.setBackground(new java.awt.Color(255, 255, 255));
        jPanel3.setBorder(javax.swing.BorderFactory.createEtchedBorder(new java.awt.Color(153, 153, 255), new java.awt.Color(153, 204, 255)));

        Fondo_Login.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagenes/fondoLOGIN.png"))); // NOI18N
        Fondo_Login.setToolTipText("");
        Fondo_Login.setMinimumSize(new java.awt.Dimension(1008, 567));

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 1010, Short.MAX_VALUE)
            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(layout.createSequentialGroup()
                    .addGap(0, 0, Short.MAX_VALUE)
                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addGroup(layout.createSequentialGroup()
                            .addGap(490, 490, 490)
                            .addComponent(jPanel3, javax.swing.GroupLayout.PREFERRED_SIZE, 10, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGap(0, 0, 0)
                            .addComponent(jTabbedPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 470, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGap(0, 0, 0)
                            .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, 10, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addComponent(Fondo_Login, javax.swing.GroupLayout.PREFERRED_SIZE, 1010, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGap(0, 0, Short.MAX_VALUE)))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 570, Short.MAX_VALUE)
            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(layout.createSequentialGroup()
                    .addGap(0, 0, Short.MAX_VALUE)
                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addGroup(layout.createSequentialGroup()
                            .addGap(70, 70, 70)
                            .addComponent(jPanel3, javax.swing.GroupLayout.PREFERRED_SIZE, 460, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGroup(layout.createSequentialGroup()
                            .addGap(30, 30, 30)
                            .addComponent(jTabbedPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 500, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGroup(layout.createSequentialGroup()
                            .addGap(70, 70, 70)
                            .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, 460, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addComponent(Fondo_Login, javax.swing.GroupLayout.PREFERRED_SIZE, 570, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGap(0, 0, Short.MAX_VALUE)))
        );

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void jUsuarioIngresadoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jUsuarioIngresadoActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jUsuarioIngresadoActionPerformed

    private void jbotonInicioSesionActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jbotonInicioSesionActionPerformed
//Iniciar Sesión

    //Obtener datos ingresados
    String usuario = jUsuarioIngresado.getText();
    String contraseña = jContraseñaIngresada.getText();

    //variables de identificacion
    boolean validacion = false;
    String cargo = " ";

    //instancia acceso_menu y empleado
    AccesoMenu menu = new AccesoMenu();
    Empleado empleadoAutenticado = autenticacion.validarCredenciales(usuario, contraseña);

    //Validar datos ingresados
    if (empleadoAutenticado != null) {

        intentosFallidos = 0;


        if (empleadoAutenticado.getTipoEmpleado().equals("ADMIN")) {
            JOptionPane.showMessageDialog(null, adminPanel, "Welcome", JOptionPane.PLAIN_MESSAGE);
            menu.setMenu(1, empleadoAutenticado);
            validacion = true;
        } else if (empleadoAutenticado.getTipoEmpleado().equals("VENDEDOR")) {
            //mensaje de bienvenida
            JOptionPane.showMessageDialog(null, vendedorPanel, "Welcome", JOptionPane.PLAIN_MESSAGE);
            menu.setMenu(2, empleadoAutenticado);
            validacion = true;
        }

    } else {

        intentosFallidos++; // Incrementar el contador de fallos
        int intentosRestantes = 3 - intentosFallidos;

        if (intentosFallidos >= 3) {

            JOptionPane.showMessageDialog(null, 
                "Ha superado el número de intentos permitidos.\nEl programa se cerrará.", 
                "Error de Acceso", 
                JOptionPane.ERROR_MESSAGE);
            System.exit(0); // Cierra la aplicación
        } else {
            JOptionPane.showMessageDialog(null, 
                "Usuario o contraseña incorrectos.\nIntentos restantes: " + intentosRestantes, 
                "Error", 
                JOptionPane.WARNING_MESSAGE);
        }
    }

    if (validacion) {
        //cerrar login
        this.setVisible(false);


        menu.AccederMenu();
    }
    }//GEN-LAST:event_jbotonInicioSesionActionPerformed

    private void jNewnombreActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jNewnombreActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jNewnombreActionPerformed

    private void jNewUserActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jNewUserActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jNewUserActionPerformed

    private void jregsistrovendedorbotonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jregsistrovendedorbotonActionPerformed
        String usuario = jNewUser.getText();
        String nombre = jNewnombre.getText();
        String contraseña = jnewContraseña.getText();


        if (usuario.isEmpty() || nombre.isEmpty() || contraseña.isEmpty()) {
        JOptionPane.showMessageDialog(this, "Por favor completa todos los campos.");
        return;
        }

        String nuevoId = "V00" + (autenticacion.getEmpleados().size() + 1);


        Vendedor nuevov = new Vendedor(nombre, usuario, contraseña, nuevoId, "VENDEDOR", 0);

        if (dao_empleado.crear(nuevov)) {
            autenticacion.agregarEmpleado(nuevov);
            JOptionPane.showMessageDialog(this, "Vendedor " + nombre + " registrado con éxito.");
            
            jNewUser.setText("");
            jNewnombre.setText("");
            jnewContraseña.setText("");
            
        } else {
            JOptionPane.showMessageDialog(this, "Error al guardar el vendedor en la Base de Datos.\nEl usuario podría ya existir.", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }//GEN-LAST:event_jregsistrovendedorbotonActionPerformed
public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ClassNotFoundException ex) {
            java.util.logging.Logger.getLogger(Login_.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(Login_.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(Login_.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(Login_.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new Login_().setVisible(true);
            }
        });
    }
private void pintarImagen(javax.swing.JLabel lbl, String ruta) {
    javax.swing.ImageIcon imagen = new javax.swing.ImageIcon(getClass().getResource(ruta));
    
    java.awt.Image icono = imagen.getImage();
    
    java.awt.Image imagenEscalada = icono.getScaledInstance(
            lbl.getWidth(), 
            lbl.getHeight(), 
            java.awt.Image.SCALE_SMOOTH
    );
    
    lbl.setIcon(new javax.swing.ImageIcon(imagenEscalada));
}
    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel Fondo_Login;
    private javax.swing.JPasswordField jContraseñaIngresada;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JTextField jNewUser;
    private javax.swing.JTextField jNewnombre;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JTabbedPane jTabbedPane2;
    private javax.swing.JTextField jUsuarioIngresado;
    private javax.swing.JButton jbotonInicioSesion;
    private javax.swing.JPanel jiniciosesionpanel;
    private javax.swing.JPasswordField jnewContraseña;
    private javax.swing.JPanel jpanelLogin;
    private javax.swing.JPanel jregistrovendedor;
    private javax.swing.JButton jregsistrovendedorboton;
    // End of variables declaration//GEN-END:variables
}
