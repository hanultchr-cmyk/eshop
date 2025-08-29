package com.example.simpleshop;

import com.example.simpleshop.product.domain.Product;
import com.example.simpleshop.product.infrastructure.ProductRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import java.math.BigDecimal;
import java.util.List;

@SpringBootApplication
public class SimpleshopApplication {

    public static void main(String[] args) {
        SpringApplication.run(SimpleshopApplication.class, args);
    }

}
