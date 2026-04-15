package org.example;

import org.example.service.OrderFoodService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class Main {
    @Autowired
   private OrderFoodService orderFoodService;

    public static void main(String[] args) {
        SpringApplication.run(Main.class, args);
    }

    @Bean
    CommandLineRunner run() {
        return args -> {
            try {
                orderFoodService.oderFood("Huy", "thịt", 10.0);
            } catch (Exception e) {
                System.out.println("Lỗi: " + e.getMessage());
            }
        };
    }
}