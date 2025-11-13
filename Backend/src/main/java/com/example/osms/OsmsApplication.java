package com.example.osms;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class OsmsApplication {
    public static void main(String[] args) {
        SpringApplication.run(OsmsApplication.class, args);
        System.out.println("✅ Online Student Management System is running...");
    }
}
