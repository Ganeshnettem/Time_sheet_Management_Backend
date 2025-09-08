package com.example.timesheet.web;

import com.example.timesheet.domain.TimeEntry;
import com.example.timesheet.repo.TimeEntryRepository;
import com.example.timesheet.web.dto.TimeEntryRequest;
import com.example.timesheet.service.TimesheetService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController @RequestMapping("/api/time-entries")
@CrossOrigin(origins = {"http://localhost:5173"}, allowCredentials = "true")
public class TimeEntryController {
  private final TimeEntryRepository repo;
  private final TimesheetService service;

  public TimeEntryController(TimeEntryRepository repo, TimesheetService service){ this.repo = repo; this.service = service; }

  @GetMapping public List<TimeEntry> all(){ return repo.findAll(); }
  @PostMapping public TimeEntry create(@Valid @RequestBody TimeEntryRequest req){ return service.addEntry(req); }
  @PutMapping("/{id}") public TimeEntry update(@PathVariable Long id, @Valid @RequestBody TimeEntryRequest req){ return service.updateEntry(id, req); }
  @DeleteMapping("/{id}") public void delete(@PathVariable Long id){ repo.deleteById(id); }
}
