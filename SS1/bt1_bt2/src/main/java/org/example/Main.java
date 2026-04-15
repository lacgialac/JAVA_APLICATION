package org.example;

import org.example.service.RechargeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class Main {

    @Autowired
    private RechargeService rechargeService;

    public static void main(String[] args) {
        SpringApplication.run(Main.class, args);
    }

    // chạy thử
    @Autowired
    public void run() {
        rechargeService.processRecharge("Huy", 100000);
    }
}