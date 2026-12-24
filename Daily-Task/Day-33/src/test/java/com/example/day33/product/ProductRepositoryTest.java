package com.example.day33.product;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.jdbc.AutoConfigureTestDatabase;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.boot.testcontainers.service.connection.ServiceConnection;
import org.testcontainers.junit.jupiter.Container;
import org.testcontainers.junit.jupiter.Testcontainers;
import org.testcontainers.containers.MySQLContainer;

import java.math.BigDecimal;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
@AutoConfigureTestDatabase(replace = AutoConfigureTestDatabase.Replace.NONE)
@Testcontainers(disabledWithoutDocker = true)
class ProductRepositoryTest {
    @Container
    @ServiceConnection
    static final MySQLContainer<?> mysql = new MySQLContainer<>("mysql:8.4");

    @Autowired
    private ProductRepository productRepository;

    @Test
    void save_storesAndLoadsProductFromMySql() {
        Product saved = productRepository.save(new Product("Notebook", new BigDecimal("12.50")));

        Product loaded = productRepository.findById(saved.getId()).orElseThrow();

        assertThat(loaded.getName()).isEqualTo("Notebook");
        assertThat(loaded.getPrice()).isEqualByComparingTo("12.50");
    }
}
