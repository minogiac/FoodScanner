package it.unisannio.ingsw24.foodscanner;


import it.unisannio.ingsw24.foodscanner.presentation.LoginService;
import jakarta.ws.rs.ApplicationPath;
import org.glassfish.jersey.server.ResourceConfig;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@ApplicationPath("workshop")
@SpringBootApplication
public class LoginApplication extends ResourceConfig {

    //commento
    //commento giacomo
    public static void main(String[] args) {
        SpringApplication.run(LoginApplication.class, args);
    }
    public LoginApplication(){
        register(LoginService.class);
    }
}
