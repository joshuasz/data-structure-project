package Tienda;

import ProyectoFinal.Empleado;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
import ProyectoFinal.*;
import java.awt.Point;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import javax.swing.JTable;

public class AgregarEmpleado extends javax.swing.JFrame {
    
    PilaEmpleado pe = new PilaEmpleado();
    DefaultTableModel modelo = new DefaultTableModel();
    Main s = new Main();
    
    public AgregarEmpleado() {
        initComponents();
        modelo.addColumn("ID");
        modelo.addColumn("Nombre");
        modelo.addColumn("Apellido");
        this.Tabla1.setModel(modelo);
        Tabla1.addMouseListener(new MouseAdapter(){
            public void mousePressed(MouseEvent Mouse_event){
                JTable table = (JTable) Mouse_event.getSource();
                Point point = Mouse_event.getPoint();
                int row = table.rowAtPoint(point);
                if (Mouse_event.getClickCount() == 1) {
                    txtID.setText(Tabla1.getValueAt(Tabla1.getSelectedRow(), 0).toString());
                    txtNombre.setText(Tabla1.getValueAt(Tabla1.getSelectedRow(), 1).toString());
                }

            }
        });
        
    }
    
    private void upt() {
        borrarTabla();
        if (pe.Items() > 0) {
            
            for (int i = 0; i < pe.Items(); i++) {
                String fila[] = new String[4];
                fila[0] = pe.getEmpleado(i).getIdEmpleado();
                fila[1] = pe.getEmpleado(i).getNombre();
                fila[2] = pe.getEmpleado(i).getApellido();
                fila[3] = String.valueOf(pe.getEmpleado(i).getIdEmpleado());
                modelo.addRow(fila);
            }
            
            Tabla1.setModel(modelo);
        }
        Ultimo.setText("Vacia: " +pe.esVacia());
        esVacia.setText("Items: " + pe.Items());
        if(pe.Items() == 0){
            Primero.setText("Primero: null");
            Elementos.setText("Ultimo: null");
        } else {
            Primero.setText("Primero: " + pe.Primero().getNombre());
            Elementos.setText("Ultimo: " + pe.Ultimo().getNombre());
        }
    }
    
    public void borrarTabla() {
        DefaultTableModel modelo = (DefaultTableModel) Tabla1.getModel();
        while (modelo.getRowCount() > 0) modelo.removeRow(0); {
            
        }
    }
    
    
    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jScrollPane1 = new javax.swing.JScrollPane();
        jTable1 = new javax.swing.JTable();
        jScrollPane2 = new javax.swing.JScrollPane();
        jTable2 = new javax.swing.JTable();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        titleID = new javax.swing.JLabel();
        titleNombre = new javax.swing.JLabel();
        TitleApellido = new javax.swing.JLabel();
        Push = new javax.swing.JButton();
        Pop = new javax.swing.JButton();
        Vaciar = new javax.swing.JButton();
        txtID = new javax.swing.JTextField();
        txtNombre = new javax.swing.JTextField();
        txtApellido = new javax.swing.JTextField();
        Volver = new javax.swing.JButton();
        Primero = new javax.swing.JLabel();
        Ultimo = new javax.swing.JLabel();
        Elementos = new javax.swing.JLabel();
        esVacia = new javax.swing.JLabel();
        jScrollPane4 = new javax.swing.JScrollPane();
        Tabla1 = new javax.swing.JTable();
        pasarDatos = new javax.swing.JButton();
        Factura = new javax.swing.JButton();
        jLabel4 = new javax.swing.JLabel();

