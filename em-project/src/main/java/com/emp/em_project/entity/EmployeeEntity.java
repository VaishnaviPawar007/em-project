package com.emp.em_project.entity;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name="EmployeeEntity")
public class EmployeeEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String phone;
    private String email;
}
