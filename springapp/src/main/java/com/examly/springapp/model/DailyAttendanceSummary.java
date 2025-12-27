package com.examly.springapp.model;

import jakarta.persistence.*;

@Entity
public class DailyAttendanceSummary {
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;
  
  @Column
  private Long employeeId;
  
  @Column
  private String employeeCode;
  
  @Column
  private String date;
  
  @Column
  private String totalHours;

  public DailyAttendanceSummary() {}

  public Long getId() { return id; }
  public void setId(Long id) { this.id = id; }
  
  public Long getEmployeeId() { return employeeId; }
  public void setEmployeeId(Long employeeId) { this.employeeId = employeeId; }
  
  public String getEmployeeCode() { return employeeCode; }
  public void setEmployeeCode(String employeeCode) { this.employeeCode = employeeCode; }
  
  public String getDate() { return date; }
  public void setDate(String date) { this.date = date; }
  
  public String getTotalHours() { return totalHours; }
  public void setTotalHours(String totalHours) { this.totalHours = totalHours; }
}

