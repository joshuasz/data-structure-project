
package Tienda;

import ProyectoFinal.Cliente;
import ProyectoFinal.ListaClientes;
import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import Tienda.Shop;
import ProyectoFinal.*;
import java.awt.Point;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import javax.swing.JTable;
import ProyectoFinal.ListaFactura;


public class AgregarCliente extends javax.swing.JFrame {
    DefaultTableModel tablaC;
    
    ListaClientes lc = new ListaClientes();
    Main s = new Main();
    
    public AgregarCliente() {
        initComponents();
        tablaC = new DefaultTableModel();
        tablaC.addColumn("Nombre");
        tablaC.addColumn("Apellido");
        tablaC.addColumn("Cedula");
        tablaC.addColumn("Telefono");
        tablaC.addColumn("Direccion");
        this.tablaCliente.setModel(tablaC);
        tablaCliente.addMouseListener(new MouseAdapter(){
            public void mousePressed(MouseEvent Mouse_event){
                JTable table = (JTable) Mouse_event.getSource();
                Point point = Mouse_event.getPoint();
                int row = table.rowAtPoint(point);
                if (Mouse_event.getClickCount() == 1) {
                    escribir_cedula.setText(tablaCliente.getValueAt(tablaCliente.getSelectedRow(), 2).toString());
                    escribir_Nombre.setText(tablaCliente.getValueAt(tablaCliente.getSelectedRow(), 0).toString());
                }

            }
        });
    }

    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        agregar_cliente = new javax.swing.JButton();
        vovler = new javax.swing.JButton();
        Nombre = new javax.swing.JLabel();
        Apellido = new javax.swing.JLabel();
        Cedula = new javax.swing.JLabel();
        telefono = new javax.swing.JLabel();
        Direccion = new javax.swing.JLabel();
        escribir_Nombre = new javax.swing.JTextField();
        escribir_Apellido = new javax.swing.JTextField();
        escribir_cedula = new javax.swing.JTextField();
        escribir_telefono = new javax.swing.JTextField();
        escribir_Direccion = new javax.swing.JTextField();
        eliminarCliente = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        tablaCliente = new javax.swing.JTable();
        jLabel2 = new javax.swing.JLabel();
        pasarDatos = new javax.swing.JButton();
        Factura = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        agregar_cliente.setText("Agregar Cliente");
        agregar_cliente.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                agregar_clienteActionPerformed(evt);
            }
        });

        vovler.setText("Volver");
        vovler.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                vovlerActionPerformed(evt);
            }
        });

        Nombre.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        Nombre.setText("Nombre: ");

        Apellido.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        Apellido.setText("Apellido: ");

        Cedula.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        Cedula.setText("Cedula: ");

        telefono.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        telefono.setText("Telefono: ");

        Direccion.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        Direccion.setText("Direccion:");

        escribir_Nombre.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                escribir_NombreActionPerformed(evt);
            }
        });

        eliminarCliente.setText("Eliminar");
        eliminarCliente.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                eliminarClienteActionPerformed(evt);
            }
        });

        tablaCliente.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null}
            },
            new String [] {
                "Nombre", "Apellido", "Cedula", "Telefono", "Direccion"
            }
        ));
        jScrollPane1.setViewportView(tablaCliente);

        jLabel2.setFont(new java.awt.Font("Segoe UI Black", 1, 14)); // NOI18N
        jLabel2.setForeground(new java.awt.Color(51, 51, 255));
        jLabel2.setText("Apartado Clientes");

        pasarDatos.setText("Pasar datos");
        pasarDatos.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                pasarDatosActionPerformed(evt);
            }
        });

        Factura.setText("Factura");
        Factura.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                FacturaActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addContainerGap(22, Short.MAX_VALUE)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 578, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                        .addComponent(agregar_cliente)
                        .addGap(68, 68, 68)
                        .addComponent(vovler, javax.swing.GroupLayout.PREFERRED_SIZE, 82, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(49, 49, 49)
                        .addComponent(eliminarCliente)
                        .addGap(30, 30, 30)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(Factura)
                            .addComponent(pasarDatos))
                        .addGap(36, 36, 36)))
                .addGap(22, 22, 22))
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(86, 86, 86)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(Nombre, javax.swing.GroupLayout.PREFERRED_SIZE, 87, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(Apellido, javax.swing.GroupLayout.PREFERRED_SIZE, 87, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(Cedula, javax.swing.GroupLayout.PREFERRED_SIZE, 68, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(telefono)
                            .addComponent(Direccion))
                        .addGap(86, 86, 86)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(escribir_Nombre)
                            .addComponent(escribir_Apellido)
                            .addComponent(escribir_cedula, javax.swing.GroupLayout.DEFAULT_SIZE, 211, Short.MAX_VALUE)
                            .addComponent(escribir_telefono)
                            .addComponent(escribir_Direccion)))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(250, 250, 250)
                        .addComponent(jLabel2)))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addComponent(jLabel2)
                .addGap(20, 20, 20)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(Nombre, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(8, 8, 8)
                        .addComponent(escribir_Nombre, javax.swing.GroupLayout.PREFERRED_SIZE, 22, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(Apellido, javax.swing.GroupLayout.PREFERRED_SIZE, 31, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(escribir_Apellido, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(Cedula, javax.swing.GroupLayout.PREFERRED_SIZE, 33, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(escribir_cedula, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(escribir_telefono, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(telefono))
                .addGap(27, 27, 27)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(escribir_Direccion, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(Direccion))
                .addGap(7, 7, 7)
                .addComponent(Factura)
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(agregar_cliente)
                    .addComponent(vovler, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(eliminarCliente)
                    .addComponent(pasarDatos))
                .addGap(18, 18, 18)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 254, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void agregar_clienteActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_agregar_clienteActionPerformed
        // TODO add your handling code here:
        lc.inertarCliente(new Cliente(escribir_Nombre.getText(),
                escribir_Apellido.getText(), 
                Double.parseDouble(escribir_cedula.getText()), 
                Double.parseDouble(escribir_telefono.getText()), 
                escribir_Direccion.getText() ));
        String []info = new String[6];
        info[0] = escribir_Nombre.getText();
        info[1] = escribir_Apellido.getText();
        info[2] = escribir_cedula.getText();
        info[3] = escribir_telefono.getText();
        info[4] = escribir_Direccion.getText();
        tablaC.addRow(info);
        escribir_Nombre.setText("");
        escribir_Apellido.setText("");
        escribir_cedula.setText("");
        escribir_telefono.setText("");
        escribir_Direccion.setText("");
        System.out.println(lc.toString());
    }//GEN-LAST:event_agregar_clienteActionPerformed

    private void escribir_NombreActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_escribir_NombreActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_escribir_NombreActionPerformed

    private void eliminarClienteActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_eliminarClienteActionPerformed
        // TODO add your handling code here:
        int fila = tablaCliente.getSelectedRow();
        
        if (fila >= 0){
            tablaC.removeRow(fila);
        } else {
            JOptionPane.showMessageDialog(null,"Seleccione una fila");
        }
    }//GEN-LAST:event_eliminarClienteActionPerformed

    private void vovlerActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_vovlerActionPerformed
        // TODO add your handling code here:
        s.shop.setVisible(true);
        this.setVisible(false);
    }//GEN-LAST:event_vovlerActionPerformed

    private void pasarDatosActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_pasarDatosActionPerformed
        // TODO add your handling code here:
        AgregarFactura.txtCedula.setText(escribir_cedula.getText());
        AgregarFactura.txtCliente.setText(escribir_Nombre.getText());
        
    }//GEN-LAST:event_pasarDatosActionPerformed

    private void FacturaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_FacturaActionPerformed
        // TODO add your handling code here:
        AgregarFactura af = new AgregarFactura();
        af.setVisible(true);
    }//GEN-LAST:event_FacturaActionPerformed

    
    public static void main(String args[]) {
        
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new AgregarCliente().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel Apellido;
    private javax.swing.JLabel Cedula;
    private javax.swing.JLabel Direccion;
    private javax.swing.JButton Factura;
    private javax.swing.JLabel Nombre;
    private javax.swing.JButton agregar_cliente;
    private javax.swing.JButton eliminarCliente;
    private javax.swing.JTextField escribir_Apellido;
    private javax.swing.JTextField escribir_Direccion;
    private javax.swing.JTextField escribir_Nombre;
    private javax.swing.JTextField escribir_cedula;
    private javax.swing.JTextField escribir_telefono;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JButton pasarDatos;
    private javax.swing.JTable tablaCliente;
    private javax.swing.JLabel telefono;
    private javax.swing.JButton vovler;
    // End of variables declaration//GEN-END:variables
}
