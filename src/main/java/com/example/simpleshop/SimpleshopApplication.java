package com.example.simpleshop;

import com.example.simpleshop.domain.Product;
import com.example.simpleshop.domain.ProductRepository;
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

    // 애플리케이션 시작 시 샘플 데이터 로드
    @Bean
    CommandLineRunner initData(ProductRepository productRepository) {
        return args -> {
            productRepository.saveAll(List.of(
                    new Product("스프링 티셔츠", "의류", "SpringCorp", BigDecimal.valueOf(25000), 100),
                    new Product("자바 머그컵", "주방용품", "JavaKitchen", BigDecimal.valueOf(15000), 50),
                    new Product("데이터베이스 교재", "도서", "TechBooks", BigDecimal.valueOf(30000), 30),
                    new Product("노트북", "전자기기", "TechCompany", BigDecimal.valueOf(1200000), 10)
            ));
            System.out.println("샘플 상품 데이터가 초기화되었습니다.");
        };
    }
}
