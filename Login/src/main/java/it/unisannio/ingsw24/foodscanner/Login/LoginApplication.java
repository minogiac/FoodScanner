package it.unisannio.ingsw24.foodscanner.Login;

import jakarta.ws.rs.ApplicationPath;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.mongo.MongoAutoConfiguration;

@ApplicationPath("/rest")
@SpringBootApplication(exclude = {MongoAutoConfiguration.class})
public class LoginApplication {
}
