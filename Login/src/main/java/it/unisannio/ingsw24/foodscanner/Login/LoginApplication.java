package it.unisannio.ingsw24.foodscanner.Login;

import it.unisannio.ingsw24.foodscanner.restaurant.presentation.HelloService;
import it.unisannio.ingsw24.foodscanner.restaurant.presentation.RestaurantService;
import jakarta.ws.rs.ApplicationPath;
import org.glassfish.jersey.server.ResourceConfig;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.mongo.MongoAutoConfiguration;

@ApplicationPath("/rest")
@SpringBootApplication(exclude = {MongoAutoConfiguration.class})
public class LoginApplication extends ResourceConfig {

    public static void main(String[] args) {
        SpringApplication.run(LoginApplication.class, args);
    }

    public LoginApplication(){
        register(RestaurantService.class);
        register(HelloService.class);
    }
}