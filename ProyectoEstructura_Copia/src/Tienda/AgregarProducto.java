
package Tienda;

import ProyectoFinal.ListaProducto;
import ProyectoFinal.Main;
import ProyectoFinal.Producto;
import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import Tienda.Shop;
import java.awt.Point;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import javax.swing.JTable;

public class AgregarProducto extends javax.swing.JFrame {
    
    DefaultTableModel modelo;
    ListaProducto lp = new ListaProducto();
    Main s = new Main();
    
    public AgregarProducto() {
        initComponents();
        modelo = new DefaultTableModel();
        modelo.addColumn("Modelo");
        modelo.addColumn("ID");
        modelo.addColumn("Talla");
        modelo.addColumn("Precio");
        modelo.addColumn("Canitdad");
        this.Tabla.setModel(modelo);
        Tabla.addMouseListener(new MouseAdapter(){
            public void mousePressed(MouseEvent Mouse_event){
                JTable table = (JTable) Mouse_event.getSource();
                Point point = Mouse_event.getPoint();
                int row = table.rowAtPoint(point);
                if (Mouse_event.getClickCount() == 1) {
                    escribir_modelo.setText(Tabla.getValueAt(Tabla.getSelectedRow(), 0).toString());
                    escribir_id.setText(Tabla.getValueAt(Tabla.getSelectedRow(), 1).toString());
                    escribir_precio.setText(Tabla.getValueAt(Tabla.getSelectedRow(), 3).toString());
                    escribir_cantidad.setText(Tabla.getValueAt(Tabla.getSelectedRow(), 4).toString());
                }

            }
        });
    }

    
    @SuppressWarnings("unchecked")
    
    
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jScrollPane1 = new javax.swing.JScrollPane();
        jTable1 = new javax.swing.JTable();
        text_modelo = new javax.swing.JLabel();
        text_id = new javax.swing.JLabel();
        text_talla = new javax.swing.JLabel();
        text_precio = new javax.swing.JLabel();
        text_cantidad = new javax.swing.JLabel();
        escribir_modelo = new javax.swing.JTextField();
        escribir_id = new javax.swing.JTextField();
        escribir_talla = new javax.swing.JTextField();
        escribir_precio = new javax.swing.JTextField();
        escribir_cantidad = new javax.swing.JTextField();
        agregar = new javax.swing.JButton();
        eliminar = new javax.swing.JButton();
        jScrollPane2 = new javax.swing.JScrollPane();
        Tabla = new javax.swing.JTable();
        volver = new javax.swing.JButton();
        titulo = new javax.swing.JLabel();
        Factura = new javax.swing.JButton();
        pasarDatos = new javax.swing.JButton();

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

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        text_modelo.setText("Modelo Producto:");

        text_id.setText("ID Producto:");

        text_talla.setText("Talla:");

        text_precio.setText("Precio:");

        text_cantidad.setText("Cantidad");

