package com.jobportal.jobportalsystem;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.domain.EntityScan;

@SpringBootApplication
@EntityScan(basePackages = "com.jobportal.jobportalsystem.entity")
public class JobportalsystemApplication {

    public static void main(String[] args) {
        SpringApplication.run(JobportalsystemApplication.class, args);
    }

}