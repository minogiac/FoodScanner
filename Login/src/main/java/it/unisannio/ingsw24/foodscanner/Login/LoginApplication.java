package it.unisannio.ingsw24.foodscanner.Login;


import it.unisannio.ingsw24.foodscanner.Login.presentation.LoginService;
import org.glassfish.jersey.server.ResourceConfig;
import org.glassfish.jersey.server.filter.RolesAllowedDynamicFeature;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.mongo.MongoAutoConfiguration;


@SpringBootApplication(exclude = {MongoAutoConfiguration.class})
public class LoginApplication extends ResourceConfig {

    public static void main(String[] args) {
        SpringApplication.run(LoginApplication.class, args);
    }

    public LoginApplication(){
//        register(Endpoint.class);
//        setProperties(Collections.singletonMap("jersey.config.server.response.setStatusOverSendError", true));
        register(RolesAllowedDynamicFeature.class);

        register(LoginService.class);

    }
}
