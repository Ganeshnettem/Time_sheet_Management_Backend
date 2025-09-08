package com.example.timesheet.service;

import com.example.timesheet.domain.*;
import com.example.timesheet.repo.*;
import com.example.timesheet.web.dto.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.*;
import java.util.*;
import java.util.stream.Collectors;

@Service
public class TimesheetService {
  private final EmployeeRepository empRepo;
  private final ProjectRepository projectRepo;
  private final TaskRepository taskRepo;
  private final TimeEntryRepository entryRepo;

  public TimesheetService(EmployeeRepository empRepo, ProjectRepository projectRepo, TaskRepository taskRepo, TimeEntryRepository entryRepo) {
    this.empRepo = empRepo; this.projectRepo = projectRepo; this.taskRepo = taskRepo; this.entryRepo = entryRepo;
  }

  private double calcDuration(LocalTime start, LocalTime end) {
    return Duration.between(start, end).toMinutes() / 60.0;
  }

  @Transactional
  public TimeEntry addEntry(TimeEntryRequest req) {
    Employee emp = empRepo.findById(req.employeeId()).orElseThrow();
    Project proj = projectRepo.findById(req.projectId()).orElseThrow();
    Task task = taskRepo.findById(req.taskId()).orElseThrow();
    double duration = calcDuration(req.startTime(), req.endTime());
    TimeEntry entry = TimeEntry.builder()
      .employee(emp).project(proj).task(task)
      .date(req.date()).startTime(req.startTime()).endTime(req.endTime())
      .duration(duration).notes(req.notes())
      .billable(req.billable()).isSubmitted(req.isSubmitted())
      .status(req.isSubmitted() ? TimeEntry.Status.submitted : TimeEntry.Status.draft)
      .build();
    return entryRepo.save(entry);
  }

  @Transactional
  public TimeEntry updateEntry(Long id, TimeEntryRequest req) {
    TimeEntry entry = entryRepo.findById(id).orElseThrow();
    if (!entry.getEmployee().getId().equals(req.employeeId())) {
      entry.setEmployee(empRepo.findById(req.employeeId()).orElseThrow());
    }
    if (!entry.getProject().getId().equals(req.projectId())) {
      entry.setProject(projectRepo.findById(req.projectId()).orElseThrow());
    }
    if (!entry.getTask().getId().equals(req.taskId())) {
      entry.setTask(taskRepo.findById(req.taskId()).orElseThrow());
    }
    entry.setDate(req.date());
    entry.setStartTime(req.startTime());
    entry.setEndTime(req.endTime());
    entry.setDuration(calcDuration(req.startTime(), req.endTime()));
    entry.setNotes(req.notes());
    entry.setBillable(req.billable());
    entry.setIsSubmitted(req.isSubmitted());
    entry.setStatus(req.isSubmitted() ? TimeEntry.Status.submitted : TimeEntry.Status.draft);
    return entry;
  }

  public TimesheetSummary summary(Long employeeId, LocalDate start, LocalDate end) {
    var entries = entryRepo.findByEmployee_IdAndDateBetween(employeeId, start, end);
    double total = entries.stream().mapToDouble(TimeEntry::getDuration).sum();
    double regular = Math.min(total, 40.0);
    double overtime = Math.max(0.0, total - 40.0);
    var breakdown = entries.stream()
      .collect(Collectors.groupingBy(e -> e.getProject().getId(), Collectors.summingDouble(TimeEntry::getDuration)))
      .entrySet().stream().map(en -> {
        Long pid = en.getKey();
        double hours = en.getValue();
        Project p = entries.stream().filter(e -> e.getProject().getId().equals(pid)).findFirst().get().getProject();
        return new TimesheetSummary.ProjectBreakdown(pid, p.getName(), hours, p.getColor());
      }).toList();
    return new TimesheetSummary(total, regular, overtime, breakdown);
  }
}
