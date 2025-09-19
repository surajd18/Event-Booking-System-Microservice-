//package com.suraj.user_service.config;
//
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.context.annotation.Bean;
//import org.springframework.context.annotation.Configuration;
//import org.springframework.security.config.Customizer;
//import org.springframework.security.config.annotation.web.builders.HttpSecurity;
//import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
//import org.springframework.security.config.http.SessionCreationPolicy;
//import org.springframework.security.web.SecurityFilterChain;
//import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
//
//@Configuration
//@EnableWebSecurity
//public class SecutiryConfig {
//
//    @Autowired
//    private FirebaseFilter firebaseFilter;
//
//    @Bean
//    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
//
//        System.out.println("In Security config of user");
//        http.csrf(customizer->customizer.disable());
//        http.authorizeHttpRequests(request-> request.requestMatchers("/user/register","/user/login").permitAll()
//                .anyRequest().authenticated());
////        http.httpBasic(Customizer.withDefaults());
//        http.sessionManagement(session->session.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
//                .addFilterBefore(firebaseFilter, UsernamePasswordAuthenticationFilter.class);
//        return http.build();
//    }
//}
