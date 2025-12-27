package com.examly.springapp.model;

import jakarta.persistence.*;

@Entity
public class AttendanceRecord {
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;
  
  @Column
  private String employeeCode;
  
  @Column
  private String date;
  
  @Column
  private String checkInTime;
  
  @Column
  private String checkOutTime;

  public AttendanceRecord() {}

  public Long getId() { return id; }
  public void setId(Long id) { this.id = id; }
  
  public String getEmployeeCode() { return employeeCode; }
  public void setEmployeeCode(String employeeCode) { this.employeeCode = employeeCode; }
  
  public String getDate() { return date; }
  public void setDate(String date) { this.date = date; }
  
  public String getCheckInTime() { return checkInTime; }
  public void setCheckInTime(String checkInTime) { this.checkInTime = checkInTime; }
  
  public String getCheckOutTime() { return checkOutTime; }
  public void setCheckOutTime(String checkOutTime) { this.checkOutTime = checkOutTime; }
}

