package com.examly.springapp.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.examly.springapp.model.Employee;
import com.examly.springapp.repository.EmployeeRepository;

import java.util.List;

@Service
public class EmployeeService {
  
  @Autowired
  private EmployeeRepository employeeRepo;

  public Employee saveEmployee(Employee employee) {
    return employeeRepo.save(employee);
  }

  public Employee getEmployeeById(Long id) {
    return employeeRepo.findById(id).orElse(null);
  }

  public List<Employee> getAllEmployees() {
    return employeeRepo.findAll();
  }

  public Employee fetchById(Long id){
    return employeeRepo.findById(id).orElse(null);
  }
}

