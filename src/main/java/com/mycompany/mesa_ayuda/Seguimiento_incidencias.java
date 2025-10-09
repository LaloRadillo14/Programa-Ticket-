/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JDialog.java to edit this template
 */
package com.mycompany.mesa_ayuda;

import Clases.Asignados;
import Clases.BD_Conexion;
import Clases.Departamentos;
import Clases.Prioridades;
import Clases.Sesion;
import Modelos.Modelo_Asignado;
import Modelos.Modelo_Departamento;
import Modelos.Modelo_Prioridades;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import javax.swing.JOptionPane;




/**
 *
 * @author Eduardo Radillo
 */
public class Seguimiento_incidencias extends javax.swing.JDialog {
private Integer idTicket;
private Historial ventanaHistorial;
    /**
     * Creates new form Seguimiento_incidencias
     */
    public Seguimiento_incidencias(java.awt.Frame parent, boolean modal) {
        super(parent, modal);
        initComponents();
        
        
    }
     public Seguimiento_incidencias(java.awt.Frame parent, boolean modal, Integer idTicket, Historial historial) {
        // Llama al constructor padre
        super(parent, modal);
        initComponents();
        
        Jtf_titulo.requestFocus();
        mostrarUsuarioLogeado();
        LlenarAsignado();
        LlenarDepartamento();
        LlenarPrioridad();
        
        // Asignamos el ID del ticket a la variable de la clase
        this.idTicket = idTicket; 
        this.ventanaHistorial = historial; 
        
        // Llamamos al método para cargar los datos
        cargarDatosTicket(this.idTicket); 
    }
     
     public Integer getIdTicketActual(){
         return this.idTicket; 
     }
     
     
     
