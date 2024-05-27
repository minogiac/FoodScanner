package it.unisannio.ingsw24.UserHandler;


import it.unisannio.ingsw24.UserHandler.presentation.AccessService;
import jakarta.ws.rs.ApplicationPath;
import org.glassfish.jersey.server.ResourceConfig;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@ApplicationPath("access")
@SpringBootApplication
public class AccessApplication extends ResourceConfig {

    public static void main(String[] args){
        SpringApplication.run(AccessApplication.class, args);
    }

    public AccessApplication(){
        register(AccessService.class);
    }
}