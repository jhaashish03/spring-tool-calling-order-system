package com.practice.springtoolcallingpractice;

import com.practice.springtoolcallingpractice.entities.Product;
import com.practice.springtoolcallingpractice.repository.ProductRepository;
import com.practice.springtoolcallingpractice.service.OrderService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;

import java.util.List;

@SpringBootApplication@EnableJpaAuditing
public class SpringToolCallingPracticeApplication {

	public static void main(String[] args) {
		SpringApplication.run(SpringToolCallingPracticeApplication.class, args);
	}

  @Bean
  CommandLineRunner init(ProductRepository productRepository) {
    return args -> {
      productRepository.saveAll(List.of(
          new Product(null, "Wireless Mouse",          19.99, 150),
          new Product(null, "Mechanical Keyboard",     89.50, 75),
          new Product(null, "27\" 4K Monitor",        329.00, 40),
          new Product(null, "USB-C Docking Station",   99.99, 60),
          new Product(null, "Noise Cancelling Headset",149.90, 55),
          new Product(null, "External SSD 1TB",       119.00, 80),
          new Product(null, "Laptop Stand",            29.99, 120),
          new Product(null, "Webcam 1080p",            49.50, 90),
          new Product(null, "Portable Charger 20k mAh",39.99, 110),
          new Product(null, "Bluetooth Speaker",       59.99, 70)
      ));
    };
  }

}
