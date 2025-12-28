package com.emp.em_project.controller;

import com.emp.em_project.service.EmService;
import com.emp.em_project.dto.Employee;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class EmController {

    //List<Employee> employees= new ArrayList<>();

   //EmService employeeService = new EmployeeServiceImpl();

    //Dependency injection
   @Autowired
    EmService employeeService;

    @GetMapping("employees")   //It will read the employee details
    public List<Employee> getAllEmployees(){    //Return type is list of objects of Employee class

/*        We do not need to write this code while using lambok.data

    Employee emp=new Employee();
        emp.setName("Vaishnavi");
        employees.add(null);
        employees.add(emp);
 */
        return employeeService.readEmployees();
    }

    @GetMapping("employees/{id}")   //It will read the employee details
    public Employee getEmployeeById(@PathVariable Long id){
        return employeeService.readEmployee(id);
    }

    @PostMapping("employees")
    public String createEmployee(@RequestBody Employee employee){

        //employees.add(employee);
        return employeeService.createEmployee(employee);

    }

    @DeleteMapping("employees/{id}")
    public String deleteEmployee(@PathVariable Long id){
        if(employeeService.deleteEmployee(id))
            return "Delete Successfully";
        return "Not Found";

    }

    @PutMapping("employees/{id}")
    public String putMethod(@PathVariable Long id,@RequestBody Employee employee){

        return employeeService.updateEmployee(id, employee);
    }


}
