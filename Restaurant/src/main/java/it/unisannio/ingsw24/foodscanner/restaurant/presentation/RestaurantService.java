package it.unisannio.ingsw24.foodscanner.restaurant.presentation;

import it.unisannio.ingsw24.foodscanner.Entities.Restaurant;
import it.unisannio.ingsw24.foodscanner.restaurant.logic.RestaurantLogic;
import it.unisannio.ingsw24.foodscanner.restaurant.logic.RestaurantLogicImpl;
import jakarta.annotation.security.RolesAllowed;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import org.springframework.context.annotation.Role;

import java.util.ArrayList;
import java.util.Map;

@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
@Path("/restaurants/")
public class RestaurantService {
    RestaurantLogic logic;

    public RestaurantService(){
        logic=new RestaurantLogicImpl();
    }

    @GET
    public Response getAllRestaurants(){
        System.out.println("SONO ENTRATO \n \n \n");
        Map<Restaurant,Integer> restaurants=logic.bindRestaurantTime(logic.getAllRestaurants());
        return Response.ok(restaurants).build();
    }

    @GET
    @Path("{id}")
    public Response getRestaurant(@PathParam("id") int id){
        Restaurant restaurant=logic.getRestaurant(id);
        return Response.ok(restaurant).build();
    }

    @GET
    @Path("position/{position}")
    public Response getRestaurantsByPosition(@PathParam("position") String position){
        Map<Restaurant,Integer> restaurants=logic.bindRestaurantTime(logic.searchRestaurantByPosition(position));
        return Response.ok(restaurants).build();
    }

    @GET
    @Path("position/{position}/item/{item}")
    public Response getRestaurantsByItem(@PathParam("position") String position,@PathParam("item") String item){
        Map<Restaurant,Integer> restaurants=logic.bindRestaurantTime(logic.searchRestaurantByItem(position,item));
        return Response.ok(restaurants).build();
    }

    @GET
    @Path("position/{position}/item/{item}/time")
    public Response getRestaurantsByItemAndTime(@PathParam("position") String position,@PathParam("item") String item){
        Map<Restaurant,Integer> restaurants=logic.sortRestaurantsByTime(logic.bindRestaurantTime(logic.searchRestaurantByItem(position,item)));
        return Response.ok(restaurants).build();
    }

    @GET
    @Path("position/{position}/time")
    public Response getRestaurantsByPositionAndTime(@PathParam("position") String position){
        Map<Restaurant,Integer> restaurants=logic.sortRestaurantsByTime(logic.bindRestaurantTime(logic.searchRestaurantByPosition(position)));
        return Response.ok(restaurants).build();
    }

    @GET
    @Path("position/{position}/price")
    public Response getRestaurantsByPositionAndPrice(@PathParam("position") String position){
        Map<Restaurant,Integer> restaurants=logic.sortRestaurantsByPrice(logic.bindRestaurantTime(logic.searchRestaurantByPosition(position)));
        return Response.ok(restaurants).build();
    }

    @GET
    @Path("position/{position}/item/{item}/price")
    public Response getRestaurantsByItemAndPrice(@PathParam("position") String position,@PathParam("item") String item){
        Map<Restaurant,Integer> restaurants=logic.sortRestaurantsByPrice(logic.bindRestaurantTime(logic.searchRestaurantByItem(position,item)));
        return Response.ok(restaurants).build();
    }

}