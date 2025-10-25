package org.country;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@SpringBootApplication
@EntityScan(basePackages = "org.country.entities")
@EnableJpaRepositories(basePackages = "org.country.repository")
public class FetchApplication {
    public static void main(String[] args) {
        SpringApplication.run(FetchApplication.class, args);
    }
}