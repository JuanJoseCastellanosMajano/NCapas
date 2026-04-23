package com.example.labo1;

import com.example.labo1.services.ProductoService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class Labo1Application {

    public static void main(String[] args) {
        SpringApplication.run(Labo1Application.class, args);
    }


    @Bean
    public CommandLineRunner run(ProductoService productService) {

        return args -> {

            System.out.println("=== INICIANDO APP ===");
            productService.getAllProducts().forEach(p ->
                    System.out.println(p.getNombre() + " - $" + p.getPrecio())
            );
        };
    }
}
