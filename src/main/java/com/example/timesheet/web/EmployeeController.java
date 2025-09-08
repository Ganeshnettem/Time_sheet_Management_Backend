package com.example.timesheet.web;

import com.example.timesheet.domain.Employee;
import com.example.timesheet.repo.EmployeeRepository;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/employees")
@CrossOrigin(origins = {"http://localhost:5173"}, allowCredentials = "true")
public class EmployeeController {
  private final EmployeeRepository repo;

  public EmployeeController(EmployeeRepository repo) {
    this.repo = repo;
  }

  // GET all employees
  @GetMapping
  public List<Employee> all() {
    return repo.findAll();
  }

  // ✅ GET single employee by id
  @GetMapping("/{id}")
  public Employee one(@PathVariable("id") Long id) {
    return repo.findById(id).orElseThrow();
  }

  // POST new employee
  @PostMapping
  public Employee create(@RequestBody Employee e) {
    return repo.save(e);
  }

  // PUT update employee by id
  @PutMapping("/{id}")
  public Employee update(@PathVariable("id") Long id, @RequestBody Employee e) {
    e.setId(id);
    return repo.save(e);
  }

  // DELETE employee by id
  @DeleteMapping("/{id}")
  public void delete(@PathVariable("id") Long id) {
    repo.deleteById(id);
  }
}

