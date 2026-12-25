package org.example.ecomorderservice.client.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import feign.Logger;


@Configuration
public class FeignConfig {
    // this configuration will be applied to all feign clients present in our application

    @Bean  // overridden bean of Logger.Level
    public Logger.Level feignLoggerLevel(){
        return Logger.Level.FULL;
    }
}
