package org.example;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class Main {

    public static void main(String[] args) {
        // Esta línea inicializa el servidor embebido (Tomcat) y levanta toda la arquitectura de Spring
        SpringApplication.run(Main.class, args);
    }
}