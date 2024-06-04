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

    @GET
    @Path("position/{position}")
    public Response getRestaurantsByPosition(@PathParam("position") String position){
        ArrayList <Restaurant> restaurants=logic.searchRestaurantByPosition(position);
        return Response.ok(restaurants).build();
    }

    @GET
    @Path("position/{position}/item/{item}")
    public Response getRestaurantsByItem(@PathParam("position") String position,@PathParam("item") String item){
        ArrayList<Restaurant> restaurants= logic.searchRestaurantByItem(position, item);
        return Response.ok(restaurants).build();
    }

}
