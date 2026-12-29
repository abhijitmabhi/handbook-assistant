package com.ama.handbookassistant;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.ConfigurationPropertiesScan;

@SpringBootApplication
@ConfigurationPropertiesScan
public class HandbookAssistantApplication {

    public static void main(String[] args) {
        SpringApplication.run(HandbookAssistantApplication.class, args);
    }

}
