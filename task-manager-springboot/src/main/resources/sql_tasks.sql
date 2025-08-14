-- Count tasks by status
SELECT status, COUNT(*) AS total
FROM tasks
GROUP BY status;

-- List users with no assigned tasks
SELECT u.*
FROM users u
LEFT JOIN tasks t ON t.user_id = u.id
WHERE t.id IS NULL;

-- Most recently updated task (H2 / PostgreSQL style)
SELECT *
FROM tasks
ORDER BY updated_at DESC
LIMIT 1;

-- Join Task and User to show assignments
SELECT t.id, t.title, t.status, u.name AS assignee
FROM tasks t
LEFT JOIN users u ON t.user_id = u.id
ORDER BY t.id;
