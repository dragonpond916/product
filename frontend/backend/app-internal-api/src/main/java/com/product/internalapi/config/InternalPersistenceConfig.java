package com.product.internalapi.config;

import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@Configuration
@ComponentScan(basePackages = "com.product.database")
@EntityScan(basePackages = "com.product.database.entity")
@EnableJpaRepositories(basePackages = "com.product.database.repository")
public class InternalPersistenceConfig {
}
