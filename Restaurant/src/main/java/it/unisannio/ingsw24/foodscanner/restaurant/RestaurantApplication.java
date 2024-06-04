package it.unisannio.ingsw24.foodscanner.restaurant;

import it.unisannio.ingsw24.foodscanner.restaurant.presentation.RestaurantService;
import jakarta.ws.rs.ApplicationPath;
import org.glassfish.jersey.server.ResourceConfig;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@ApplicationPath("restaurants")
@SpringBootApplication
public class RestaurantApplication extends ResourceConfig {

    public static void main(String[] args) {
        SpringApplication.run(RestaurantApplication.class, args);
    }
    public RestaurantApplication(){
        register(RestaurantService.class);
    }
}
