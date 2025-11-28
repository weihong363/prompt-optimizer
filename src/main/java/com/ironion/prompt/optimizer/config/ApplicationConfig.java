package com.ironion.prompt.optimizer.config;

import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

@Configuration
@ComponentScan(basePackages = {"com.ironion.prompt.optimizer", "com.ironion.prompt.optimizer.grpc"})
public class ApplicationConfig {
    
}