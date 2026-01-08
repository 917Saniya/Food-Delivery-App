package com.foodapp.config;

import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

@Configuration
@ComponentScan(basePackages = "com.foodapp")
public class AppConfig {
    // No @Bean methods here!
    // Spring will automatically detect all @Controller, @Service, @Repository, @Component classes
}