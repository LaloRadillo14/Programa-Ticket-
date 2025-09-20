/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modelos;

import Clases.BD_Conexion;
import Clases.Departamentos;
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
public class Modelo_Departamento {
    //  Esta clase se encarga de manejar las operaciones relacionadas con los 
// departamentos dentro del sistema. Su principal función es 
// obtener la lista de departamentos disponibles desde la base de datos, 
// transformando los resultados en objetos
      public ArrayList<Departamentos> getDepartamento()
 {
    Connection con = BD_Conexion.conectar();
    Statement stm;
    ResultSet rs;
    
    ArrayList<Departamentos> ListaDepartamentos = new ArrayList<>();
     try {
         stm = con.createStatement();
         rs = stm.executeQuery("SELECT * FROM departamentos");
         
         while(rs.next())
         {
             Departamentos departamento = new Departamentos();
             departamento.setId(rs.getInt("Id_departamento"));
             departamento.setNombre_departamento(rs.getString("Nombre"));
             ListaDepartamentos.add(departamento);
         }
         
     } catch (SQLException ex) {
         Logger.getLogger(Modelo_Prioridades.class.getName()).log(Level.SEVERE, null, ex);
     }
     return ListaDepartamentos;
 }
}
