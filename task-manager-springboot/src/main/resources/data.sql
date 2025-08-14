INSERT INTO users (name) VALUES ('Alice'), ('Bob'), ('Chenda');

INSERT INTO tasks (title, description, status, user_id) VALUES
  ('Learn Spring Boot', 'Build REST API', 'IN_PROGRESS', 1),
  ('Write SQL queries', 'Group by status', 'PENDING', 2),
  ('Finish assignment', 'Deadline this week', 'PENDING', NULL);
