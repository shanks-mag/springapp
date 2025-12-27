package com.examly.springapp.service;

import com.examly.springapp.model.DailyAttendanceSummary;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;

public interface DailyAttendanceSummaryService {

  DailyAttendanceSummary createSummary(DailyAttendanceSummary summary);

  Page<DailyAttendanceSummary> getSummaryByEmployeeId(Long id, Pageable pageable);

  Page<DailyAttendanceSummary> getSummaryByEmployeeCode(String empCode, Pageable pageable);

  Page<DailyAttendanceSummary> getSummaryByEmployeeCodeAndDateRange(
      String empCode, String startDate, String endDate, Pageable pageable);
}

