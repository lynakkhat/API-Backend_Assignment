# Simple Task Management System (Spring Boot + MyBatis + H2)

This is a minimal reference implementation for a RESTful CRUD API using Spring Boot and MyBatis, with H2 in‑memory DB.

## Quick Start

### 1) Requirements
- Java 17+
- Maven 3.9+

### 2) Run the app
```bash
mvn spring-boot:run
```
The API will be available at `http://localhost:8080` and H2 console at `http://localhost:8080/h2-console` (JDBC URL: `jdbc:h2:mem:taskdb`).

### 3) API Endpoints
- `GET /api/tasks` – list all tasks
- `GET /api/tasks/{id}` – get task by ID
- `POST /api/tasks` – create a task
- `PUT /api/tasks/{id}` – update a task
- `DELETE /api/tasks/{id}` – delete a task

### 4) Test quickly with curl
```bash
curl -s http://localhost:8080/api/tasks | jq

curl -s -X POST http://localhost:8080/api/tasks           -H "Content-Type: application/json"           -d '{"title":"Learn MyBatis","description":"read docs","status":"PENDING","userId":1}' | jq

curl -s -X PUT http://localhost:8080/api/tasks/1           -H "Content-Type: application/json"           -d '{"title":"Learn MyBatis","status":"COMPLETED"}' | jq

curl -s -X DELETE http://localhost:8080/api/tasks/1
```

## Notes
- Uses XML mappers for MyBatis.
- Uses validation (`@Valid`) and a global exception handler that returns JSON errors.
- Default CORS allows all origins so the Vue dev server can call the API.


## CONTENTS:
- task-manager-springboot/  (Spring Boot + MyBatis backend)
- task-frontend/            (Vue 3 + Vite frontend)

## QUICK START (Backend):
1) Open a terminal in task-manager-springboot
2) Run:  mvn spring-boot:run
3) API:  http://localhost:8080/api/tasks

## QUICK START (Frontend):
1) Open another terminal in task-frontend
2) Run:  npm install
3) Run:  npm run dev
4) UI:   http://localhost:5173

Make sure the backend is running at http://localhost:8080 and CORS is enabled (already done).
