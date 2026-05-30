package org.example.autoservice;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cache.annotation.EnableCaching;

@EnableCaching
@SpringBootApplication
public class AutoserviceApplication {

    public static void main(String[] args) {
        SpringApplication.run(AutoserviceApplication.class, args);
    }
}