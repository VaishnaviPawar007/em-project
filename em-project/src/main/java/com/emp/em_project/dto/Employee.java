package com.emp.em_project.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor   // to use constructor
@AllArgsConstructor   //to use all argument construct
public class Employee {
    //we want to recieve this type of data from user and store it in DB
    private Long id;
    private String name;
    private String phone;
    private String email;
}


