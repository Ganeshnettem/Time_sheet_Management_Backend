package com.example.timesheet.web.dto;

import jakarta.validation.constraints.*;
import java.time.*;

public record TimeEntryRequest(
  @NotNull Long employeeId,
  @NotNull Long projectId,
  @NotNull Long taskId,
  @NotNull LocalDate date,
  @NotNull LocalTime startTime,
  @NotNull LocalTime endTime,
  String notes,
  @NotNull Boolean billable,
  @NotNull Boolean isSubmitted
) {}
