/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package WebHotel.ws;

import hotel.Dao.ClienteDao;
import hotel.Dao.HabitacionesDao;
import hotel.Dao.ReservasDao;
import hotel.vo.ReservasVo;
import java.util.Collection;
import javax.ws.rs.core.Context;
import javax.ws.rs.core.UriInfo;
import javax.ws.rs.Consumes;
import javax.ws.rs.Produces;
import javax.ws.rs.GET;
import javax.ws.rs.Path;
import javax.ws.rs.PUT;
import javax.ws.rs.core.MediaType;
import javax.ws.rs.core.Response;

/**
 * REST Web Service
 *
 * @author jusca
 */
@Path("reservas")
public class ReservasRest {

    @Context
    private UriInfo context;

    private ReservasDao reservasDao = new ReservasDao();
    private ClienteDao clienteDao = new ClienteDao();
    private HabitacionesDao habitacionesDao = new HabitacionesDao();
    public ReservasRest() {
    }

    @Path("/agregar")
    @PUT
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public Response agregar(ReservasVo reservas){
        reservasDao.insert(reservas);
        return Response.ok().entity(reservas).build();
    }
   
    @Path("/listar")
    @GET
    @Produces(MediaType.APPLICATION_JSON)
    public Collection<ReservasVo> listar(){
        return reservasDao.findAll();
    }
    
    
    
    
    
    
    
    
    
    @GET
    @Produces(javax.ws.rs.core.MediaType.APPLICATION_JSON)
    public String getJson() {
        //TODO return proper representation object
        throw new UnsupportedOperationException();
    }

    /**
     * PUT method for updating or creating an instance of ReservasRest
     * @param content representation for the resource
     */
    @PUT
    @Consumes(javax.ws.rs.core.MediaType.APPLICATION_JSON)
    public void putJson(String content) {
    }
}
