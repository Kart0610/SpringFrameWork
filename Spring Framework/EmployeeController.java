package com.example.controller;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.example.repository.EmployeeRepository;
import com.model.Employee;

@RestController
@RequestMapping("/api")
public class EmployeeRestController {

    @Autowired
    private EmployeeRepository employeeRepository;

    @PostMapping("/save")
    public Employee saveEmployee(@RequestBody Employee employee) {
        return employeeRepository.save(employee);
    }

    @GetMapping("/displayAll")
    public List<Employee> getAllEmployees() {
        return employeeRepository.findAll();
    }

   @GetMapping("/display/employee/{id}")
public ResponseEntity<?> getEmployeeById(@PathVariable String id) {
    Employee employee = employeeRepository.findById(id).orElse(null);
    if (employee == null) {
        return ResponseEntity.status(HttpStatus.NOT_FOUND)
                             .body(Map.of("message", "Employee not found"));
    }
    return ResponseEntity.ok(employee);
}
}