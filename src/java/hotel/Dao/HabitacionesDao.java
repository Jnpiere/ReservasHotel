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
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

public class HabitacionesDao {

    private Connection con;
    private PreparedStatement ps;
    private ResultSet rs;

    public HabitacionesDao() {
    }

    public HabitacionesVo encontrarPorId(int idHabitacion) {
        HabitacionesVo habitaciones = null;
        try {
            con = ConexcionDb.MySQL();
            ps = con.prepareStatement("select * from habitaciones where idHabitacion");
            ps.setInt(1, idHabitacion);
            rs = ps.executeQuery();
            if (rs.next()) {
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

    //OBTENER LAS TODAS HABITACIONES 
    public Set<HabitacionesVo> findAll() {
        Set<HabitacionesVo> lista = new LinkedHashSet<>();

        try {
            con = ConexcionDb.MySQL();
            ps = con.prepareStatement("SELECT * FROM habitaciones");
            rs = ps.executeQuery();
            while (rs.next()) {
                HabitacionesVo habitacion = new HabitacionesVo();
                habitacion.setIdHabitacion(rs.getInt("idHabitacion"));
                habitacion.setTipo(rs.getString("tipo"));
                habitacion.setPrecio(rs.getDouble("precio"));
                habitacion.setDisponibilidad(rs.getInt("disponibilidad"));
                
                 // ✅ Agregar cada habitación a la lista
                lista.add(habitacion);
            }
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            try {
                if (rs != null) {
                    rs.close();
                }
                if (ps != null) {
                    ps.close();
                }
                if (con != null) {
                    con.close();
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
            
        }
        return lista;   
    }
    
    //TODAS LAS HABITACIONES DISPONIBLES
    public List<HabitacionesVo> habitacionDisponible(){
        List<HabitacionesVo> listar = new ArrayList<>();
        
        try {
            con = ConexcionDb.MySQL();
            ps = con.prepareStatement("SELECT * FROM habitaciones WHERE disponibilidad = 1");
            rs = ps.executeQuery();
            
            while (rs.next()) {
               HabitacionesVo habitacion = new HabitacionesVo();
               habitacion.setIdHabitacion(rs.getInt("idHabitacion"));
               habitacion.setTipo(rs.getString("tipo"));
               habitacion.setPrecio(rs.getDouble("precio"));
               habitacion.setDisponibilidad(rs.getInt("disponible"));
               
               listar.add(habitacion);
                
            }
        } catch (Exception e) {
            e.printStackTrace();
        }finally{
            
            try {
                if(rs != null)rs.close();
                if(ps != null)ps.close();
                if(con != null)con.close();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        return listar;
    }
    
}
