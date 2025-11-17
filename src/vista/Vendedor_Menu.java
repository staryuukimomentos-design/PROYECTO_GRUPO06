package vista;
import vista.CarritoForm;
import accesos.AccesoMenu;
import java.awt.Color;
import java.awt.HeadlessException;
import javax.swing.UIManager;
import personas.Vendedor;
import tienda.Operaciones;

public class Vendedor_Menu extends javax.swing.JFrame {
    jMostrarDatos datos = new jMostrarDatos();
    final Color defaultBackground = UIManager.getColor("Button.background");
    private Vendedor vendedor;

public Vendedor_Menu() throws HeadlessException {
        initComponents();
        
        PanelReloj reloj = new PanelReloj();

        this.getContentPane().add(reloj, new org.netbeans.lib.awtextra.AbsoluteConstraints(760, 10, 230, 70));
        
        this.getContentPane().setComponentZOrder(reloj, 0);
    }
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jButton1 = new javax.swing.JButton();
        jOPCION1 = new javax.swing.JButton();
        Titulo = new javax.swing.JLabel();
        jCatalogo = new javax.swing.JButton();
        CerrarSesion = new javax.swing.JButton();
        Jpedido = new javax.swing.JButton();
        jButton2 = new javax.swing.JButton();
        jNombre = new javax.swing.JLabel();
        jLabel1 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setMaximumSize(new java.awt.Dimension(1000, 1000));
        setMinimumSize(new java.awt.Dimension(830, 467));
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jButton1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagenes/cierresesionboton.png"))); // NOI18N
        jButton1.setBorderPainted(false);
        jButton1.setContentAreaFilled(false);
        jButton1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton1ActionPerformed(evt);
            }
        });
        getContentPane().add(jButton1, new org.netbeans.lib.awtextra.AbsoluteConstraints(866, 440, 80, 90));

        jOPCION1.setFont(new java.awt.Font("Comic Sans MS", 1, 24)); // NOI18N
        jOPCION1.setForeground(new java.awt.Color(255, 255, 255));
        jOPCION1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagenes/vcasilla (1).png"))); // NOI18N
        jOPCION1.setText("Mostrar inventario");
        jOPCION1.setBorderPainted(false);
        jOPCION1.setContentAreaFilled(false);
        jOPCION1.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        jOPCION1.setFocusPainted(false);
        jOPCION1.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        jOPCION1.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                jOPCION1MouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                jOPCION1MouseExited(evt);
            }
            public void mouseReleased(java.awt.event.MouseEvent evt) {
                jOPCION1MouseReleased(evt);
            }
        });
        jOPCION1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jOPCION1ActionPerformed(evt);
            }
        });
        getContentPane().add(jOPCION1, new org.netbeans.lib.awtextra.AbsoluteConstraints(190, 180, 630, 100));

        Titulo.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        Titulo.setForeground(new java.awt.Color(19, 52, 119));
        Titulo.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        Titulo.setText("SISTEMA DE VENTAS");
        getContentPane().add(Titulo, new org.netbeans.lib.awtextra.AbsoluteConstraints(370, 130, -1, -1));

        jCatalogo.setFont(new java.awt.Font("Comic Sans MS", 1, 24)); // NOI18N
        jCatalogo.setForeground(new java.awt.Color(255, 255, 255));
        jCatalogo.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagenes/vcasilla (1).png"))); // NOI18N
        jCatalogo.setText("Catálogo [vista web clientes]");
        jCatalogo.setBorderPainted(false);
        jCatalogo.setContentAreaFilled(false);
        jCatalogo.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        jCatalogo.setFocusPainted(false);
        jCatalogo.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        jCatalogo.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                jCatalogoMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                jCatalogoMouseExited(evt);
            }
            public void mouseReleased(java.awt.event.MouseEvent evt) {
                jCatalogoMouseReleased(evt);
            }
        });
        jCatalogo.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jCatalogoActionPerformed(evt);
            }
        });
        getContentPane().add(jCatalogo, new org.netbeans.lib.awtextra.AbsoluteConstraints(190, 380, 620, 100));

        CerrarSesion.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        CerrarSesion.setForeground(new java.awt.Color(0, 51, 153));
        CerrarSesion.setText("Cerrar sesión");
        CerrarSesion.setToolTipText("");
        CerrarSesion.setBorder(new javax.swing.border.SoftBevelBorder(javax.swing.border.BevelBorder.RAISED, new java.awt.Color(0, 204, 204), new java.awt.Color(0, 102, 153), new java.awt.Color(51, 102, 255), new java.awt.Color(0, 102, 255)));
        CerrarSesion.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        CerrarSesion.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        CerrarSesion.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                CerrarSesionActionPerformed(evt);
            }
        });
        getContentPane().add(CerrarSesion, new org.netbeans.lib.awtextra.AbsoluteConstraints(740, 490, 120, 30));

        Jpedido.setFont(new java.awt.Font("Comic Sans MS", 1, 24)); // NOI18N
        Jpedido.setForeground(new java.awt.Color(255, 255, 255));
        Jpedido.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagenes/vcasilla (1).png"))); // NOI18N
        Jpedido.setText("Realiza Pedido | Emitir Boleta");
        Jpedido.setBorderPainted(false);
        Jpedido.setContentAreaFilled(false);
        Jpedido.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        Jpedido.setFocusPainted(false);
        Jpedido.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        Jpedido.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                JpedidoMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                JpedidoMouseExited(evt);
            }
            public void mouseReleased(java.awt.event.MouseEvent evt) {
                JpedidoMouseReleased(evt);
            }
        });
        Jpedido.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                JpedidoActionPerformed(evt);
            }
        });
        getContentPane().add(Jpedido, new org.netbeans.lib.awtextra.AbsoluteConstraints(190, 280, 620, 100));

        jButton2.setBackground(new java.awt.Color(61, 108, 181));
        jButton2.setFont(new java.awt.Font("sansserif", 1, 14)); // NOI18N
        jButton2.setForeground(new java.awt.Color(255, 255, 255));
        jButton2.setText("D");
        jButton2.setBorder(javax.swing.BorderFactory.createEtchedBorder(new java.awt.Color(0, 51, 102), new java.awt.Color(204, 204, 255)));
        jButton2.setIconTextGap(8);
        jButton2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton2ActionPerformed(evt);
            }
        });
        getContentPane().add(jButton2, new org.netbeans.lib.awtextra.AbsoluteConstraints(910, 50, 30, 30));

        jNombre.setFont(new java.awt.Font("Arial", 0, 16)); // NOI18N
        jNombre.setText("Hola,");
        getContentPane().add(jNombre, new org.netbeans.lib.awtextra.AbsoluteConstraints(700, 50, 180, 30));

        jLabel1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagenes/fondoMenuVendedor.png"))); // NOI18N
        jLabel1.setPreferredSize(new java.awt.Dimension(0, 0));
        getContentPane().add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 1010, 570));

        setSize(new java.awt.Dimension(1024, 575));
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void CerrarSesionActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_CerrarSesionActionPerformed
        // Al presionar cerrar sesión volver al login
        AccesoMenu m = new AccesoMenu();
        m.setMenu(0, vendedor);
        this.setVisible(false);
