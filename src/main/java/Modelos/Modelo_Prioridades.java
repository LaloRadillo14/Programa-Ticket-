/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modelos;

import Clases.BD_Conexion;
import Clases.Prioridades;
import java.sql.Connection;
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
}
