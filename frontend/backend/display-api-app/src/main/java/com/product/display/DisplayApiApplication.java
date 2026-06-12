package com.product.display;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication(scanBasePackages = "com.product")
public class DisplayApiApplication {

    public static void main(String[] args) {
        SpringApplication.run(DisplayApiApplication.class, args);
    }
}
