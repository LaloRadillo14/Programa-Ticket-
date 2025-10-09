/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JDialog.java to edit this template
 */
package com.mycompany.mesa_ayuda;

import Clases.BD_Conexion;
import Clases.Sesion;
import java.awt.Frame;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

/**
 *
 * @author Eduardo Radillo
 */
public class Seguimiento_Historial extends javax.swing.JDialog {
private Seguimiento_incidencias ventanaAnterior;
    /**
     * Creates new form Seguimiento_Historial
     */
    public Seguimiento_Historial(java.awt.Frame parent, boolean modal, Seguimiento_incidencias anterior) {
        super(parent, modal);
        initComponents();
        MostrarDepartamento();
        MostrarTipoUsuario();
        MostrarNombreUsuario();
        this.ventanaAnterior = anterior;
        
        Integer ticketID = this.ventanaAnterior.getIdTicketActual();
        
        if (ticketID != null) {
            cargarHistorialTicket(ticketID); 
        } else {
             // Opcional: Mostrar un mensaje o dejar la tabla vacía
             // JOptionPane.showMessageDialog(this, "Error: No se pudo obtener el ID del ticket.");
        }

    }
public Seguimiento_Historial(java.awt.Frame parent, boolean modal, Integer ticketID) {
        super(parent, modal);
        initComponents();
        MostrarDepartamento();
        MostrarTipoUsuario();
        MostrarNombreUsuario();

        this.ventanaAnterior = null; // No hay ventana anterior
        if (ticketID != null) {
            cargarHistorialTicket(ticketID);
            
        }
        aplicarFiltroBoton();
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
    
   public void cargarHistorialTicket(Integer ticketID){
    // Consulta SQL con la cláusula WHERE para filtrar por el ID del Ticket
    String sql = "SELECT t.id_Ticket, t.Descripcion, u.Nombre AS Usuario, t.Fecha, p.Nombre AS Prioridad " +
                 "FROM historial t " + 
                 "JOIN usuario u ON t.ID_usuario = u.idUsuario " + 
                 "JOIN prioridad p ON t.ID_Prioridad = p.ID_Prioridad " +
                 "WHERE t.id_Ticket = ?"; //  Filtramos por el ID del Ticket
    
    try (Connection con = BD_Conexion.conectar();
         // Usamos PreparedStatement para manejar el parámetro de forma segura
         PreparedStatement ps = con.prepareStatement(sql)) {
        
        // Establecer el valor del parámetro '?' en la consulta SQL
        ps.setInt(1, ticketID); 
        
        try (ResultSet rs = ps.executeQuery()) {
            DefaultTableModel modelo = (DefaultTableModel) Tabla_Datos.getModel();
            modelo.setRowCount(0); // Limpiar tabla
            
            while (rs.next()) {
                Object[] fila = new Object[5];
                
                fila[0] = rs.getInt("id_Ticket");     
                fila[1] = rs.getString("Descripcion");       
                fila[2] = rs.getString("Usuario");           
                fila[3] = rs.getTimestamp("Fecha");          
                fila [4] = rs.getString("Prioridad");        

                modelo.addRow(fila);
            }
        }
    } catch (Exception e) {
        e.printStackTrace(); 
        // Puedes agregar una notificación de error aquí si lo deseas
        JOptionPane.showMessageDialog(null, "Error al cargar el historial del ticket: " + e.getMessage(), "Error de Base de Datos", JOptionPane.ERROR_MESSAGE);
    }
}
    
    
    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jPanel2 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        Btn_regresar_Historial = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        Tabla_Datos = new javax.swing.JTable();
        jLabel3 = new javax.swing.JLabel();
        Jtf_usuario = new javax.swing.JTextField();
        jLabel4 = new javax.swing.JLabel();
        Jtf_Tipo_usuario = new javax.swing.JTextField();
        jLabel2 = new javax.swing.JLabel();
        Jtf_departamento = new javax.swing.JTextField();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);

        jPanel1.setBackground(new java.awt.Color(255, 255, 255));
        jPanel1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jPanel2.setBackground(new java.awt.Color(153, 153, 153));

        jLabel1.setFont(new java.awt.Font("Segoe UI", 0, 36)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(255, 255, 255));
        jLabel1.setText("Historial Seguimiento");

