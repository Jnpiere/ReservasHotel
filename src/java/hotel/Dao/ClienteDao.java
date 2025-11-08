//clase Dao
package hotel.Dao;

import hotel.conexion.ConexcionDb;

import hotel.vo.ClienteVo;
import hotel.vo.HabitacionesVo;
import hotel.vo.ReservasVo;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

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
    
    public ClienteVo findById(int idCliente){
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
        }finally {
            // Cerrar recursos
            try {
                if (rs != null) rs.close();
                if (ps != null) ps.close();
                if (con != null) con.close();
            } catch (Exception ex) {
                ex.printStackTrace();
            }
        return cliente;
    }
}
    
    //ALL CLIENTES
    public List<ClienteVo> findAll() {
        List<ClienteVo> lista = new ArrayList<>();
        
        try {
            con = ConexcionDb.MySQL();
             ps = con.prepareStatement("SELECT * FROM clientes");
            rs=ps.executeQuery();
            while(rs.next()){
                 ClienteVo cliente = new ClienteVo();
                cliente.setIdCliente(rs.getInt("idCliente"));
                cliente.setNombreCliente(rs.getString("nombreCliente"));
                cliente.setContacto(rs.getInt("contacto"));
                cliente.setDireccion(rs.getString("direccion"));
                lista.add(cliente);
          

                
            }
                    
        } catch (Exception e) {
            e.printStackTrace();
        }finally {
            try {
                if (rs != null) rs.close();
                if (ps != null) ps.close();
                if (con != null) con.close();
            } catch (Exception e) {
                e.printStackTrace();
            }
        return lista;
    }
}
    
    
    
}