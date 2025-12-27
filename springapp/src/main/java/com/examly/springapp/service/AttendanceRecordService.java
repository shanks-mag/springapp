package com.examly.springapp.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.examly.springapp.model.AttendanceRecord;
import com.examly.springapp.repository.AttendanceRecordRepository;

import java.util.List;

@Service
public class AttendanceRecordService {
  
  @Autowired
  private AttendanceRecordRepository attendanceRecordRepo;

  public AttendanceRecord saveAttendanceRecord(AttendanceRecord attendanceRecord) {
    return attendanceRecordRepo.save(attendanceRecord);
  }

  public AttendanceRecord getAttendanceRecordById(Long id) {
    return attendanceRecordRepo.findById(id).orElse(null);
  }

  public List<AttendanceRecord> getAllAttendanceRecords() {
    return attendanceRecordRepo.findAll();
  }
}

