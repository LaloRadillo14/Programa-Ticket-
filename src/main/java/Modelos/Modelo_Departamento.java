/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modelos;

import Clases.BD_Conexion;
import Clases.Departamentos;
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
      // Nuevo método para obtener el ID dado el nombre del departamento
public int getIdPorNombreDepartamento(String nombreDepartamento) {
    Connection con = BD_Conexion.conectar();
    PreparedStatement ps = null;
    ResultSet rs = null;
    int idDepartamento = -1; // Valor predeterminado de error

    // Consulta que busca el ID_departamento (Id_departamento)
    // donde el Nombre (Nombre) coincide con el nombre dado
    String sql = "SELECT Id_departamento FROM departamentos WHERE Nombre = ?";

    try {
        ps = con.prepareStatement(sql);
        ps.setString(1, nombreDepartamento);
        rs = ps.executeQuery();

        if (rs.next()) {
            // Si encuentra un resultado, retorna el ID
            idDepartamento = rs.getInt("Id_departamento");
        }
    } catch (SQLException ex) {
        // Manejo de errores (puedes ajustarlo según tu log)
        Logger.getLogger(Modelo_Departamento.class.getName()).log(Level.SEVERE, "Error al obtener ID por nombre de departamento", ex);
    } finally {
        // Asegúrate de cerrar los recursos
        try {
            if (rs != null) rs.close();
            if (ps != null) ps.close();
            if (con != null) con.close();
        } catch (SQLException e) {
            Logger.getLogger(Modelo_Departamento.class.getName()).log(Level.SEVERE, "Error al cerrar recursos", e);
        }
    }
    return idDepartamento;
}
}
