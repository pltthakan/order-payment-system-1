package com.hakan.orderpayment.productservice.config;

import com.hakan.orderpayment.productservice.domain.Product;
import com.hakan.orderpayment.productservice.repository.ProductRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.math.BigDecimal;

@Configuration
public class ProductDataInitializer {
    @Bean
    CommandLineRunner seedProducts(ProductRepository repository) {
        return args -> {
            if (repository.count() > 0) return;
            create(repository, "Mechanical Keyboard", "Developer friendly keyboard", "2499.90");
            create(repository, "Wireless Mouse", "Low latency wireless mouse", "899.90");
            create(repository, "USB-C Dock", "Multi-port laptop dock", "3299.90");
        };
    }

    private void create(ProductRepository repository, String name, String description, String price) {
        Product p = new Product();
        p.setName(name);
        p.setDescription(description);
        p.setPrice(new BigDecimal(price));
        p.setActive(true);
        repository.save(p);
    }
}
