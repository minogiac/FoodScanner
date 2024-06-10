package it.unisannio.ingsw24.foodscanner.Rating;

import it.unisannio.ingsw24.foodscanner.Rating.presentation.RatingService;
import jakarta.ws.rs.ApplicationPath;
import org.glassfish.jersey.server.ResourceConfig;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.mongo.MongoAutoConfiguration;

@ApplicationPath("/rest")
@SpringBootApplication(exclude = {MongoAutoConfiguration.class})

public class RatingApplication extends ResourceConfig {

    public static void main(String[] args) {
        SpringApplication.run(RatingApplication.class, args);
    }

    public RatingApplication() {
        register(RatingService.class);
    }
}