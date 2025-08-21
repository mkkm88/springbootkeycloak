package com.keycloak;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
import org.springframework.security.config.annotation.method.configuration.EnableGlobalMethodSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

@SpringBootApplication
@ComponentScan({"com.keycloak.controller" , "com.keycloak.service" , "com.keycloak.security", "com.keycloak.repo"})
@EntityScan("com.keycloak.entity")
@EnableJpaRepositories("com.keycloak.repo")
@EnableGlobalMethodSecurity(prePostEnabled = true)
public class StudentAppApplication {

    BCryptPasswordEncoder bCryptPasswordEncoder = new BCryptPasswordEncoder();
    String password1 = bCryptPasswordEncoder.encode("john123");
    String password2 = bCryptPasswordEncoder.encode("sachin123");

    public static void main(String[] args) {
        SpringApplication.run(StudentAppApplication.class, args);
    }

}
