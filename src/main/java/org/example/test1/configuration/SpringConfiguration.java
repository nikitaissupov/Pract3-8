package org.example.test1.configuration;

import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;

@Configuration
public class SpringConfiguration {
    @Value("${spring.application.name}")
    private String nameApplication;

    @Value("${spring.application.version}")
    private String versionApplication;

    @PostConstruct
    public void initial() {
        System.out.println("\nData application:");
        System.out.println("Application name: " + this.nameApplication.toUpperCase());
        System.out.println("Application version: " + this.versionApplication.toUpperCase() + "\n");
    }
}