        jTable1.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "Title 1", "Title 2", "Title 3", "Title 4"
            }
        ));
        jScrollPane1.setViewportView(jTable1);

        jTable2.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "Title 1", "Title 2", "Title 3", "Title 4"
            }
        ));
        jScrollPane2.setViewportView(jTable2);

        jLabel2.setFont(new java.awt.Font("Segoe UI Black", 1, 14)); // NOI18N
        jLabel2.setForeground(new java.awt.Color(51, 51, 255));
        jLabel2.setText("Apartado Envios");

        jLabel3.setFont(new java.awt.Font("Segoe UI Black", 1, 14)); // NOI18N
        jLabel3.setForeground(new java.awt.Color(51, 51, 255));
        jLabel3.setText("Apartado Factura");

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        titleID.setText("ID Empleado");

        titleNombre.setText("Nombre");

        TitleApellido.setText("Apellido");

        Push.setText("Push");
        Push.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                PushActionPerformed(evt);
            }
        });

        Pop.setText("Pop");
        Pop.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                PopActionPerformed(evt);
            }
        });

        Vaciar.setText("Vaciar");
        Vaciar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                VaciarActionPerformed(evt);
            }
        });

        Volver.setText("Volver");
        Volver.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                VolverActionPerformed(evt);
            }
        });

        Primero.setText("Primero:");

        Ultimo.setText("Ultimo: ");

        Elementos.setText("Elementos: ");

        esVacia.setText("Esta Vacia:");

        Tabla1.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null},
                {null, null, null},
                {null, null, null},
                {null, null, null}
            },
            new String [] {
                "ID", "Nombre", "Apellido"
            }
        ));
        jScrollPane4.setViewportView(Tabla1);

        pasarDatos.setText("Pasar Datos");
        pasarDatos.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                pasarDatosActionPerformed(evt);
            }
        });

        Factura.setText("Factura");

        jLabel4.setFont(new java.awt.Font("Segoe UI Black", 1, 14)); // NOI18N
        jLabel4.setForeground(new java.awt.Color(51, 51, 255));
        jLabel4.setText("Apartado Empleados");

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(31, 31, 31)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                .addGroup(layout.createSequentialGroup()
                                    .addComponent(titleID)
                                    .addGap(44, 44, 44))
                                .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                                    .addComponent(titleNombre)
                                    .addGap(68, 68, 68)))
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(TitleApellido)
                                .addGap(68, 68, 68)))
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                .addComponent(txtID)
                                .addComponent(txtNombre)
                                .addComponent(txtApellido, javax.swing.GroupLayout.PREFERRED_SIZE, 204, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addComponent(jLabel4))
                        .addGap(32, 32, 32)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(layout.createSequentialGroup()
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                        .addComponent(Push)
                                        .addComponent(Pop, javax.swing.GroupLayout.Alignment.LEADING))
                                    .addComponent(Vaciar)
                                    .addComponent(Volver))
                                .addGap(38, 38, 38)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(esVacia)
                                    .addComponent(Elementos)
                                    .addComponent(Ultimo)
                                    .addComponent(Primero)))
                            .addComponent(pasarDatos)
                            .addComponent(Factura)))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(39, 39, 39)
                        .addComponent(jScrollPane4, javax.swing.GroupLayout.PREFERRED_SIZE, 666, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(42, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(19, 19, 19)
                        .addComponent(jLabel4)
                        .addGap(18, 18, 18)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(titleID)
                            .addComponent(txtID, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(19, 19, 19)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(txtNombre, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(titleNombre))
                        .addGap(10, 10, 10)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(TitleApellido)
                            .addComponent(txtApellido, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(34, 34, 34)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(Push)
                            .addComponent(Ultimo))
                        .addGap(18, 18, 18)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(Pop)
                            .addComponent(Primero))
                        .addGap(18, 18, 18)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(Vaciar)
                            .addComponent(Elementos))
                        .addGap(18, 18, 18)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(Volver)
                            .addComponent(esVacia))))
                .addGap(18, 18, 18)
                .addComponent(pasarDatos)
                .addGap(18, 18, 18)
                .addComponent(Factura)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 27, Short.MAX_VALUE)
                .addComponent(jScrollPane4, javax.swing.GroupLayout.PREFERRED_SIZE, 240, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(16, 16, 16))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void PopActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_PopActionPerformed
        // TODO add your handling code here:
        if(pe.Items() > 0){
            pe.Pop();
            upt();
        } else {
            JOptionPane.showMessageDialog(this, "Campo vacio, por favor digitar uno");
            Primero.setText("Primero: ");
            Elementos.setText("Ultimo: ");
            esVacia.setText("Items: ");
        }
    }//GEN-LAST:event_PopActionPerformed

    private void PushActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_PushActionPerformed
        // TODO add your handling code here:

        if (!txtID.getText().equals("")) {
            
            pe.Push(new Empleado(txtID.getText(), txtNombre.getText(), txtApellido.getText()));
            upt();
        } else {
            JOptionPane.showMessageDialog(this, "Error: campo vacio");
        }

    }//GEN-LAST:event_PushActionPerformed

    private void VolverActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_VolverActionPerformed
        // TODO add your handling code here:
        s.shop.setVisible(true);
        this.setVisible(false);
    }//GEN-LAST:event_VolverActionPerformed

    private void VaciarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_VaciarActionPerformed
        // TODO add your handling code here:
        if(!txtID.getText().equals("")) {
            pe.VaciarPila();
            
            upt();
            Primero.setText("Primero: null");
            Elementos.setText("Ultimo: null");
            esVacia.setText("Items: 0");
        } else {
            JOptionPane.showMessageDialog(this, "Error: No hay que vaciar");
        }
    }//GEN-LAST:event_VaciarActionPerformed

    private void pasarDatosActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_pasarDatosActionPerformed
        // TODO add your handling code here:
        AgregarFactura.txtIdVendedor.setText(txtID.getText());
        AgregarFactura.txtVendedor.setText(txtNombre.getText());
    }//GEN-LAST:event_pasarDatosActionPerformed
    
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
            java.util.logging.Logger.getLogger(AgregarEmpleado.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(AgregarEmpleado.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(AgregarEmpleado.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(AgregarEmpleado.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            @Override
            public void run() {
                new AgregarEmpleado().setVisible(true);
            }
        });
        
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel Elementos;
    private javax.swing.JButton Factura;
    private javax.swing.JButton Pop;
    private javax.swing.JLabel Primero;
    private javax.swing.JButton Push;
    private javax.swing.JTable Tabla1;
    private javax.swing.JLabel TitleApellido;
    private javax.swing.JLabel Ultimo;
    private javax.swing.JButton Vaciar;
    private javax.swing.JButton Volver;
    private javax.swing.JLabel esVacia;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JScrollPane jScrollPane4;
    private javax.swing.JTable jTable1;
    private javax.swing.JTable jTable2;
    private javax.swing.JButton pasarDatos;
    private javax.swing.JLabel titleID;
    private javax.swing.JLabel titleNombre;
    private javax.swing.JTextField txtApellido;
    private javax.swing.JTextField txtID;
    private javax.swing.JTextField txtNombre;
    // End of variables declaration//GEN-END:variables

}
