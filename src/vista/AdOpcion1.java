
package vista;

//CLASE OPCION 1 PARA ADMIN - REGISTRO DE PRODUCTO

//import ClasesOpciones.Operaciones;
import DAO.ProductoDAO;
import javax.swing.JOptionPane;
import tienda.Operaciones;
import tienda.Producto;
//import Principal.Admin_Menu;

public class AdOpcion1 extends javax.swing.JFrame {
   
    
    
    ProductoDAO dao_pro = new ProductoDAO();
    
    public AdOpcion1() {
        initComponents();
        setSize(830, 485);
  
    }


    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        titulo = new javax.swing.JLabel();
        Volver = new javax.swing.JButton();
        txtNombreProducto = new javax.swing.JTextField();
        jLabel1 = new javax.swing.JLabel();
        txtPStockProducto = new javax.swing.JTextField();
        txtIDProducto = new javax.swing.JTextField();
        botonRegistrar = new javax.swing.JButton();
        txtPrecioProducto = new javax.swing.JTextField();
        botonNuevo = new javax.swing.JButton();
        Fondo_opcion1A = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setMaximumSize(new java.awt.Dimension(830, 467));
        setPreferredSize(new java.awt.Dimension(830, 467));
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        titulo.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        titulo.setForeground(new java.awt.Color(0, 51, 102));
        titulo.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        titulo.setText("REGISTRAR NUEVO PRODUCTO");
        titulo.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        titulo.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        getContentPane().add(titulo, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 110, 340, 30));

        Volver.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        Volver.setForeground(new java.awt.Color(0, 51, 153));
        Volver.setText("Regresar al menú");
        Volver.setToolTipText("");
        Volver.setBorder(new javax.swing.border.SoftBevelBorder(javax.swing.border.BevelBorder.RAISED, new java.awt.Color(0, 153, 255), new java.awt.Color(51, 102, 255), new java.awt.Color(0, 51, 153), new java.awt.Color(0, 0, 153)));
        Volver.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        Volver.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        Volver.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                VolverActionPerformed(evt);
            }
        });
        getContentPane().add(Volver, new org.netbeans.lib.awtextra.AbsoluteConstraints(670, 40, 120, 30));

        txtNombreProducto.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        txtNombreProducto.setToolTipText("");
        txtNombreProducto.setBorder(javax.swing.BorderFactory.createTitledBorder(null, "Nombre del producto", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Segoe UI", 2, 14), new java.awt.Color(0, 0, 102))); // NOI18N
        txtNombreProducto.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtNombreProductoActionPerformed(evt);
            }
        });
        getContentPane().add(txtNombreProducto, new org.netbeans.lib.awtextra.AbsoluteConstraints(310, 160, 240, 70));

        jLabel1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagenes/imagen.png"))); // NOI18N
        getContentPane().add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(570, 130, 190, 270));

        txtPStockProducto.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        txtPStockProducto.setToolTipText("");
        txtPStockProducto.setBorder(javax.swing.BorderFactory.createTitledBorder(null, "Stock inicial del producto", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Segoe UI", 2, 14), new java.awt.Color(0, 0, 102))); // NOI18N
        txtPStockProducto.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtPStockProductoActionPerformed(evt);
            }
        });
        getContentPane().add(txtPStockProducto, new org.netbeans.lib.awtextra.AbsoluteConstraints(310, 260, 240, 70));
        txtPStockProducto.getAccessibleContext().setAccessibleName("Stock inicial del producto ");

        txtIDProducto.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        txtIDProducto.setToolTipText("");
        txtIDProducto.setBorder(javax.swing.BorderFactory.createTitledBorder(null, "ID del producto -> Ej. P005", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Segoe UI", 2, 14), new java.awt.Color(0, 0, 102))); // NOI18N
        txtIDProducto.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtIDProductoActionPerformed(evt);
            }
        });
        getContentPane().add(txtIDProducto, new org.netbeans.lib.awtextra.AbsoluteConstraints(60, 160, 220, 70));

        botonRegistrar.setBackground(new java.awt.Color(204, 204, 255));
        botonRegistrar.setFont(new java.awt.Font("Arial", 0, 14)); // NOI18N
        botonRegistrar.setForeground(new java.awt.Color(0, 0, 153));
        botonRegistrar.setText("Registrar producto");
        botonRegistrar.setBorder(javax.swing.BorderFactory.createEtchedBorder(new java.awt.Color(51, 0, 153), new java.awt.Color(204, 204, 255)));
        botonRegistrar.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        botonRegistrar.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        botonRegistrar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                botonRegistrarActionPerformed(evt);
            }
        });
        getContentPane().add(botonRegistrar, new org.netbeans.lib.awtextra.AbsoluteConstraints(320, 360, 140, 30));

        txtPrecioProducto.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        txtPrecioProducto.setToolTipText("");
        txtPrecioProducto.setBorder(javax.swing.BorderFactory.createTitledBorder(null, "Precio del producto", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Segoe UI", 2, 14), new java.awt.Color(0, 0, 102))); // NOI18N
        txtPrecioProducto.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtPrecioProductoActionPerformed(evt);
            }
        });
        getContentPane().add(txtPrecioProducto, new org.netbeans.lib.awtextra.AbsoluteConstraints(60, 260, 220, 70));

        botonNuevo.setBackground(new java.awt.Color(153, 204, 255));
        botonNuevo.setFont(new java.awt.Font("Arial", 0, 14)); // NOI18N
        botonNuevo.setForeground(new java.awt.Color(0, 0, 102));
        botonNuevo.setText("Nuevo producto");
        botonNuevo.setBorder(javax.swing.BorderFactory.createEtchedBorder(new java.awt.Color(51, 0, 153), new java.awt.Color(204, 204, 255)));
        botonNuevo.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        botonNuevo.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        botonNuevo.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                botonNuevoActionPerformed(evt);
            }
        });
        getContentPane().add(botonNuevo, new org.netbeans.lib.awtextra.AbsoluteConstraints(140, 360, 130, 30));

        Fondo_opcion1A.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagenes/fondo.png"))); // NOI18N
        getContentPane().add(Fondo_opcion1A, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 830, 470));

        setSize(new java.awt.Dimension(846, 475));
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void txtNombreProductoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtNombreProductoActionPerformed
    }//GEN-LAST:event_txtNombreProductoActionPerformed

    private void txtPStockProductoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtPStockProductoActionPerformed
    }//GEN-LAST:event_txtPStockProductoActionPerformed

    private void txtIDProductoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtIDProductoActionPerformed
    }//GEN-LAST:event_txtIDProductoActionPerformed

    private void txtPrecioProductoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtPrecioProductoActionPerformed
    }//GEN-LAST:event_txtPrecioProductoActionPerformed

    private void VolverActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_VolverActionPerformed
        // Al presionar, se cierra la ventana y debe volver al menu
        this.setVisible(false);
        Admin_Menu.AbrirMenuAdmin();
    }//GEN-LAST:event_VolverActionPerformed

    private void botonNuevoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_botonNuevoActionPerformed
        // Boton Nuevo Producto -> Simplemente borra la informacion puesta
        txtIDProducto.setText("");
        txtNombreProducto.setText("");
        txtPStockProducto.setText("");
        txtPrecioProducto.setText("");
    }//GEN-LAST:event_botonNuevoActionPerformed

    private void botonRegistrarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_botonRegistrarActionPerformed
        // Boton Registrar Producto -> LLamar metodos para registrar + agregar producto al inventario
        
        //Recolectar datos - mostrar error si no se ingresa datos numericos en precio y stock
        try {
            
            String id1 = txtIDProducto.getText().toUpperCase();
            String n1 = txtNombreProducto.getText();
            double p1 = Double.parseDouble(txtPrecioProducto.getText());
            int s1 = Integer.parseInt(txtPStockProducto.getText());
            
//          //registrar + agregar dato
            Producto p = new Producto(id1, n1, p1, s1);
            dao_pro.crear(p);
            JOptionPane.showMessageDialog(null, "Producto agregado con exito!");
            
        } catch (NumberFormatException errorFormato) {
            JOptionPane.showMessageDialog(null,"Error en el ingreso de datos", "Error", JOptionPane.ERROR_MESSAGE);
        
        } catch (Exception error){
            JOptionPane.showMessageDialog(null,"Hubo un error", "Error", JOptionPane.ERROR_MESSAGE);
        } finally {
        
        }
      
        
     
    }//GEN-LAST:event_botonRegistrarActionPerformed

    
    public void OpcionA1() {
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
            java.util.logging.Logger.getLogger(AdOpcion1.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(AdOpcion1.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(AdOpcion1.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(AdOpcion1.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new AdOpcion1().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel Fondo_opcion1A;
    private javax.swing.JButton Volver;
    private javax.swing.JButton botonNuevo;
    private javax.swing.JButton botonRegistrar;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel titulo;
    private javax.swing.JTextField txtIDProducto;
    private javax.swing.JTextField txtNombreProducto;
    private javax.swing.JTextField txtPStockProducto;
    private javax.swing.JTextField txtPrecioProducto;
    // End of variables declaration//GEN-END:variables
}
