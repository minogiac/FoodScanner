package it.unisannio.ingsw24.restaurant.presentation;

import it.unisannio.ingsw24.foodscanner.Entities.*;
import it.unisannio.ingsw24.restaurant.logic.RestaurantLogic;
import it.unisannio.ingsw24.restaurant.logic.RestaurantLogicImpl;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.core.UriBuilder;

import java.net.URI;
import java.util.ArrayList;

@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
@Path("/")
public class RestaurantService {
    RestaurantLogic logic;

    public RestaurantService(){
        logic=new RestaurantLogicImpl();
    }

    @GET
    public Response getAllRestaurants(){
        ArrayList <Restaurant> restaurants=logic.getAllRestaurants();
        return Response.ok(restaurants).build();
    }

}
