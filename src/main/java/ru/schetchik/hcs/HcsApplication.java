package ru.schetchik.hcs;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
@OpenAPIDefinition
public class HcsApplication {

    public static void main(String[] args) {
        SpringApplication.run(HcsApplication.class, args);
    }

}
