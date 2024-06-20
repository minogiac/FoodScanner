package it.unisannio.ingsw24.foodscanner.Gateway.presentation;


import it.unisannio.ingsw24.foodscanner.Entities.Rating;
import it.unisannio.ingsw24.foodscanner.Entities.Restaurant;
import it.unisannio.ingsw24.foodscanner.Gateway.logic.GatewayLogic;
import it.unisannio.ingsw24.foodscanner.Gateway.logic.GatewayLogicImpl;
import jakarta.annotation.security.RolesAllowed;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import org.springframework.context.annotation.Role;

import java.net.URI;
import java.net.URISyntaxException;
import java.util.ArrayList;
import java.util.Map;

@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
@Path("/restaurants")

    public class GatewayService {
    GatewayLogic logic;
    public GatewayService() {
        logic = new GatewayLogicImpl();
    }

    @GET
    @RolesAllowed("ROLE_USER")
    @Path("/{id}")
    public Response getRestaurant(@PathParam("id") int id) {
        Restaurant restaurant = logic.getRestaurant(id);
        String noRest="No restaurant found with id "+id;
        if(restaurant==null){
            return Response.ok(noRest).build();
        }
        return Response.ok(restaurant).build();
    }

    @GET
    @RolesAllowed("ROLE_USER")
    public Response getAllRestaurants() {
        Map<Restaurant, Integer> restaurants = logic.getAllRestaurants();
        String noRest="Non ci sono ristoranti che soddisfano i criteri di ricerca";
        if(restaurants.isEmpty()){
            return Response.ok(noRest).build();
        }
        return Response.ok(restaurants).build();
    }

    @GET
    @RolesAllowed("ROLE_USER")
    @Path("position/{position}")
    public Response getRestaurantsByPosition(@PathParam("position") String position){
        Map<Restaurant,Integer> restaurants=logic.getRestaurantsByPosition(position);
        String noRest="Non ci sono ristoranti che soddisfano i criteri di ricerca";
        if(restaurants.isEmpty()){
            System.out.println("No restaurants found");
            return Response.ok(noRest).build();
        }
        return Response.ok(restaurants).build();
    }

    @GET
    @RolesAllowed("ROLE_USER")
    @Path("position/{position}/item/{item}")
    public Response getRestaurantsByItem(@PathParam("position") String position,@PathParam("item") String item){
        Map<Restaurant,Integer> restaurants=logic.getRestaurantsByItem(position,item);
        return Response.ok(restaurants).build();
    }

    @GET
    @RolesAllowed("ROLE_USER")
    @Path("position/{position}/item/{item}/time")
    public Response getRestaurantsByItemAndTime(@PathParam("position") String position,@PathParam("item") String item){
        Map<Restaurant,Integer> restaurants=logic.getRestaurantsByItemAndTime(position,item);
        return Response.ok(restaurants).build();
    }

    @GET
    @RolesAllowed("ROLE_USER")
    @Path("position/{position}/time")
    public Response getRestaurantsByPositionAndTime(@PathParam("position") String position){
        Map<Restaurant,Integer> restaurants=logic.getRestaurantsByPositionAndTime(position);
        return Response.ok(restaurants).build();
    }

    @GET
    @RolesAllowed("ROLE_USER")
    @Path("position/{position}/item/{item}/price")
    public Response getRestaurantsByItemAndPrice(@PathParam("position") String position,@PathParam("item") String item){
        Map<Restaurant,Integer> restaurants=logic.getRestaurantsByItemAndPrice(position,item);
        return Response.ok(restaurants).build();
    }

    @GET
    @RolesAllowed("ROLE_USER")
    @Path("rating")
    public Response getRating(@QueryParam("id") int id, @QueryParam("delivery") String delivery) {
        Rating rating=logic.getRating(id,delivery);
        return Response.ok(rating).build();
    }

    @GET
    @RolesAllowed("ROLE_USER")
    @Path("login")
    public Response login() {
        try {
            URI indexUri = new URI("http://127.0.0.1:8080/index.html");
            return Response.seeOther(indexUri).build();
        } catch (URISyntaxException e) {
            e.printStackTrace();
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR).build();
        }
    }


}