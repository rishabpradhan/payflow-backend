package com.config;

import org.springframework.boot.persistence.autoconfigure.EntityScan;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@Configuration(proxyBeanMethods = false)
@EnableJpaRepositories(
        basePackages = DataConfig.BASE_PACKAGES,
        enableDefaultTransactions = true
)
@EntityScan(
        basePackages = DataConfig.BASE_PACKAGES
)
@ComponentScan(
        basePackages = DataConfig.BASE_PACKAGES
)
public class DataConfig {

    public static final String BASE_PACKAGES = "com";
}
