package com.examly.springapp.controller;

import com.examly.springapp.model.AttendanceLog;
import com.examly.springapp.service.AttendanceLogService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping(value = "/attendancelogs", produces = "application/json")
public class AttendanceLogController {

  @Autowired
  private AttendanceLogService attendanceLogService;

  @PostMapping(consumes = "application/json")
  public ResponseEntity<AttendanceLog> addAttendanceLog(@RequestBody AttendanceLog log) {
    return ResponseEntity.status(HttpStatus.CREATED).body(attendanceLogService.saveAttendanceLog(log));
  }

  @PutMapping(value = "/{id}", consumes = "application/json")
  public ResponseEntity<AttendanceLog> updateAttendanceLog(@PathVariable Long id,
                   @RequestBody AttendanceLog log) {
    log.setId(id);
    return ResponseEntity.ok(attendanceLogService.saveAttendanceLog(log));
  }

  @GetMapping
  public ResponseEntity<List<AttendanceLog>> getAllAttendanceLogs() {
    return ResponseEntity.ok(attendanceLogService.getAllAttendanceLogs());
  }
}

