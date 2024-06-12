package it.unisannio.ingsw24.foodscanner.Login;

import it.unisannio.ingsw24.foodscanner.restaurant.presentation.RestaurantService;
import jakarta.ws.rs.ApplicationPath;
import org.glassfish.jersey.server.ResourceConfig;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.mongo.MongoAutoConfiguration;
import org.springframework.boot.autoconfigure.security.servlet.SecurityAutoConfiguration;

@ApplicationPath("/rest")
@SpringBootApplication(exclude = {MongoAutoConfiguration.class, SecurityAutoConfiguration.class})
public class LoginApplication extends ResourceConfig {

    public static void main(String[] args) {
        SpringApplication.run(LoginApplication.class, args);
    }

    public LoginApplication(){
        register(RestaurantService.class);
    }
}