     private void cargarDatosTicket(Integer ticketID) {
        String sql = "SELECT t.Titulo, t.Descripcion, t.TiempoInvertido, t.ultima_actualizacion, " +
                 "t.ID_status, u.Nombre AS NombreUsuario, " +
                 "d.Nombre AS NombreDepartamento, " +       
                 "p.Nombre AS NombrePrioridad " +           
                 "FROM ticket t " +
                 "JOIN usuario u ON t.ID_Usuario = u.idUsuario " +
                 "JOIN departamentos d ON t.ID_departamento = d.Id_departamento " +
                 "JOIN prioridad p ON t.ID_Prioridad = p.ID_prioridad " +
                 "WHERE t.ID = ?";
        
        try (Connection con = BD_Conexion.conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, ticketID);
            
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    Jtf_titulo.setText(rs.getString("Titulo"));
                    Jtf_descripcion.setText(rs.getString("Descripcion"));
                    Jtf_tiempo.setText(rs.getString("TiempoInvertido"));
                    Jta_actualizacion.setText(rs.getString("ultima_actualizacion"));
                    
                     int idEstado = rs.getInt("ID_status");
                if (idEstado >= 1 && idEstado <= CB_estado.getItemCount()) {
                    CB_estado.setSelectedIndex(idEstado - 1); 
                }
                
                CB_asignado.setSelectedItem(rs.getString("NombreUsuario"));
                CB_departamentos.setSelectedItem(rs.getString("NombreDepartamento"));
                CB_Prioridad.setSelectedItem(rs.getString("NombrePrioridad"));
                
                
                } else {
                    JOptionPane.showMessageDialog(this, "Ticket ID " + ticketID + " no encontrado.", "Error", JOptionPane.ERROR_MESSAGE);
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(this, "Error al cargar datos del ticket: " + e.getMessage(), "Error de BD", JOptionPane.ERROR_MESSAGE);
        }
    }
     
      private void LlenarAsignado()
             //llenamos el combo de asignado(usuario)
    {
        Modelo_Asignado modAsignado = new Modelo_Asignado();
       ArrayList<Asignados>ListaAsignados = modAsignado.getAsignados();
       
       CB_asignado.removeAllItems();
       
       for(int i = 0;i < ListaAsignados.size(); i++)
       {
       CB_asignado.addItem(ListaAsignados.get(i).getNombre_asignado());
       }
    }  
    private void LlenarDepartamento()
             //llenamos el combo de departamentos
    {
        Modelo_Departamento modDepartamento = new Modelo_Departamento();
       ArrayList<Departamentos>ListaDepartamentos = modDepartamento.getDepartamento();
       
       CB_departamentos.removeAllItems();
       
       for(int i = 0;i < ListaDepartamentos.size(); i++)
       {
       CB_departamentos.addItem(ListaDepartamentos.get(i).getNombre_departamento());
       }
    }  
     private void LlenarPrioridad()
            //llenamos el combo de prioridad
    {
        Modelo_Prioridades modPrioridades = new Modelo_Prioridades();
       ArrayList<Prioridades>ListaPrioridades = modPrioridades.getPrioridades();
       
       CB_Prioridad.removeAllItems();
       
       for(int i = 0;i < ListaPrioridades.size(); i++)
       {
       CB_Prioridad.addItem(ListaPrioridades.get(i).getNombre());
       }
    }    
     
     private void mostrarUsuarioLogeado() {
          //este metodo carga el id del usuario a un jtf llamado tipo usuario
        Jtf_tipoUsuario.setText(String.valueOf(Sesion.idUsuario)); 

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
        jLabel2 = new javax.swing.JLabel();
        Jtf_tipoUsuario = new javax.swing.JTextField();
        jLabel3 = new javax.swing.JLabel();
        Jtf_titulo = new javax.swing.JTextField();
        jLabel4 = new javax.swing.JLabel();
        Jtf_descripcion = new javax.swing.JTextField();
        jLabel5 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();
        jLabel8 = new javax.swing.JLabel();
        CB_estado = new javax.swing.JComboBox<>();
        CB_asignado = new javax.swing.JComboBox<>();
        CB_departamentos = new javax.swing.JComboBox<>();
        jScrollPane1 = new javax.swing.JScrollPane();
        Jta_actualizacion = new javax.swing.JTextArea();
        jLabel9 = new javax.swing.JLabel();
        CB_Prioridad = new javax.swing.JComboBox<>();
        jLabel10 = new javax.swing.JLabel();
        Jtf_tiempo = new javax.swing.JTextField();
        jButton1 = new javax.swing.JButton();
        Btn_grabar = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);

        jPanel1.setBackground(new java.awt.Color(255, 255, 255));
        jPanel1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jPanel2.setBackground(new java.awt.Color(153, 153, 153));

        jLabel1.setFont(new java.awt.Font("Segoe UI", 0, 36)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(255, 255, 255));
        jLabel1.setText("Seguimiento de incidentes");

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(155, 155, 155)
                .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 431, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(16, 16, 16)
                .addComponent(jLabel1)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        jPanel1.add(jPanel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 670, 80));

        jLabel2.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel2.setForeground(new java.awt.Color(0, 0, 0));
        jLabel2.setText("Titulo");
        jPanel1.add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 120, -1, -1));

        Jtf_tipoUsuario.setEditable(false);
        Jtf_tipoUsuario.setBackground(new java.awt.Color(255, 255, 255));
        Jtf_tipoUsuario.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        Jtf_tipoUsuario.setForeground(new java.awt.Color(0, 0, 0));
        Jtf_tipoUsuario.setBorder(null);
        Jtf_tipoUsuario.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                Jtf_tipoUsuarioActionPerformed(evt);
            }
        });
        jPanel1.add(Jtf_tipoUsuario, new org.netbeans.lib.awtextra.AbsoluteConstraints(490, 100, 130, 30));

        jLabel3.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel3.setForeground(new java.awt.Color(0, 0, 0));
        jLabel3.setText("Asignado");
        jPanel1.add(jLabel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(210, 280, -1, -1));

        Jtf_titulo.setBackground(new java.awt.Color(255, 255, 255));
        Jtf_titulo.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        Jtf_titulo.setForeground(new java.awt.Color(0, 0, 0));
        Jtf_titulo.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                Jtf_tituloActionPerformed(evt);
            }
        });
        jPanel1.add(Jtf_titulo, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 150, 590, 40));

        jLabel4.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel4.setForeground(new java.awt.Color(0, 0, 0));
        jLabel4.setText("Tipo usuario");
        jPanel1.add(jLabel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(380, 100, -1, -1));

        Jtf_descripcion.setBackground(new java.awt.Color(255, 255, 255));
        Jtf_descripcion.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        Jtf_descripcion.setForeground(new java.awt.Color(0, 0, 0));
        jPanel1.add(Jtf_descripcion, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 230, 600, 40));

        jLabel5.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel5.setForeground(new java.awt.Color(0, 0, 0));
        jLabel5.setText("Descripcion");
        jPanel1.add(jLabel5, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 200, -1, -1));

        jLabel6.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel6.setForeground(new java.awt.Color(0, 0, 0));
        jLabel6.setText("Ultima actualizacion");
        jPanel1.add(jLabel6, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 370, -1, -1));

        jLabel7.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel7.setForeground(new java.awt.Color(0, 0, 0));
        jLabel7.setText("Estado");
        jPanel1.add(jLabel7, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 280, -1, -1));

        jLabel8.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel8.setForeground(new java.awt.Color(0, 0, 0));
        jLabel8.setText("Tiempo invertido");
        jPanel1.add(jLabel8, new org.netbeans.lib.awtextra.AbsoluteConstraints(460, 450, -1, -1));

        CB_estado.setBackground(new java.awt.Color(255, 255, 255));
        CB_estado.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        CB_estado.setForeground(new java.awt.Color(0, 0, 0));
        CB_estado.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "En proceso", "Pendiente por atender", "Atendida" }));
        jPanel1.add(CB_estado, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 310, 170, 40));

        CB_asignado.setBackground(new java.awt.Color(255, 255, 255));
        CB_asignado.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        CB_asignado.setForeground(new java.awt.Color(0, 0, 0));
        CB_asignado.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));
        jPanel1.add(CB_asignado, new org.netbeans.lib.awtextra.AbsoluteConstraints(210, 310, 200, 40));

        CB_departamentos.setBackground(new java.awt.Color(255, 255, 255));
        CB_departamentos.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        CB_departamentos.setForeground(new java.awt.Color(0, 0, 0));
        CB_departamentos.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));
        CB_departamentos.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                CB_departamentosActionPerformed(evt);
            }
        });
        jPanel1.add(CB_departamentos, new org.netbeans.lib.awtextra.AbsoluteConstraints(430, 310, 220, 40));

        Jta_actualizacion.setBackground(new java.awt.Color(255, 255, 255));
        Jta_actualizacion.setColumns(20);
        Jta_actualizacion.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        Jta_actualizacion.setForeground(new java.awt.Color(0, 0, 0));
        Jta_actualizacion.setRows(5);
        jScrollPane1.setViewportView(Jta_actualizacion);

        jPanel1.add(jScrollPane1, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 400, 430, 120));

        jLabel9.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel9.setForeground(new java.awt.Color(0, 0, 0));
        jLabel9.setText("Departamento");
        jPanel1.add(jLabel9, new org.netbeans.lib.awtextra.AbsoluteConstraints(430, 280, -1, -1));

        CB_Prioridad.setBackground(new java.awt.Color(255, 255, 255));
        CB_Prioridad.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        CB_Prioridad.setForeground(new java.awt.Color(0, 0, 0));
        CB_Prioridad.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "z" }));
        jPanel1.add(CB_Prioridad, new org.netbeans.lib.awtextra.AbsoluteConstraints(460, 400, 180, 40));

        jLabel10.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel10.setForeground(new java.awt.Color(0, 0, 0));
        jLabel10.setText("Prioridad");
        jPanel1.add(jLabel10, new org.netbeans.lib.awtextra.AbsoluteConstraints(460, 370, -1, -1));

        Jtf_tiempo.setBackground(new java.awt.Color(255, 255, 255));
        Jtf_tiempo.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        Jtf_tiempo.setForeground(new java.awt.Color(0, 0, 0));
        jPanel1.add(Jtf_tiempo, new org.netbeans.lib.awtextra.AbsoluteConstraints(460, 480, 180, 40));

        jButton1.setBackground(new java.awt.Color(153, 153, 153));
        jButton1.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jButton1.setForeground(new java.awt.Color(255, 255, 255));
        jButton1.setText("Historial");
        jButton1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton1ActionPerformed(evt);
            }
        });
        jPanel1.add(jButton1, new org.netbeans.lib.awtextra.AbsoluteConstraints(70, 540, 220, 40));

        Btn_grabar.setBackground(new java.awt.Color(153, 153, 153));
        Btn_grabar.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        Btn_grabar.setForeground(new java.awt.Color(255, 255, 255));
        Btn_grabar.setText("Grabar");
        Btn_grabar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                Btn_grabarActionPerformed(evt);
            }
        });
        jPanel1.add(Btn_grabar, new org.netbeans.lib.awtextra.AbsoluteConstraints(320, 540, 230, 40));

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

    private void Jtf_tipoUsuarioActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Jtf_tipoUsuarioActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_Jtf_tipoUsuarioActionPerformed

    private void Jtf_tituloActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Jtf_tituloActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_Jtf_tituloActionPerformed

    private void CB_departamentosActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_CB_departamentosActionPerformed

    }//GEN-LAST:event_CB_departamentosActionPerformed

    private int obtenerIdDepartamento(String nombreDepartamento) {
    Modelo_Departamento modDepartamento = new Modelo_Departamento();
    return modDepartamento.getIdPorNombreDepartamento(nombreDepartamento); 
}

