package com.example.timesheet.web.dto;

import java.util.List;

public record TimesheetSummary(
  double totalHours,
  double regularHours,
  double overtimeHours,
  List<ProjectBreakdown> projectBreakdown
) {
  public record ProjectBreakdown(Long projectId, String projectName, double hours, String color) {}
}
