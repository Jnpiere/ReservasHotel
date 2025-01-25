/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package hotel.Dao;

import hotel.conexion.ConexcionDb;
import hotel.vo.HabitacionesVo;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;


public class HabitacionesDao {
   private Connection con;
   private PreparedStatement ps;
   private ResultSet rs;

    public HabitacionesDao() {
    }
   
   public HabitacionesVo encontrarPorId (int idHabitacion){
       HabitacionesVo habitaciones = null;
       try {
           con = ConexcionDb.MySQL();
           ps = con.prepareStatement("select * from habitaciones where idHabitacion");
           ps.setInt(1,idHabitacion);
           rs = ps.executeQuery();
           if(rs.next()){
               habitaciones = new HabitacionesVo();
               habitaciones.setIdHabitacion(rs.getInt("idHabitacion"));
               habitaciones.setTipo(rs.getString("tipo"));
               habitaciones.setPrecio(rs.getDouble("precio"));
               habitaciones.setDisponibilidad(rs.getInt("disponibilidad"));
           }
       } catch (Exception e) {
           e.printStackTrace();
       }
       return habitaciones;
               
   }
}