private int obtenerIdUsuario(String nombreUsuario) {
    Modelo_Asignado modAsignado = new Modelo_Asignado();

    return modAsignado.getIdPorNombreAsignados(nombreUsuario); 
}

private int obtenerIdPrioridad(String nombrePrioridad) {
    Modelo_Prioridades modPrioridades = new Modelo_Prioridades();

    return modPrioridades.getIdPorNombrePrioridad(nombrePrioridad); 
}

    
    
    private void Btn_grabarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Btn_grabarActionPerformed
   if (this.idTicket == null) {
        JOptionPane.showMessageDialog(this, "Error: No hay ticket seleccionado para actualizar.", "Error", JOptionPane.ERROR_MESSAGE);
        return;
    }

    String sqlSelectActual = "SELECT ultima_actualizacion, ID_Usuario, ID_Prioridad FROM ticket WHERE ID = ?";
    String ultimaActualizacionAnterior = ""; // Inicializar como cadena vacía
    int idUsuarioAnterior = 0;
    int idPrioridadAnterior = 0;

    try (Connection con = BD_Conexion.conectar();
         PreparedStatement psSelect = con.prepareStatement(sqlSelectActual)) {

        psSelect.setInt(1, this.idTicket);
        try (ResultSet rs = psSelect.executeQuery()) {
            if (rs.next()) {

                ultimaActualizacionAnterior = rs.getString("ultima_actualizacion") != null 
                                            ? rs.getString("ultima_actualizacion") 
                                            : "";
                idUsuarioAnterior = rs.getInt("ID_Usuario");
                idPrioridadAnterior = rs.getInt("ID_Prioridad");
            }
        }
    } catch (Exception e) {
        e.printStackTrace();
        JOptionPane.showMessageDialog(this, "Error al obtener datos anteriores para historial: " + e.getMessage(), "Error de BD", JOptionPane.ERROR_MESSAGE);
        return;
    }

  
    String nombreDeptoSeleccionado = (String) CB_departamentos.getSelectedItem();
    String nombreUsuarioSeleccionado = (String) CB_asignado.getSelectedItem();
    String nombrePrioridadSeleccionada = (String) CB_Prioridad.getSelectedItem();

    int idDepartamentoNuevo = obtenerIdDepartamento(nombreDeptoSeleccionado);
    int idUsuarioNuevo = obtenerIdUsuario(nombreUsuarioSeleccionado);
    int idPrioridadNuevo = obtenerIdPrioridad(nombrePrioridadSeleccionada);
    int idEstadoNuevo = CB_estado.getSelectedIndex() + 1;

    String titulo = Jtf_titulo.getText();
    String descripcion = Jtf_descripcion.getText();
    String tiempoInvertido = Jtf_tiempo.getText();
    String ultimaActualizacion = Jta_actualizacion.getText(); // El nuevo valor para el ticket

    
    String sqlInsertHistorial = "INSERT INTO historial (id_Ticket, Descripcion, ID_usuario, ID_Prioridad, Fecha) VALUES (?, ?, ?, ?, NOW())";

    try (Connection con = BD_Conexion.conectar();
         PreparedStatement psInsert = con.prepareStatement(sqlInsertHistorial)) {

        psInsert.setInt(1, this.idTicket);
        psInsert.setString(2, ultimaActualizacionAnterior); 
        psInsert.setInt(3, idUsuarioAnterior);
        psInsert.setInt(4, idPrioridadAnterior);

        psInsert.executeUpdate();

    } catch (Exception e) {
        e.printStackTrace();
        JOptionPane.showMessageDialog(this, "Advertencia: Fallo al guardar en Historial. El Ticket será actualizado. Error: " + e.getMessage(), "Error de Historial", JOptionPane.WARNING_MESSAGE);
    }

    String sqlUpdate = "UPDATE ticket SET "
        + "Titulo = ?, Descripcion = ?, TiempoInvertido = ?, ultima_actualizacion = ?, "
        + "ID_departamento = ?, ID_Usuario = ?, ID_status = ?, ID_Prioridad = ? "
        + "WHERE ID = ?";

    try (Connection con = BD_Conexion.conectar();
         PreparedStatement psUpdate = con.prepareStatement(sqlUpdate)) {

        psUpdate.setString(1, titulo);
        psUpdate.setString(2, descripcion);
        psUpdate.setString(3, tiempoInvertido);
        psUpdate.setString(4, ultimaActualizacion);
        psUpdate.setInt(5, idDepartamentoNuevo);
        psUpdate.setInt(6, idUsuarioNuevo);
        psUpdate.setInt(7, idEstadoNuevo);
        psUpdate.setInt(8, idPrioridadNuevo);
        psUpdate.setInt(9, this.idTicket);

        int res = psUpdate.executeUpdate();

        if (res > 0) {
            JOptionPane.showMessageDialog(this, "Ticket ID " + this.idTicket + " actualizado con éxito.");
            
            // Refresca la tabla principal
            if (ventanaHistorial != null) {
                ventanaHistorial.listarTareas(); 
            }
            this.dispose();

        } else {
            JOptionPane.showMessageDialog(this, "No se pudo actualizar el ticket.", "Advertencia", JOptionPane.WARNING_MESSAGE);
        }

    } catch (Exception e) {
        e.printStackTrace();
        JOptionPane.showMessageDialog(this, "Error de base de datos al actualizar: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
    }
    }//GEN-LAST:event_Btn_grabarActionPerformed

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed
if (this.idTicket == null) { 
        JOptionPane.showMessageDialog(this, "Debe cargar un ticket para ver su historial.", "Advertencia", JOptionPane.WARNING_MESSAGE);
        return;
    }


        this.setVisible(false); // ocultamos la actual
    Seguimiento_Historial historial = new Seguimiento_Historial(null, true, this);
    historial.setLocationRelativeTo(null);
    historial.setVisible(true);
    }//GEN-LAST:event_jButton1ActionPerformed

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
            java.util.logging.Logger.getLogger(Seguimiento_incidencias.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(Seguimiento_incidencias.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(Seguimiento_incidencias.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(Seguimiento_incidencias.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the dialog */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                Seguimiento_incidencias dialog = new Seguimiento_incidencias(new javax.swing.JFrame(), true);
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
    private javax.swing.JButton Btn_grabar;
    private javax.swing.JComboBox<String> CB_Prioridad;
    private javax.swing.JComboBox<String> CB_asignado;
    private javax.swing.JComboBox<String> CB_departamentos;
    private javax.swing.JComboBox<String> CB_estado;
    private javax.swing.JTextArea Jta_actualizacion;
    private javax.swing.JTextField Jtf_descripcion;
    private javax.swing.JTextField Jtf_tiempo;
    private javax.swing.JTextField Jtf_tipoUsuario;
    private javax.swing.JTextField Jtf_titulo;
    private javax.swing.JButton jButton1;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JScrollPane jScrollPane1;
    // End of variables declaration//GEN-END:variables
}
