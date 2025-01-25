/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package hotel.Dao;

import hotel.conexion.ConexcionDb;

import hotel.vo.ClienteVo;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

/**
 *
 * @author jusca
 */
public class ClienteDao {
    private Connection con;
    private PreparedStatement ps;
    private ResultSet rs;

    public ClienteDao() {
    }
    
    public ClienteVo findbyId(int idCliente){
        ClienteVo cliente = null;
        try {
           con=ConexcionDb.MySQL();
           ps = con.prepareStatement("select * from clientes where idCliente=?");
           ps.setInt(1,idCliente);
           rs = ps.executeQuery();
           
           if(rs.next()){
               cliente = new ClienteVo();
               cliente.setIdCliente(rs.getInt("idCliente"));
               cliente.setNombreCliente(rs.getString("nombreCliente"));
               cliente.setContacto(rs.getInt("contacto"));
               cliente.setDireccion(rs.getString("direccion"));
           }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return cliente;
    }
}
