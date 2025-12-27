package com.examly.springapp.model;

import jakarta.persistence.*;

@Entity
public class Employee {
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;
  
  @Column
  private String empCode;
  
  @Column
  private String name;
  
  @Column
  private String email;
  
  @Column
  private String department;

  public Employee() {}

  public Long getId() { return id; }
  public void setId(Long id) { this.id = id; }
  
  public String getEmpCode() { return empCode; }
  public void setEmpCode(String empCode) { this.empCode = empCode; }
  
  public String getName() { return name; }
  public void setName(String name) { this.name = name; }
  
  public String getEmail() { return email; }
  public void setEmail(String email) { this.email = email; }
  
  public String getDepartment() { return department; }
  public void setDepartment(String department) { this.department = department; }
}

