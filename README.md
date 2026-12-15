# JobTrack – Job Application Management System

A full-stack job application tracker built with React, Spring Boot, Spring Security, JWT, Spring Data JPA and MySQL.

## Project structure
- `frontend/` – React + Vite responsive dashboard
- `backend/` – Spring Boot REST API, JWT security and MySQL persistence

## Run locally
### 1. Database
Create a MySQL database (or let Hibernate create the tables):
```sql
CREATE DATABASE jobtrack;
```
Set environment variables if needed: `DB_URL`, `DB_USERNAME`, `DB_PASSWORD`, `JWT_SECRET`.

### 2. Backend
```bash
cd backend
mvn spring-boot:run
```
API runs at `http://localhost:8080`.

### 3. Frontend
```bash
cd frontend
npm install
npm run dev
```
Open the Vite URL, usually `http://localhost:5173`.

Default API base URL is `http://localhost:8080/api`. Register an account first, then sign in.

## Main endpoints
- `POST /api/auth/register`
- `POST /api/auth/login`
- `GET /api/jobs`
- `POST /api/jobs`
- `GET /api/jobs/{id}`
- `PUT /api/jobs/{id}`
- `DELETE /api/jobs/{id}`
- `GET /api/jobs/stats`

Each job record belongs to the authenticated user. JWT bearer tokens protect job endpoints. This is a starter project: configure HTTPS, rotate secrets, add rate limiting and production database migrations before deployment.
