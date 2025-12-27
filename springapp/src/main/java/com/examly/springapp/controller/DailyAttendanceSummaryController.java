package com.examly.springapp.controller;

import com.examly.springapp.model.DailyAttendanceSummary;
import com.examly.springapp.service.DailyAttendanceSummaryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.*;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/daily-summary")
public class DailyAttendanceSummaryController {

  @Autowired
  private DailyAttendanceSummaryService service;

  @PostMapping("/create")
  public DailyAttendanceSummary createSummary(@RequestBody DailyAttendanceSummary summary) {
    return service.createSummary(summary);
  }

  @GetMapping("/employee/{id}")
  public Map<String, Object> getSummaryByEmployeeId(
      @PathVariable Long id,
      @RequestParam(defaultValue = "0") int page,
      @RequestParam(defaultValue = "5") int size,
      @RequestParam(defaultValue = "date") String sortBy) {

   

    Pageable pageable = PageRequest.of(page, size, Sort.by(sortBy));
    Page<DailyAttendanceSummary> pageResult =
        service.getSummaryByEmployeeId(id, pageable);

    Map<String, Object> response = new HashMap<>();
    response.put("content", pageResult.getContent());
    response.put("totalElements", pageResult.getTotalElements());
    response.put("totalPages", pageResult.getTotalPages());
    response.put("pageable", Map.of(
      "pageNumber", pageResult.getPageable().getPageNumber(),
      "pageSize", pageResult.getPageable().getPageSize(),
      "sort", Map.of("sorted", pageResult.getSort().isSorted())
    ));

    return response;
  }

  @GetMapping("/employee/code/{empCode}")
  public Map<String, Object> getSummaryByEmployeeCode(
      @PathVariable String empCode,
      @RequestParam String startDate,
      @RequestParam String endDate,
      @RequestParam(defaultValue = "0") int page,
      @RequestParam(defaultValue = "5") int size) {

    Pageable pageable = PageRequest.of(page, size);
    Page<DailyAttendanceSummary> pageResult =
        service.getSummaryByEmployeeCodeAndDateRange(empCode, startDate, endDate, pageable);

    Map<String, Object> response = new HashMap<>();
    response.put("content", pageResult.getContent());
    response.put("totalElements", pageResult.getTotalElements());
    response.put("totalPages", pageResult.getTotalPages());
    response.put("pageable", Map.of(
      "pageNumber", pageResult.getPageable().getPageNumber(),
      "pageSize", pageResult.getPageable().getPageSize(),
      "sort", Map.of("sorted", pageResult.getSort().isSorted())
    ));

    return response;
  }
}



