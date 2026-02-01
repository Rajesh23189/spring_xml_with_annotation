package com.telusko.main.services;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.stereotype.Service;

@Configuration
public class Config {
    public Config() {
        System.out.println("Config Bean Created");
    }

    @Bean
    public Password cretePasswordBean()
    {
        return new Password("Rajesh@721211");
    }
}
