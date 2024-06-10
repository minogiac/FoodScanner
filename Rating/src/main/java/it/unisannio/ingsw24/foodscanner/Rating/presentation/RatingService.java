package it.unisannio.ingsw24.foodscanner.Rating.presentation;

import it.unisannio.ingsw24.foodscanner.Entities.Restaurant;
import it.unisannio.ingsw24.foodscanner.Entities.Rating;
import it.unisannio.ingsw24.foodscanner.Rating.logic.RatingLogic;
import it.unisannio.ingsw24.foodscanner.Rating.logic.RatingLogicImpl;
import jakarta.annotation.security.RolesAllowed;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

import java.util.ArrayList;
import java.util.Map;

@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
@Path("/rating")

public class RatingService {
    RatingLogic logic;

    public RatingService(){
        logic=new RatingLogicImpl();
    }

    @GET
    @QueryParam("{id}/{delivery}")
    public Response getRating(@QueryParam("id") int id, @QueryParam("delivery") String delivery){
        double rating=logic.getRating(id,delivery);
        return Response.ok(rating).build();
    }

    @PUT
    @QueryParam("{id}/{delivery}/{rating}")
    public Response updateRating(@QueryParam("id") int id, @QueryParam("delivery") String delivery, @QueryParam("rating") double rating){
        logic.updateRating(id,delivery,rating);
        return Response.ok().build();
    }

}
