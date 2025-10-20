package org.example.simplewebapp;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.RequestMapping;

@SpringBootApplication
@CrossOrigin(origins = "http://localhost:5173")
@EntityScan(basePackages = "org.example.simplewebapp.model")
public class SimpleWebAppApplication {
    public static void main(String[] args) {
        SpringApplication.run(SimpleWebAppApplication.class, args);
    }
}
