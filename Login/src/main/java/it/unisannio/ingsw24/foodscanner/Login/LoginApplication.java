package it.unisannio.ingsw24.foodscanner.Login;

import it.unisannio.ingsw24.foodscanner.Login.presentation.LoginService;
import jakarta.ws.rs.ApplicationPath;
import org.glassfish.jersey.server.ResourceConfig;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
@ApplicationPath("login")

    public class LoginApplication extends ResourceConfig {

    public static void main(String[] args) {
        SpringApplication.run(LoginApplication.class, args);
    }

    public LoginApplication() {
        register(LoginService.class);
    }
}
