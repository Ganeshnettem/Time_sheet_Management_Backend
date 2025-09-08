package com.example.timesheet.repo;
import org.springframework.data.jpa.repository.JpaRepository;
import com.example.timesheet.domain.TimeEntry;
import java.time.LocalDate;
import java.util.List;
public interface TimeEntryRepository extends JpaRepository<TimeEntry, Long>{
  List<TimeEntry> findByEmployee_IdAndDateBetween(Long employeeId, LocalDate start, LocalDate end);
}
