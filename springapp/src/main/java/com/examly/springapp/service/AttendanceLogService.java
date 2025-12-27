package com.examly.springapp.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.examly.springapp.model.AttendanceLog;
import com.examly.springapp.repository.AttendanceLogRepository;

import java.util.List;

@Service
public class AttendanceLogService {
  
  @Autowired
  private AttendanceLogRepository attendanceLogRepo;

  public AttendanceLog saveAttendanceLog(AttendanceLog attendanceLog) {
    return attendanceLogRepo.save(attendanceLog);
  }

  public AttendanceLog getAttendanceLogById(Long id) {
    return attendanceLogRepo.findById(id).orElse(null);
  }

  public List<AttendanceLog> getAllAttendanceLogs() {
    return attendanceLogRepo.findAll();
  }
}
