/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package com.mycompany.mesa_ayuda;

import Clases.Sesion;
import javax.swing.table.DefaultTableModel;
import Clases.BD_Conexion;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import javax.swing.JOptionPane;

/**
 *
 * @author Eduardo Radillo
 */
public class Historial extends javax.swing.JFrame {
  DefaultTableModel modelo;
  
    /**
     * Creates new form Historial
     */
    public Historial() {
        initComponents();
         MostrarNombreUsuario();
         MostrarTipoUsuario();
         MostrarDepartamento();
         listarTareas();
       
    }

    private void  MostrarNombreUsuario(){
        Jtf_usuario.setText(String.valueOf(Sesion.nombreUsuario));
    }
    private void MostrarTipoUsuario(){
        String sql = "SELECT Nombre FROM roles WHERE ID = ?";
    
    try (Connection con = BD_Conexion.conectar();
         PreparedStatement ps = con.prepareStatement(sql)) {
        
        ps.setInt(1, Sesion.idRol); // Usamos el idRol que ya tienes en tu sesión
        ResultSet rs = ps.executeQuery();
        
        if (rs.next()) {
            String nombreRol = rs.getString("Nombre");
            Jtf_Tipo_usuario.setText(nombreRol); // mostramos el nombre en el JTextField
        } else {
            Jtf_Tipo_usuario.setText("Rol no encontrado");
        }
        
    } catch (Exception e) {
        e.printStackTrace();
        JOptionPane.showMessageDialog(null, "Error al obtener el rol: " + e.getMessage());
    }
    }
    private void MostrarDepartamento(){
          String sql = "SELECT Nombre FROM departamentos WHERE Id_departamento = ?";
    
    try (Connection con = BD_Conexion.conectar();
         PreparedStatement ps = con.prepareStatement(sql)) {
        
        ps.setInt(1, Sesion.idDepartamento); // Usamos el idDepartamento que ya tienes en tu sesión
        ResultSet rs = ps.executeQuery();
        
        if (rs.next()) {
            String nombreDepartamento = rs.getString("Nombre");
            Jtf_departamento.setText(nombreDepartamento); // mostramos el nombre en el JTextField
        } else {
            Jtf_departamento.setText("Departamento no encontrado");
        }
        
    } catch (Exception e) {
        e.printStackTrace();
        JOptionPane.showMessageDialog(null, "Error al obtener el rol: " + e.getMessage());
    }
    }
    
  
    
    public void listarTareas() {
    String sql = "SELECT ID,t.Titulo, t.registrado, " +
                 "d.Nombre AS Departamento, " +
                 "u.Nombre AS Usuario, " +
                 "t.TiempoInvertido, " +
                 "CASE t.ID_status " +
                 "    WHEN 1 THEN 'En proceso' " +
                 "    WHEN 2 THEN 'Pendiente por atender' " +
                 "    WHEN 3 THEN 'Atendida' " +
                 "    ELSE 'Desconocido' END AS Estado, " +
                 "p.Nombre AS Prioridad " +
                 "FROM ticket t " +
                 "JOIN departamentos d ON t.ID_departamento = d.Id_departamento " +
                 "JOIN usuario u ON t.ID_usuario = u.idUsuario " +
                 "JOIN prioridad p ON t.ID_Prioridad = p.ID_prioridad";


    try (Connection con = BD_Conexion.conectar();
         Statement st = con.createStatement();
         ResultSet rs = st.executeQuery(sql)) {

        DefaultTableModel modelo = (DefaultTableModel) Tabla_Datos.getModel();
        modelo.setRowCount(0); // Limpiar tabla

        while (rs.next()) {
            Object[] fila = new Object[8];
            
            fila[0] = rs.getInt("ID");   
            fila[1] = rs.getString("Titulo");          // Título
            fila[2] = rs.getTimestamp("registrado");   // Registro
            fila[3] = rs.getString("Departamento");    // Nombre del departamento
            fila[4] = rs.getString("Usuario");         // Nombre del usuario/encargado
            fila[5] = rs.getString("TiempoInvertido"); // Tiempo
            fila[6] = rs.getString("Estado");          // Nombre del estado
            fila[7] = rs.getString("Prioridad");       // Nombre de la prioridad


            modelo.addRow(fila);
        }
        
        Tabla_Datos.setModel(modelo);
        Tabla_Datos.getColumnModel().getColumn(0).setMinWidth(0);
        Tabla_Datos.getColumnModel().getColumn(0).setMaxWidth(0);
        Tabla_Datos.getColumnModel().getColumn(0).setWidth(0);
        
    } catch (SQLException e) {
        e.printStackTrace();
        JOptionPane.showMessageDialog(null, "Error al listar las tareas: " + e.getMessage());
    }
}
    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jPanel2 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        Tabla_Datos = new javax.swing.JTable();
        Btn_registro = new javax.swing.JButton();
        Btn_seguimiento = new javax.swing.JButton();
        Jtf_Tipo_usuario = new javax.swing.JTextField();
        Jtf_departamento = new javax.swing.JTextField();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        Jtf_usuario = new javax.swing.JTextField();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jPanel1.setBackground(new java.awt.Color(255, 255, 255));
        jPanel1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jPanel2.setBackground(new java.awt.Color(153, 153, 153));

