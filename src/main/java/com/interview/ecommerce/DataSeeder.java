package com.interview.ecommerce;

import java.math.BigDecimal;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.interview.ecommerce.entity.Product;
import com.interview.ecommerce.entity.ProductCategory;
import com.interview.ecommerce.entity.User;
import com.interview.ecommerce.repository.ProductCategoryRepository;
import com.interview.ecommerce.repository.ProductRepository;
import com.interview.ecommerce.repository.UserRepository;

@Configuration
public class DataSeeder {

    @Bean
    CommandLineRunner initDatabase(UserRepository userRepository, 
                                   ProductCategoryRepository categoryRepository,
                                   ProductRepository productRepository) {
        return args -> {
            // Create Users
            User u1 = new User();
            u1.setUserId("U001");
            u1.setUsername("Alice");
            userRepository.save(u1);

            User u2 = new User();
            u2.setUserId("U002");
            u2.setUsername("Bob");
            userRepository.save(u2);

            // Create Categories
            ProductCategory c1 = new ProductCategory();
            c1.setCategoryName("Electronics");
            c1.setTaxRate(new BigDecimal("0.05")); // 5%
            categoryRepository.save(c1);

            ProductCategory c2 = new ProductCategory();
            c2.setCategoryName("Books");
            c2.setTaxRate(BigDecimal.ZERO); // Tax free
            categoryRepository.save(c2);

            // Create Products
            Product p1 = new Product();
            p1.setProductCategory(c1);
            p1.setUnitPrice(new BigDecimal("100.0"));
            productRepository.save(p1);

            Product p2 = new Product();
            p2.setProductCategory(c2);
            p2.setUnitPrice(new BigDecimal("20.0"));
            productRepository.save(p2);

            System.out.println("Sample data initialized.");
        };
    }
}
