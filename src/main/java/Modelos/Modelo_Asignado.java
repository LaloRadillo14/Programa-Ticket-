/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modelos;

import Clases.Asignados;
import Clases.BD_Conexion;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 *
 * @author Eduardo Radillo
 */
public class Modelo_Asignado {
//  Esta clase se encarga de manejar las operaciones relacionadas con los 
// usuarios asignados dentro del sistema. Su principal función es 
// obtener la lista de usuarios disponibles desde la base de datos, 
// transformando los resultados en objetos
     public ArrayList<Asignados> getAsignados()
 {
    Connection con = BD_Conexion.conectar();
    Statement stm;
    ResultSet rs;
    
    ArrayList<Asignados> ListaAsignados = new ArrayList<>();
     try {
         stm = con.createStatement();
         rs = stm.executeQuery("SELECT * FROM usuario");
         
         while(rs.next())
         {
             Asignados asignado = new Asignados();
             asignado.setId(rs.getInt("idUsuario"));
             asignado.setNombre_asignado(rs.getString("Nombre"));
             ListaAsignados.add(asignado);
         }
         
     } catch (SQLException ex) {
         Logger.getLogger(Modelo_Prioridades.class.getName()).log(Level.SEVERE, null, ex);
     }
     return ListaAsignados;
 }
     public int getIdPorNombreAsignados(String nombreUsuario) {
    Connection con = BD_Conexion.conectar();
    PreparedStatement ps = null;
    ResultSet rs = null;
    int idUsuario = -1; // Valor predeterminado de error

    // Consulta que busca el ID (idUsuario) donde el Nombre coincide
    String sql = "SELECT idUsuario FROM usuario WHERE Nombre = ?";

    try {
        ps = con.prepareStatement(sql);
        ps.setString(1, nombreUsuario);
        rs = ps.executeQuery();

        if (rs.next()) {
            idUsuario = rs.getInt("idUsuario");
        }
    } catch (SQLException ex) {
        Logger.getLogger(Modelo_Asignado.class.getName()).log(Level.SEVERE, "Error al obtener ID por nombre de usuario", ex);
    } finally {
        try {
            if (rs != null) rs.close();
            if (ps != null) ps.close();
            if (con != null) con.close();
        } catch (SQLException e) {
            Logger.getLogger(Modelo_Asignado.class.getName()).log(Level.SEVERE, "Error al cerrar recursos", e);
        }
    }
    return idUsuario;
}
}
