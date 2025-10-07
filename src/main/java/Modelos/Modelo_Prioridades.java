/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modelos;

import Clases.BD_Conexion;
import Clases.Prioridades;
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
public class Modelo_Prioridades {
 //  Esta clase se encarga de manejar las operaciones relacionadas con las
 //proriedades dentro del sistema. Su principal función es 
// obtener la lista de proriedades disponibles desde la base de datos, 
// transformando los resultados en objetos
    
 public ArrayList<Prioridades> getPrioridades()
 {
    Connection con = BD_Conexion.conectar();
    Statement stm;
    ResultSet rs;
    
    ArrayList<Prioridades> ListaPrioridades = new ArrayList<>();
     try {
         stm = con.createStatement();
         rs = stm.executeQuery("SELECT * FROM prioridad");
         
         while(rs.next())
         {
             Prioridades prioridad = new Prioridades();
             prioridad.setId(rs.getInt("Id_prioridad"));
             prioridad.setNombre(rs.getString("nombre"));
             ListaPrioridades.add(prioridad);
         }
         
     } catch (SQLException ex) {
         Logger.getLogger(Modelo_Prioridades.class.getName()).log(Level.SEVERE, null, ex);
     }
     return ListaPrioridades;
 }
 public int getIdPorNombrePrioridad(String nombrePrioridad) {
    Connection con = BD_Conexion.conectar();
    PreparedStatement ps = null;
    ResultSet rs = null;
    int idPrioridad = -1; // Valor predeterminado de error

    // Consulta que busca el ID (ID_prioridad) donde el Nombre coincide
    String sql = "SELECT ID_prioridad FROM prioridad WHERE Nombre = ?";

    try {
        ps = con.prepareStatement(sql);
        ps.setString(1, nombrePrioridad);
        rs = ps.executeQuery();

        if (rs.next()) {
            idPrioridad = rs.getInt("ID_prioridad");
        }
    } catch (SQLException ex) {
        Logger.getLogger(Modelo_Prioridades.class.getName()).log(Level.SEVERE, "Error al obtener ID por nombre de prioridad", ex);
    } finally {
        try {
            if (rs != null) rs.close();
            if (ps != null) ps.close();
            if (con != null) con.close();
        } catch (SQLException e) {
            Logger.getLogger(Modelo_Prioridades.class.getName()).log(Level.SEVERE, "Error al cerrar recursos", e);
        }
    }
    return idPrioridad;
}
}
