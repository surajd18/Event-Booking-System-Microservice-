package com.suraj.API_Gateway.config;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.web.server.SecurityWebFiltersOrder;
import org.springframework.security.config.web.server.ServerHttpSecurity;
import org.springframework.security.web.server.SecurityWebFilterChain;

@Configuration
public class SecurityConfig {

    @Autowired
    private  FirebaseFilter firebaseFilter;
    @Bean
    public SecurityWebFilterChain securityWebFilterChain(ServerHttpSecurity http) {
        System.out.println("In Security config");
        return http
                .csrf(ServerHttpSecurity.CsrfSpec::disable) // disable CSRF
                .formLogin(ServerHttpSecurity.FormLoginSpec::disable)
                .authorizeExchange(exchange -> exchange
                        .pathMatchers("/user-service/user/register", "/user-service/user/login").permitAll() // public endpoints
                        .anyExchange().authenticated() // all others require auth
                )
                .addFilterAt(firebaseFilter, SecurityWebFiltersOrder.AUTHENTICATION)
                .build();
    }
}
