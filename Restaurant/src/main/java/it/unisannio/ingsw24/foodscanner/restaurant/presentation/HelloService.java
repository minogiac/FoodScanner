package it.unisannio.ingsw24.foodscanner.restaurant.presentation;


import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
@Path("/hello")
public class HelloService {


    @GET
    public Response sayHello() {
        return Response.ok("Hello World!").build();
    }


}
