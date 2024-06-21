package it.unisannio.ingsw24.foodscanner.Gateway;

import it.unisannio.ingsw24.foodscanner.Gateway.presentation.GatewayService;
import it.unisannio.ingsw24.foodscanner.Gateway.presentation.RegistrationService;
import jakarta.ws.rs.ApplicationPath;
import org.glassfish.jersey.server.ResourceConfig;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.mongo.MongoAutoConfiguration;
import org.springframework.boot.autoconfigure.security.servlet.SecurityAutoConfiguration;

@ApplicationPath("/gateway")
@SpringBootApplication(exclude = {MongoAutoConfiguration.class, SecurityAutoConfiguration.class})
public class GatewayApplication extends ResourceConfig {

    public static void main(String[] args) {
        SpringApplication.run(GatewayApplication.class, args);
    }

    public GatewayApplication(){
        register(GatewayService.class);
        register(RegistrationService.class);
    }
}