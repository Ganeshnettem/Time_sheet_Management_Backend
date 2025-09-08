package com.example.timesheet.web;

import com.example.timesheet.web.dto.TimesheetSummary;
import com.example.timesheet.service.TimesheetService;
import org.springframework.web.bind.annotation.*;
import java.time.*;

@RestController @RequestMapping("/api/reports")
@CrossOrigin(origins = {"http://localhost:5173"}, allowCredentials = "true")
public class ReportsController {
  private final TimesheetService service;
  public ReportsController(TimesheetService service){ this.service = service; }

  @GetMapping("/summary")
  public TimesheetSummary summary(@RequestParam Long employeeId,
                                  @RequestParam LocalDate start,
                                  @RequestParam LocalDate end){
    return service.summary(employeeId, start, end);
  }
}
