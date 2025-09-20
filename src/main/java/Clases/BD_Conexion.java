/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Clases;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 *
 * @author Eduardo Radillo
 */
public class BD_Conexion {
    //en esta clase generamos la conexion a base de datos
     static String url ="jdbc:mysql://localhost:3306/nueva_mesa_ayuda";
    static String user = "root";
    static String pass="1234";
    static Connection con=null;
    
    public static Connection conectar(){
        try{
            con = DriverManager.getConnection(url,user,pass);
            System.out.println("Conexion exitosa");
        }
        catch(SQLException e){
            e.printStackTrace();
             System.out.println("Error " + e);
        }
         return con;
    }
    public static void Desconectar(){
        try {
            con.close();
        } catch (SQLException ex) {
            System.out.println("Error " + ex);
        }
    }
}
