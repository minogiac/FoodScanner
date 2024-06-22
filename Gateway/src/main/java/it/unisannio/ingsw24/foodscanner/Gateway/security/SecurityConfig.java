package it.unisannio.ingsw24.foodscanner.Gateway.security;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.builders.AuthenticationManagerBuilder;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;


@Configuration //Annotazioni utili a Spring per capire che questa è una classe di configurazione
@EnableWebSecurity
@EnableMethodSecurity(prePostEnabled = true, jsr250Enabled = true, proxyTargetClass = true)
public class SecurityConfig {

    private final MongoAuthUserDetailService userDetailsService;

    @Autowired
    private MyBasicAuthenticationEntryPoint authenticationEntryPoint;


    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
//        http.httpBasic(Customizer.withDefaults());
        http.csrf(csrf -> csrf.disable());
        /*
         * No authentication needed
         * */
//        http.authorizeHttpRequests().anyRequest().permitAll();

        /*
         * All request must be authenticated
         * */
//        http.authorizeHttpRequests().anyRequest().authenticated().and().httpBasic();
//        http.authorizeHttpRequests().anyRequest().authenticated().and().httpBasic().authenticationEntryPoint(authenticationEntryPoint);


        /*
         * Path matching based security
         * */
        http.authorizeHttpRequests().requestMatchers("gateway/user/**","user","user/**","gateway/user","favicon.ico/**","index.html","css/**","html/**","images/**","js/**","login.html","static/**","RegistrationJS.js").permitAll()
                .anyRequest().authenticated()
                .and()
                .httpBasic().authenticationEntryPoint(authenticationEntryPoint);


        return http.build();
    }


    public SecurityConfig(MongoAuthUserDetailService userDetailsService) {

        this.userDetailsService = userDetailsService;
    }

    @Bean
    public AuthenticationManager customAuthenticationManager(HttpSecurity http) throws Exception {
        AuthenticationManagerBuilder authenticationManagerBuilder = http.getSharedObject(AuthenticationManagerBuilder.class);
        authenticationManagerBuilder.userDetailsService(userDetailsService)
                .passwordEncoder(passwordEncoder());
        return authenticationManagerBuilder.build();
    }


    @Bean
    public PasswordEncoder passwordEncoder() {
        return new PasswordEncoderPlain();
    }

}
