-- --- Clean existing demo data (order matters due to FKs)
DELETE FROM time_entry;
DELETE FROM task;
DELETE FROM project;
DELETE FROM employee;

-- --- Seed Employees (no explicit IDs)
INSERT INTO employee (name, email, department, role, hourly_rate) VALUES
  ('John Smith','john.smith@company.com','Engineering','Senior Developer',75);

-- --- Seed Projects
INSERT INTO project (name, description, client, is_active, color) VALUES
  ('E-commerce Platform','Building a new online store platform','Acme Corp', TRUE,  '#4F46E5'),
  ('Mobile Banking App','Next-gen banking experience','FinTech Inc', TRUE,       '#22C55E'),
  ('Analytics Dashboard','Data visualization and reporting','DataWorks', TRUE,    '#EF4444');

-- --- Seed Tasks (FKs resolved by subqueries so IDs can vary)
INSERT INTO task (project_id, name, description, estimated_hours) VALUES
  ((SELECT id FROM project WHERE name = 'E-commerce Platform'),
    'Frontend Development','React components and UI implementation',40),
  ((SELECT id FROM project WHERE name = 'E-commerce Platform'),
    'API Integration','Connect frontend with backend services',20),
  ((SELECT id FROM project WHERE name = 'Mobile Banking App'),
    'Authentication','Implement secure login and MFA',16),
  ((SELECT id FROM project WHERE name = 'Mobile Banking App'),
    'Transactions','Payment flow and receipts',24),
  ((SELECT id FROM project WHERE name = 'Analytics Dashboard'),
    'Dashboard UI','Charts and tables',32),
  ((SELECT id FROM project WHERE name = 'Analytics Dashboard'),
    'Data Pipeline','ETL and caching',40);

-- --- Seed Time Entries (FKs resolved by subqueries)
-- Example: two entries for the seeded employee on today’s date
INSERT INTO time_entry
  (employee_id, project_id, task_id, date,        start_time, end_time, duration, notes,                          billable, is_submitted, status)
VALUES
  (
    (SELECT id FROM employee WHERE email = 'john.smith@company.com'),
    (SELECT id FROM project  WHERE name  = 'E-commerce Platform'),
    (SELECT t.id FROM task t JOIN project p ON p.id = t.project_id
       WHERE p.name = 'E-commerce Platform' AND t.name = 'Frontend Development'),
    CURRENT_DATE, '09:00:00','12:00:00', 3.0, 'Building header and layout', TRUE,  FALSE, 'draft'
  ),
  (
    (SELECT id FROM employee WHERE email = 'john.smith@company.com'),
    (SELECT id FROM project  WHERE name  = 'Mobile Banking App'),
    (SELECT t.id FROM task t JOIN project p ON p.id = t.project_id
       WHERE p.name = 'Mobile Banking App' AND t.name = 'Authentication'),
    CURRENT_DATE, '13:00:00','17:30:00', 4.5, 'Auth flow', TRUE,  TRUE,  'submitted'
  );

-- --- (Optional) Start future generated IDs higher to avoid collisions with demo rows
-- ALTER TABLE employee    ALTER COLUMN id RESTART WITH 100;
-- ALTER TABLE project     ALTER COLUMN id RESTART WITH 100;
-- ALTER TABLE task        ALTER COLUMN id RESTART WITH 100;
-- ALTER TABLE time_entry  ALTER COLUMN id RESTART WITH 100;
