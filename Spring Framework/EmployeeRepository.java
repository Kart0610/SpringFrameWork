package com.example.repository;

import org.springframework.data.mongodb.repository.MongoRepository;
import com.model.Employee;

public interface EmployeeRepository extends MongoRepository<Employee, String> {
}