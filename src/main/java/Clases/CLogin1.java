/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Clases;


import com.mycompany.mesa_ayuda.Menu;
import com.mycompany.mesa_ayuda.Registro_incidencias;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import javax.swing.JOptionPane;
import javax.swing.JPasswordField;
import javax.swing.JTextField;

/**
 *
 * @author Eduardo Radillo
 */
public class CLogin1 {
     public void  ValidacionUsuario(JTextField usuario, JPasswordField contraseña){
         // validamos y dirigimos a los usuarios del sistema a la interfaz correspondiente a sus permisos
        try {
            ResultSet rs=null; 
            PreparedStatement ps=null;
            
            Clases.BD_Conexion conect = new Clases.BD_Conexion();
            
            String consulta="select * from usuario"+" where usuario = ?"+" and AES_DECRYPT( password_usuario, 'Llave') = ?";
            ps= conect.conectar().prepareStatement(consulta);
            
            String contra = String.valueOf(contraseña.getPassword());
            
            ps.setString(1, usuario.getText());
            ps.setString(2, contra);
            
            rs = ps.executeQuery();
            
            if(rs.next()){
                 int idRol = rs.getInt("id_rol");
                String nombre = rs.getString("Nombre");
                int idUsuario = rs.getInt("idUsuario");
                
                 Sesion.idUsuario = idUsuario;
                 Sesion.nombreUsuario = nombre;
                  Sesion.idRol = idRol;
                
               if(idRol == 1 || idRol == 3 || idRol ==4){ // Solo Alumno y Administrativo tienen acceso al registro
        JOptionPane.showMessageDialog(null, "Bienvenido " + nombre + ". Desplegando formulario");
        AbrirPantallaRegistro();
    } else { // Cualquier otro rol no tiene permisos
        JOptionPane.showMessageDialog(null, "Bienvenido " + nombre + ". No tiene permisos para registro");
        AbrirPantallaBienvenido();
    }
            }
            else{
                JOptionPane.showMessageDialog(null, "usuario invalido");
            }
            
            
        } catch (Exception e) {
            JOptionPane.showConfirmDialog(null, "Error" + e.getMessage());
        }
    }
     public static void AbrirPantallaRegistro() {
         // manda al usuario con ciertos permisos al formulario de registros
        Registro_incidencias reg= new Registro_incidencias();
        reg.setLocationRelativeTo(null);
        reg.setVisible(true);
    }
     public static void AbrirPantallaBienvenido(){
         // manda al usuario con otros permisos a la pantalla de bienvenidos
         Menu men = new Menu();
         men.setLocationRelativeTo(null);
         men.setVisible(true);
     }
}
