package com.example.personnel.backend.entity;

import lombok.Data;
import java.time.LocalDateTime;

@Data
public class Person {
    private Long id;
    private String name;
    private String gender;
    private String email;
    private String phone;
    private String department;
    private String position;
    private String address;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
