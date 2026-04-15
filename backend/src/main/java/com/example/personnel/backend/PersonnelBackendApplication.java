package com.example.personnel.backend;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * 人员管理系统后端应用启动类
 * Spring Boot + MyBatis 架构
 *
 * @author example
 * @since 1.0.0
 */
@SpringBootApplication
@MapperScan("com.example.personnel.backend.mapper")
public class PersonnelBackendApplication {

    public static void main(String[] args) {
        SpringApplication.run(PersonnelBackendApplication.class, args);
    }
}
