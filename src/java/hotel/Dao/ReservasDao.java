/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package hotel.Dao;

import hotel.conexion.ConexcionDb;
import hotel.vo.ClienteVo;
import hotel.vo.HabitacionesVo;
import hotel.vo.ReservasVo;
import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

/**
 *
 * @author jusca
 */
public class ReservasDao {
    private Connection con;
    private PreparedStatement ps;
    private ResultSet rs;
    private ClienteDao clienteDao = new ClienteDao();
    private HabitacionesDao habitacionesDao = new HabitacionesDao();

    public ReservasDao() {
    }
    
    public void insert(ReservasVo reservas){
        try {
            con = ConexcionDb.MySQL();
            ps=con.prepareStatement("insert into reservas(id,idCliente,idHabitacion,fechaInici0,fechaFin) values(?,?,?,?,?)");
            
            ps.setInt(1,reservas.getId());
            ps.setInt(2, reservas.getCliente().getIdCliente());
            ps.setInt(3, reservas.getHabitaciones().getIdHabitacion());
            ps.setDate(4, new java.sql.Date(reservas.getFechaInicio().getTime()));
            ps.setDate(5, new java.sql.Date(reservas.getFechaFin().getTime()));
            
        
            int rows=ps.executeUpdate();//Ejecuta la consulta.
            if(rows!=1)//Lanza una excepción si no se le insertó ninguna fila.
                throw new Exception("Error!");
        
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    
    public Collection<ReservasVo> findAll(){
        List<ReservasVo> list = new ArrayList<>();
        
        try {
            con = ConexcionDb.MySQL();
             ps = con.prepareStatement("SELECT * FROM reservas");
            rs=ps.executeQuery();
            while(rs.next()){
                ReservasVo reservas = new ReservasVo();
                
                reservas.setId(rs.getInt("id"));
                
                ClienteVo cliente=clienteDao.findbyId(rs.getInt("idCliente"));
                reservas.setCliente(cliente);
                
                HabitacionesVo habitaciones = habitacionesDao.encontrarPorId(rs.getInt("idHabitacion"));
                reservas.setHabitaciones(habitaciones);
                
               reservas.setFechaInicio(rs.getTime("fechaInicio"));
                reservas.setFechaFin(rs.getTime("fechaFin"));
             //   java.sql.Date fechaInicio = rs.getDate("fechaInicio");
             //   java.sql.Date fechaFin = rs.getDate("fechaFin");
              /* fechaInicio = rs.getDate("fechaInicio");
                java.sql.Date fechaFin = rs.getDate("fechaFin");
                if (fechaInicio != null) {
                    reservas.setFechaInicio(new java.util.Date(fechaInicio.getTime()));
                }
                if (fechaFin != null) {
                    reservas.setFechaFin(new java.util.Date(fechaFin.getTime()));
                }*/

                list.add(reservas);
            }
                    
        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }
    
            
}
