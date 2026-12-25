package org.example.ecomorderservice.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestTemplate;

@Configuration
public class RestTemplateConfig {

    @Bean    // this is how we inject other classes as bean inside our application using configuration and bean.
    public RestTemplate restTemplate(){
        return new RestTemplate();
    }
}
