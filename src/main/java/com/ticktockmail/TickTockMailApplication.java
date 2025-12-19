package com.ticktockmail;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication
@EnableScheduling
public class TickTockMailApplication {

    public static void main(String[] args) {
        SpringApplication.run(TickTockMailApplication.class, args);
    }
}

