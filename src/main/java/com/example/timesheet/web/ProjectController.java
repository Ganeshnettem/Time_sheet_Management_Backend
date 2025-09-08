package com.example.timesheet.web;

import com.example.timesheet.domain.Project;
import com.example.timesheet.repo.ProjectRepository;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController @RequestMapping("/api/projects")
@CrossOrigin(origins = {"http://localhost:5173"}, allowCredentials = "true")
public class ProjectController {
  private final ProjectRepository repo;
  public ProjectController(ProjectRepository repo){ this.repo = repo; }

  @GetMapping public List<Project> all(){ return repo.findAll(); }
  @PostMapping public Project create(@RequestBody Project p){ return repo.save(p); }
  @PutMapping("/{id}") public Project update(@PathVariable Long id, @RequestBody Project p){ p.setId(id); return repo.save(p); }
  @DeleteMapping("/{id}") public void delete(@PathVariable Long id){ repo.deleteById(id); }
}
