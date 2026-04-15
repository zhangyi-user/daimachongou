package com.example.personnel.backend;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
@MapperScan("com.example.personnel.backend.mapper")
public class PersonnelBackendApplication {
    public static void main(String[] args) {
        SpringApplication.run(PersonnelBackendApplication.class, args);
    }
}