        escribir_modelo.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                escribir_modeloActionPerformed(evt);
            }
        });

        escribir_id.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                escribir_idActionPerformed(evt);
            }
        });

        escribir_talla.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                escribir_tallaActionPerformed(evt);
            }
        });

        escribir_precio.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                escribir_precioActionPerformed(evt);
            }
        });

        escribir_cantidad.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                escribir_cantidadActionPerformed(evt);
            }
        });

        agregar.setText("Agregar");
        agregar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                agregarActionPerformed(evt);
            }
        });

        eliminar.setText("Eliminar");
        eliminar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                eliminarActionPerformed(evt);
            }
        });

        Tabla.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null}
            },
            new String [] {
                "Modelo", "ID", "Talla", "Precio", "Cantidad"
            }
        ));
        jScrollPane2.setViewportView(Tabla);

        volver.setText("Volver");
        volver.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                volverActionPerformed(evt);
            }
        });

        titulo.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        titulo.setForeground(new java.awt.Color(51, 51, 255));
        titulo.setText("Apartado Producto");

        Factura.setText("Factura");
        Factura.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                FacturaActionPerformed(evt);
            }
        });

        pasarDatos.setText("Pasar datos");
        pasarDatos.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                pasarDatosActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(41, 41, 41)
                        .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 624, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(289, 289, 289)
                        .addComponent(titulo)))
                .addContainerGap(81, Short.MAX_VALUE))
            .addGroup(layout.createSequentialGroup()
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                .addComponent(text_modelo)
                                .addComponent(text_id)
                                .addComponent(text_talla)
                                .addComponent(text_precio)
                                .addComponent(text_cantidad))
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(agregar, javax.swing.GroupLayout.PREFERRED_SIZE, 103, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(29, 29, 29)))
                        .addGap(102, 102, 102)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(escribir_modelo)
                            .addComponent(escribir_id)
                            .addComponent(escribir_talla)
                            .addComponent(escribir_precio)
                            .addComponent(escribir_cantidad, javax.swing.GroupLayout.DEFAULT_SIZE, 257, Short.MAX_VALUE))
                        .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(volver, javax.swing.GroupLayout.PREFERRED_SIZE, 88, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(30, 30, 30)
                        .addComponent(eliminar, javax.swing.GroupLayout.PREFERRED_SIZE, 103, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(56, 56, 56)
                        .addComponent(pasarDatos, javax.swing.GroupLayout.PREFERRED_SIZE, 103, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(41, 41, 41)
                        .addComponent(Factura, javax.swing.GroupLayout.PREFERRED_SIZE, 103, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(55, 55, 55))))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(30, 30, 30)
                .addComponent(titulo)
                .addGap(32, 32, 32)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(text_modelo)
                    .addComponent(escribir_modelo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(26, 26, 26)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(text_id)
                    .addComponent(escribir_id, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(24, 24, 24)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(text_talla)
                    .addComponent(escribir_talla, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(22, 22, 22)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(text_precio)
                    .addComponent(escribir_precio, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(29, 29, 29)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(text_cantidad)
                    .addComponent(escribir_cantidad, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(36, 36, 36)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(agregar, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(eliminar, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(volver, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(Factura, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(pasarDatos, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 232, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(15, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void escribir_idActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_escribir_idActionPerformed
        
    }//GEN-LAST:event_escribir_idActionPerformed

    private void agregarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_agregarActionPerformed
        // TODO add your handling code here:
        lp.insertarProducto(new Producto(escribir_modelo.getText(), Double.parseDouble(escribir_id.getText()), escribir_talla.getText(), 
                Double.parseDouble(escribir_precio.getText()), Double.parseDouble(escribir_cantidad.getText())));
        String []info = new String [5];
        info[0] = escribir_modelo.getText();
        info[1] = escribir_id.getText();
        info[2] = escribir_talla.getText();
        info[3] = escribir_precio.getText();
        info[4] = escribir_cantidad.getText();
        modelo.addRow(info);
        escribir_modelo.setText("");
        escribir_id.setText("");
        escribir_talla.setText("");
        escribir_precio.setText("");
        escribir_cantidad.setText("");
        
    }//GEN-LAST:event_agregarActionPerformed

    private void eliminarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_eliminarActionPerformed
        // TODO add your handling code here:
        double row = Tabla.getSelectedRow();
        
        if (row>=0){
            modelo.removeRow((int) row);
        } else{
            JOptionPane.showMessageDialog(null, "Por favor seleccione una fila con informacion");
        }
    }//GEN-LAST:event_eliminarActionPerformed

    private void escribir_tallaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_escribir_tallaActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_escribir_tallaActionPerformed

    private void escribir_modeloActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_escribir_modeloActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_escribir_modeloActionPerformed

    private void escribir_precioActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_escribir_precioActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_escribir_precioActionPerformed

    private void escribir_cantidadActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_escribir_cantidadActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_escribir_cantidadActionPerformed

    private void volverActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_volverActionPerformed
        // TODO add your handling code here:
        s.shop.setVisible(true);
        this.setVisible(false);
    }//GEN-LAST:event_volverActionPerformed

    private void FacturaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_FacturaActionPerformed
        // TODO add your handling code here:
        AgregarFactura af = new AgregarFactura();
        af.setVisible(true);
    }//GEN-LAST:event_FacturaActionPerformed

    private void pasarDatosActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_pasarDatosActionPerformed
        // TODO add your handling code here:
        AgregarFactura.txtIdProducto.setText(escribir_id.getText());
        AgregarFactura.txtProducto.setText(escribir_modelo.getText());
        AgregarFactura.txtPrecio.setText(escribir_precio.getText());
        AgregarFactura.txtCantidad.setText(escribir_cantidad.getText());
    }//GEN-LAST:event_pasarDatosActionPerformed

    
    public static void main(String args[]) {
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new AgregarProducto().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton Factura;
    private javax.swing.JTable Tabla;
    private javax.swing.JButton agregar;
    private javax.swing.JButton eliminar;
    private javax.swing.JTextField escribir_cantidad;
    private javax.swing.JTextField escribir_id;
    private javax.swing.JTextField escribir_modelo;
    private javax.swing.JTextField escribir_precio;
    private javax.swing.JTextField escribir_talla;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JTable jTable1;
    private javax.swing.JButton pasarDatos;
    private javax.swing.JLabel text_cantidad;
    private javax.swing.JLabel text_id;
    private javax.swing.JLabel text_modelo;
    private javax.swing.JLabel text_precio;
    private javax.swing.JLabel text_talla;
    private javax.swing.JLabel titulo;
    private javax.swing.JButton volver;
    // End of variables declaration//GEN-END:variables
}