        Btn_regresar_Historial.setBackground(new java.awt.Color(0, 153, 255));
        Btn_regresar_Historial.setForeground(new java.awt.Color(0, 0, 0));
        Btn_regresar_Historial.setText("Regresar");
        Btn_regresar_Historial.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                Btn_regresar_HistorialActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel2Layout.createSequentialGroup()
                .addGap(17, 17, 17)
                .addComponent(Btn_regresar_Historial)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 126, Short.MAX_VALUE)
                .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 363, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(188, 188, 188))
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel1)
                    .addComponent(Btn_regresar_Historial, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(12, Short.MAX_VALUE))
        );

        jPanel1.add(jPanel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 770, 70));

        Tabla_Datos.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null}
            },
            new String [] {
                "ID Ticket", "Descripcion", "Usuario", "Fecha", "Prioridad"
            }
        ));
        jScrollPane1.setViewportView(Tabla_Datos);

        jPanel1.add(jScrollPane1, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 190, 700, 280));

        jLabel3.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel3.setForeground(new java.awt.Color(0, 0, 0));
        jLabel3.setText("Nombre:");
        jPanel1.add(jLabel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 80, -1, -1));

        Jtf_usuario.setEditable(false);
        Jtf_usuario.setBackground(new java.awt.Color(255, 255, 255));
        Jtf_usuario.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        Jtf_usuario.setForeground(new java.awt.Color(0, 0, 0));
        Jtf_usuario.setBorder(null);
        jPanel1.add(Jtf_usuario, new org.netbeans.lib.awtextra.AbsoluteConstraints(130, 80, 190, 30));

        jLabel4.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel4.setForeground(new java.awt.Color(0, 0, 0));
        jLabel4.setText("Tipo usuario:");
        jPanel1.add(jLabel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 130, -1, -1));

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
        jPanel1.add(Jtf_Tipo_usuario, new org.netbeans.lib.awtextra.AbsoluteConstraints(160, 130, 220, 30));

        jLabel2.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel2.setForeground(new java.awt.Color(0, 0, 0));
        jLabel2.setText("Departamento:");
        jPanel1.add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(390, 80, -1, -1));

        Jtf_departamento.setEditable(false);
        Jtf_departamento.setBackground(new java.awt.Color(255, 255, 255));
        Jtf_departamento.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        Jtf_departamento.setForeground(new java.awt.Color(0, 0, 0));
        Jtf_departamento.setBorder(null);
        jPanel1.add(Jtf_departamento, new org.netbeans.lib.awtextra.AbsoluteConstraints(390, 110, 140, 30));

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, 497, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void Jtf_Tipo_usuarioActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Jtf_Tipo_usuarioActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_Jtf_Tipo_usuarioActionPerformed

    private void Btn_regresar_HistorialActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Btn_regresar_HistorialActionPerformed
        this.dispose(); // cerramos el historial
    ventanaAnterior.setVisible(true);
       
    }//GEN-LAST:event_Btn_regresar_HistorialActionPerformed

    private void aplicarFiltroBoton() {
    try {
        int idRol = Sesion.idRol; // Obtenemos el rol del usuario logeado

        // Roles con permisos de seguimiento
        if (idRol == 1 || idRol == 2 || idRol == 4) {
            Btn_regresar_Historial.setEnabled(true);
            Btn_regresar_Historial.setVisible(true);
        } else {
            // Roles sin permisos de seguimiento
            Btn_regresar_Historial.setEnabled(false);
            Btn_regresar_Historial.setVisible(false);
        }
    } catch (Exception e) {
        JOptionPane.showMessageDialog(null, "Error al aplicar filtro de botón: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
    }
}
    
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
            java.util.logging.Logger.getLogger(Seguimiento_Historial.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(Seguimiento_Historial.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(Seguimiento_Historial.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(Seguimiento_Historial.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the dialog */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                Seguimiento_Historial dialog = new Seguimiento_Historial(new javax.swing.JFrame(), true,(Integer)null);
                dialog.addWindowListener(new java.awt.event.WindowAdapter() {
                    @Override
                    public void windowClosing(java.awt.event.WindowEvent e) {
                        System.exit(0);
                    }
                });
                dialog.setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton Btn_regresar_Historial;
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
