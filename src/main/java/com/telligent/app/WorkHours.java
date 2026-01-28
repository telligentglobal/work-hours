package com.telligent.app;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication
@EnableScheduling
public class WorkHours {
    public static void main(String[] args) {
        SpringApplication.run(WorkHours.class, args);
        System.out.println("*****Starting Work Hours Application ****");
    }
}