        jLabel1.setFont(new java.awt.Font("Segoe UI", 0, 36)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(255, 255, 255));
        jLabel1.setText("Historial");

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel2Layout.createSequentialGroup()
                .addContainerGap(449, Short.MAX_VALUE)
                .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 141, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(410, 410, 410))
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addContainerGap(22, Short.MAX_VALUE)
                .addComponent(jLabel1)
                .addGap(20, 20, 20))
        );

        jPanel1.add(jPanel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 1000, 90));

        Tabla_Datos.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null}
            },
            new String [] {
                "ID", "Titulo", "Registro", "Departamento", "Encargado", "Tiempo", "Status", "Prioridad"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        jScrollPane1.setViewportView(Tabla_Datos);

        jPanel1.add(jScrollPane1, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 210, 960, 340));

        Btn_registro.setBackground(new java.awt.Color(153, 153, 153));
        Btn_registro.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        Btn_registro.setForeground(new java.awt.Color(255, 255, 255));
        Btn_registro.setText("Registro");
        Btn_registro.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                Btn_registroActionPerformed(evt);
            }
        });
        jPanel1.add(Btn_registro, new org.netbeans.lib.awtextra.AbsoluteConstraints(810, 130, 170, 50));

        Btn_seguimiento.setBackground(new java.awt.Color(153, 153, 153));
        Btn_seguimiento.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        Btn_seguimiento.setForeground(new java.awt.Color(255, 255, 255));
        Btn_seguimiento.setText("Seguimiento");
        Btn_seguimiento.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                Btn_seguimientoActionPerformed(evt);
            }
        });
        jPanel1.add(Btn_seguimiento, new org.netbeans.lib.awtextra.AbsoluteConstraints(620, 130, 170, 50));

        Jtf_Tipo_usuario.setEditable(false);
        Jtf_Tipo_usuario.setBackground(new java.awt.Color(255, 255, 255));
        Jtf_Tipo_usuario.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        Jtf_Tipo_usuario.setForeground(new java.awt.Color(0, 0, 0));
        Jtf_Tipo_usuario.setBorder(null);
        Jtf_Tipo_usuario.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                Jtf_Tipo_usuarioActionPerformed(evt);
            }
        });
        jPanel1.add(Jtf_Tipo_usuario, new org.netbeans.lib.awtextra.AbsoluteConstraints(140, 160, 220, 30));

        Jtf_departamento.setEditable(false);
        Jtf_departamento.setBackground(new java.awt.Color(255, 255, 255));
        Jtf_departamento.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        Jtf_departamento.setForeground(new java.awt.Color(0, 0, 0));
        Jtf_departamento.setBorder(null);
        jPanel1.add(Jtf_departamento, new org.netbeans.lib.awtextra.AbsoluteConstraints(370, 140, 140, 30));

        jLabel2.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel2.setForeground(new java.awt.Color(0, 0, 0));
        jLabel2.setText("Departamento:");
        jPanel1.add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(370, 110, -1, -1));

        jLabel3.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel3.setForeground(new java.awt.Color(0, 0, 0));
        jLabel3.setText("Nombre:");
        jPanel1.add(jLabel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 110, -1, -1));

        jLabel4.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel4.setForeground(new java.awt.Color(0, 0, 0));
        jLabel4.setText("Tipo usuario:");
        jPanel1.add(jLabel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 160, -1, -1));

        Jtf_usuario.setEditable(false);
        Jtf_usuario.setBackground(new java.awt.Color(255, 255, 255));
        Jtf_usuario.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        Jtf_usuario.setForeground(new java.awt.Color(0, 0, 0));
        Jtf_usuario.setBorder(null);
        jPanel1.add(Jtf_usuario, new org.netbeans.lib.awtextra.AbsoluteConstraints(110, 110, 190, 30));

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, 570, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void Btn_registroActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Btn_registroActionPerformed
         Registro_incidencias reg= new Registro_incidencias();
        reg.setLocationRelativeTo(null);
        reg.setVisible(true);
    }//GEN-LAST:event_Btn_registroActionPerformed

    private void Jtf_Tipo_usuarioActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Jtf_Tipo_usuarioActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_Jtf_Tipo_usuarioActionPerformed

    private void Btn_seguimientoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Btn_seguimientoActionPerformed
    int selectedRow = Tabla_Datos.getSelectedRow();  
    Integer idTicket;
if (selectedRow == -1) {
    JOptionPane.showMessageDialog(this, "Por favor, seleccione un registro de la tabla.");
    return;

}    
     idTicket = (Integer) Tabla_Datos.getValueAt(selectedRow, 0);

    Seguimiento_incidencias index=new Seguimiento_incidencias(this,true, idTicket,this);
    index.setLocationRelativeTo(null);
    index.setVisible(true);
//    dispose();

    }//GEN-LAST:event_Btn_seguimientoActionPerformed

    /**
     * @param args the command line arguments
     */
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
            java.util.logging.Logger.getLogger(Historial.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(Historial.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(Historial.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(Historial.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new Historial().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton Btn_registro;
    private javax.swing.JButton Btn_seguimiento;
    private javax.swing.JTextField Jtf_Tipo_usuario;
    private javax.swing.JTextField Jtf_departamento;
    private javax.swing.JTextField Jtf_usuario;
    private javax.swing.JTable Tabla_Datos;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JScrollPane jScrollPane1;
    // End of variables declaration//GEN-END:variables
}
