package it.unisannio.ingsw24.foodscanner.registration.presentation;

import it.unisannio.ingsw24.foodscanner.registration.logic.RegistrationLogic;
import it.unisannio.ingsw24.foodscanner.registration.logic.RegistrationLogicImpl;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.core.UriBuilder;
import org.springframework.boot.autoconfigure.security.SecurityProperties;

import java.net.URI;

@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
@Path("/registration")
public class RegistrationService {

    RegistrationLogic logic;

    public RegistrationService() {
        logic = new RegistrationLogicImpl();
    }

    @POST
    public Response createUser(SecurityProperties.User user) {
        String username = logic.createUser(user);
        if (username != null) {
            URI uri = UriBuilder.fromPath("/users/{id}").build(username);
            return Response.created(uri).build();
        } else {
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR).build();
        }
    }

}
