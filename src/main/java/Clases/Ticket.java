/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Clases;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

/**
 *
 * @author Eduardo Radillo
 */
public class Ticket {
    private int ID_ticket;
    private String Titulo;
    private int Estado;
    private String Descripcion;
    private int ID_Usuario;
    private int ID_Departamento;
    private String Ultima_Actualizacion;
    private int ID_Prioridad;
    private String tiempo_Invertido;

    public int getID_ticket() {
        return ID_ticket;
    }

    public void setID_ticket(int ID_ticket) {
        this.ID_ticket = ID_ticket;
    }

    public String getTitulo() {
        return Titulo;
    }

    public void setTitulo(String Titulo) {
        this.Titulo = Titulo;
    }

    public int getEstado() {
        return Estado;
    }

    public void setEstado(int Estado) {
        this.Estado = Estado;
    }

    public int getID_Usuario() {
        return ID_Usuario;
    }

    public void setID_Usuario(int ID_Usuario) {
        this.ID_Usuario = ID_Usuario;
    }

    public int getID_Departamento() {
        return ID_Departamento;
    }

    public void setID_Departamento(int ID_Departamento) {
        this.ID_Departamento = ID_Departamento;
    }

    public String getUltima_Actualizacion() {
        return Ultima_Actualizacion;
    }

    public void setUltima_Actualizacion(String Ultima_Actualizacion) {
        this.Ultima_Actualizacion = Ultima_Actualizacion;
    }

    public int getID_Prioridad() {
        return ID_Prioridad;
    }

    public void setID_Prioridad(int ID_Prioridad) {
        this.ID_Prioridad = ID_Prioridad;
    }

    public String getTiempo_Invertido() {
        return tiempo_Invertido;
    }

    public void setTiempo_Invertido(String tiempo_Invertido) {
        this.tiempo_Invertido = tiempo_Invertido;
    }

    public String getDescripcion() {
        return Descripcion;
    }

    public void setDescripcion(String Descripcion) {
        this.Descripcion = Descripcion;
    }
    
    public void consultar(Connection con){
        String sql = "Select * from ticket where ID = ?";
        try (PreparedStatement ps= con.prepareStatement(sql)) {
            ps.setInt(1, ID_ticket);
            ResultSet rs = ps.executeQuery();
            
            if(rs.next()){
                  Titulo = rs.getString("Titulo");
                  Descripcion = rs.getString("Descripcion");
                  tiempo_Invertido = rs.getString("TiempoInvertido");
                  Ultima_Actualizacion = rs.getString("ultima_actualizacion");
                  ID_Departamento = rs.getInt("ID_departamento");
                  ID_Usuario = rs.getInt("ID_Usuario");
                  ID_Prioridad = rs.getInt("ID_Prioridad");
                  Estado = rs.getInt("ID_status");
            }
        } catch (Exception e) {
        }
    }
}
