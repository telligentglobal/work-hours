package com.telligent.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;

@Configuration
public class AppConfig {

    @Bean
    @Profile("dev")
    public String devBean() {
        System.out.println("**** Dev profile active *****");
        return "Development Bean";
    }

    @Bean
    @Profile("qa")
    public String qaBean() {
        System.out.println("**** QA profile active ****");
        return "Production Bean";
    }

    @Bean
    @Profile("prod")
    public String prodBean() {
        System.out.println("**** Prod profile active ****");
        return "Production Bean";
    }


}
