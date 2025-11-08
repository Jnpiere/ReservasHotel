
package WebHotel.ws;

import hotel.Dao.ClienteDao;
import hotel.Dao.HabitacionesDao;
import hotel.Dao.ReservasDao;
import hotel.vo.ClienteVo;
import hotel.vo.HabitacionesVo;
import hotel.vo.ReservasVo;
import java.util.Collection;
import java.util.List;
import java.util.Set;
import javax.ws.rs.core.Context;
import javax.ws.rs.core.UriInfo;
import javax.ws.rs.Consumes;
import javax.ws.rs.Produces;
import javax.ws.rs.GET;
import javax.ws.rs.Path;
import javax.ws.rs.PUT;
import javax.ws.rs.PathParam;
import javax.ws.rs.core.MediaType;
import javax.ws.rs.core.Response;

/**
 * REST Web Service
 *
 * @author jusca
 */
@Path("/reservas")
@Produces(MediaType.APPLICATION_JSON)//anotacion envia la respuesta json al cliente 
@Consumes(MediaType.APPLICATION_JSON)//anotacion recibe tipo de contenido json que el servidor espera recibir del cliente.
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
   
    public Response agregar(ReservasVo reservas){
        reservasDao.insert(reservas);
        return Response.ok().entity(reservas).build();
    }
   
    @Path("/listar")
    @GET
    
    public Collection<ReservasVo> listar(){
        return reservasDao.findAll();
    }
    
    @Path("/cliente/{idCliente}")
    @GET
   
    public Response obtenerClientePorId(@PathParam("idCliente") int idCliente) {
        ClienteVo cliente = clienteDao.findById(idCliente);
        
        if(cliente != null){
            return Response.ok(cliente).build();//HTTP 200 OK
        }else{
            return Response.status(Response.Status.NOT_FOUND)
                    .entity("cliente id "+ idCliente + " no encontrado")
                    .build();
        }
    }
    
    
    @GET
    @Path("/clientes")  // <-- se cambió a plural para diferenciarlo claramente
  
    public List<ClienteVo> obtenerTodosLosClientes() {
         return clienteDao.findAll();
    }
    
     @GET
     @Path("/habitaciones")
     public Set<HabitacionesVo> obtenerTodasHabitaciones(){
         return habitacionesDao.findAll();
     }
    
    @GET
    @Path("/habitacionDisponibles")
    public List<HabitacionesVo> habitacionDisponible(){
        return habitacionesDao.habitacionDisponible();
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
