package com.emp.em_project.service;

import com.emp.em_project.dto.Employee;

import java.util.List;

public interface EmService {
    String createEmployee(Employee employee);
    List<Employee> readEmployees();
    boolean deleteEmployee(Long id);
    String updateEmployee(Long id, Employee employee);
    Employee readEmployee(Long id);
}