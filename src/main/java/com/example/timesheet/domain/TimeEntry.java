package com.example.timesheet.domain;

import jakarta.persistence.*;
import lombok.*;
import java.time.*;

@Entity @Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class TimeEntry {
  @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;
  @ManyToOne(optional=false)
  private Employee employee;
  @ManyToOne(optional=false)
  private Project project;
  @ManyToOne(optional=false)
  private Task task;
  private LocalDate date;
  private LocalTime startTime;
  private LocalTime endTime;
  private Double duration; // hours
  private String notes;
  private Boolean billable;
  private Boolean isSubmitted;
  @Enumerated(EnumType.STRING)
  private Status status;

  public enum Status { draft, submitted, approved, rejected }
}