//        login.Login_interfaz();
    }//GEN-LAST:event_CerrarSesionActionPerformed

    private void jOPCION1MouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jOPCION1MouseEntered
        jOPCION1.setBackground(new Color(Color.HSBtoRGB(0.58f, 0.45f, 0.95f)));
    }//GEN-LAST:event_jOPCION1MouseEntered

    private void jOPCION1MouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jOPCION1MouseExited
        jOPCION1.setBackground(defaultBackground);
    }//GEN-LAST:event_jOPCION1MouseExited

    private void jOPCION1MouseReleased(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jOPCION1MouseReleased

    }//GEN-LAST:event_jOPCION1MouseReleased

    private void jOPCION1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jOPCION1ActionPerformed
        //Click en opcion 1 - MOSTRAR INVENTARIO
                 Operaciones.llamaInv();

    }//GEN-LAST:event_jOPCION1ActionPerformed

    private void JpedidoMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_JpedidoMouseEntered
        // TODO add your handling code here:
    }//GEN-LAST:event_JpedidoMouseEntered

    private void JpedidoMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_JpedidoMouseExited
        // TODO add your handling code here:
    }//GEN-LAST:event_JpedidoMouseExited

    private void JpedidoMouseReleased(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_JpedidoMouseReleased
        // TODO add your handling code here:
    }//GEN-LAST:event_JpedidoMouseReleased

    private void JpedidoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_JpedidoActionPerformed
    CarritoForm ventanaCarrito = new CarritoForm();
    ventanaCarrito.setVisible(true);

    this.dispose(); 
    }//GEN-LAST:event_JpedidoActionPerformed

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed
        //Al presionar cerrar sesión se debe regresar al login
        AccesoMenu menu = new AccesoMenu();
        //menu.setMenu(NORMAL, admin);
        this.setVisible(false);
//        login.Login_interfaz();
    }//GEN-LAST:event_jButton1ActionPerformed

    private void jButton2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton2ActionPerformed
        //mOStrar Datos
        //JOptionPane.showMessageDialog(null, datos, "Datos", JOptionPane.PLAIN_MESSAGE);
    }//GEN-LAST:event_jButton2ActionPerformed

    private void jCatalogoMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jCatalogoMouseEntered
        // TODO add your handling code here:
    }//GEN-LAST:event_jCatalogoMouseEntered

    private void jCatalogoMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jCatalogoMouseExited
        // TODO add your handling code here:
    }//GEN-LAST:event_jCatalogoMouseExited

    private void jCatalogoMouseReleased(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jCatalogoMouseReleased
        // TODO add your handling code here:
    }//GEN-LAST:event_jCatalogoMouseReleased

    private void jCatalogoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jCatalogoActionPerformed
        InventarioProducto i = new InventarioProducto();
        i.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_jCatalogoActionPerformed

    /**metodo para abrir esta ventana**/
    public static void AbrirMenuVendedor1() {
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
            java.util.logging.Logger.getLogger(Vendedor_Menu.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(Vendedor_Menu.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(Vendedor_Menu.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(Vendedor_Menu.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            @Override
            public void run() {
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton CerrarSesion;
    private javax.swing.JButton Jpedido;
    private javax.swing.JLabel Titulo;
    private javax.swing.JButton jButton1;
    private javax.swing.JButton jButton2;
    private javax.swing.JButton jCatalogo;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jNombre;
    private javax.swing.JButton jOPCION1;
    // End of variables declaration//GEN-END:variables
}
