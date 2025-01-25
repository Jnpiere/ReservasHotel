/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package hotel.conexion;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 *
 * @author jusca
 */
public class ConexcionDb {
      

    public static  Connection MySQL(){
          Connection c = null;
            try {
             
                Class.forName("com.mysql.jdbc.Driver");
                c = DriverManager.getConnection("jdbc:mysql://localhost:3306/reservas_hotel","root","");
            } catch (Exception e) {
                System.err.println("Error: "+e);
            }
           return c;
    }
    
    public static void main(String[] args) {
        ConexcionDb con = new ConexcionDb();
        System.out.println("conectado ala bd");
    }
    /*
    public static Connection MySQL() throws ClassNotFoundException, SQLException {
        Class.forName("com.mysql.jdbc.Driver");
        Connection c=(Connection) DriverManager.getConnection
                                   ("jdbc:mysql://localhost:3306/reservas_hotel","root","");
        return c;
    }*/
}
