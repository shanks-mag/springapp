package com.examly.springapp.service;

import com.examly.springapp.model.DailyAttendanceSummary;
import com.examly.springapp.repository.DailyAttendanceSummaryRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.*;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DailyAttendanceSummaryServiceImpl
    implements DailyAttendanceSummaryService {

  @Autowired
  private DailyAttendanceSummaryRepository repository;

  public DailyAttendanceSummary createSummary(DailyAttendanceSummary summary) {
    return repository.save(summary);
  }

  public Page<DailyAttendanceSummary> getSummaryByEmployeeId(Long id, Pageable pageable) {
    return repository.findByEmployeeId(id, pageable);
  }

  public Page<DailyAttendanceSummary> getSummaryByEmployeeCode(String empCode, Pageable pageable) {
    return repository.findByEmployeeCode(empCode, pageable);
  }

  public Page<DailyAttendanceSummary> getSummaryByEmployeeCodeAndDateRange(
      String empCode, String startDate, String endDate, Pageable pageable) {
    return repository.findByEmployeeCodeAndDateBetween(empCode, startDate, endDate, pageable);
  }
}

