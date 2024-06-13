package it.unisannio.ingsw24.foodscanner.registration;

import it.unisannio.ingsw24.foodscanner.registration.presentation.RegistrationService;
import jakarta.ws.rs.ApplicationPath;
import org.glassfish.jersey.server.ResourceConfig;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@ApplicationPath("/registration")
@SpringBootApplication(exclude = {org.springframework.boot.autoconfigure.mongo.MongoAutoConfiguration.class})
public class RegistrationApplication extends ResourceConfig {

    public static void main(String[] args) {
        SpringApplication.run(RegistrationApplication.class, args);
    }
    public RegistrationApplication(){register(RegistrationService.class);
    }
}
