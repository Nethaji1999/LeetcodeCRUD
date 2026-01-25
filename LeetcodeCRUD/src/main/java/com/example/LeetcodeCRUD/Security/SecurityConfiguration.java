package com.example.LeetcodeCRUD.Security;


import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;

import java.util.ArrayList;
import java.util.List;

@Configuration
public class SecurityConfiguration {

//    @Bean
//    public UserDetailsService userDetails(PasswordEncoder passwordEncoder){
//
//        UserDetails userDetails = User.builder().username("admin").password(passwordEncoder.encode("admin")).roles("ADMIN").build();
//        UserDetails userDetails1 = User.builder().username("user").password(passwordEncoder.encode("user")).roles("USER").build();
//        //List<UserDetails> userDetailsList = new ArrayList<>();
//        return new InMemoryUserDetailsManager(userDetails,userDetails1);
//    }

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http)throws Exception{
        http
                .csrf(csrf -> csrf.disable())

                .authorizeHttpRequests(auth -> auth

                        // ADMIN only
                        .requestMatchers(HttpMethod.POST,"/leetcode/user/create").hasRole("ADMIN")
                        .requestMatchers(HttpMethod.POST, "/api/leetcode/problems").hasRole("ADMIN")
                        .requestMatchers(HttpMethod.PUT, "/api/leetcode/problems/{id}").hasRole("ADMIN")
                        .requestMatchers(HttpMethod.DELETE, "/api/leetcode/problems/{id}").hasRole("ADMIN")


                        // USER + ADMIN
                        .requestMatchers(HttpMethod.GET, "/api/leetcode/problems").hasAnyRole("ADMIN", "USER")
                        .requestMatchers(HttpMethod.GET, "/api/leetcode/problem/paging").hasAnyRole("ADMIN", "USER")
                        .requestMatchers(HttpMethod.GET, "/api/leetcode/problems/{id}").hasAnyRole("ADMIN", "USER")
                        .requestMatchers(HttpMethod.GET, "/api/leetcode/problems/difficulty/{level}").hasAnyRole("ADMIN", "USER")


                        // everything else
                        .anyRequest().authenticated()
                )

                .httpBasic(Customizer.withDefaults());

        return http.build();
    }

    @Bean
    public PasswordEncoder getPasswordEncoder(){
        return new BCryptPasswordEncoder();
    }
}
