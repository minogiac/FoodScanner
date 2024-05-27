package it.unisannio.ingsw24.foodscanner.Registration;

import it.unisannio.ingsw24.foodscanner.Registration.presentation.RegistrationService;
import jakarta.ws.rs.ApplicationPath;
import org.glassfish.jersey.server.ResourceConfig;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
@ApplicationPath("registration")

public class RegistrationApplication extends ResourceConfig {

    public static void main(String[] args) {
        SpringApplication.run(RegistrationApplication.class, args);
    }

    public RegistrationApplication() {
        register(RegistrationService.class);
    }
}