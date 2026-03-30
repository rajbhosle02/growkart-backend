package com.example.GrowKart;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;

@EnableJpaAuditing
@SpringBootApplication

public class GrowKartApplication {

    public static void main(String[] args) {
    	
        SpringApplication.run(GrowKartApplication.class, args);
   
    }
    
}
