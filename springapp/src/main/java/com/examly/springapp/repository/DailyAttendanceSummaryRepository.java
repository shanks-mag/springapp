package com.examly.springapp.repository;

import com.examly.springapp.model.DailyAttendanceSummary;
import org.springframework.data.domain.*;
import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface DailyAttendanceSummaryRepository
    extends JpaRepository<DailyAttendanceSummary, Long> {

  Page<DailyAttendanceSummary> findByEmployeeId(Long id, Pageable pageable);

  Page<DailyAttendanceSummary> findByEmployeeCode(String empCode, Pageable pageable);

  @Query("SELECT d FROM DailyAttendanceSummary d WHERE d.employeeCode = :code AND d.date BETWEEN :start AND :end")
  Page<DailyAttendanceSummary> findByEmployeeCodeAndDateBetween(
      @Param("code") String code, 
      @Param("start") String start, 
      @Param("end") String end, 
      Pageable pageable);
}

