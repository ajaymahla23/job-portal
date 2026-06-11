# 🚀 Job Portal Backend

## 📌 Overview
This is a Spring Boot based Job Portal Backend application where:
- Recruiters can post jobs
- Candidates can search and apply

---

## 🛠 Tech Stack
- Java 17
- Spring Boot
- Spring Security + JWT
- MySQL
- Docker
- JUnit + Mockito

---

## 🔐 Roles
- ROLE_CANDIDATE
- ROLE_RECRUITER

---

## 📦 Features
- Register & Login (JWT)
- Post Jobs (Recruiter)
- Search Jobs
- Apply Job
- Candidate Profile
- View Applications


---

## 📂 API Endpoints

### Auth
- POST /api/auth/login
- POST /api/auth/register/candidate
- POST /api/auth/register/recruiter

### Jobs
- GET /api/jobs
- GET /api/jobs/search
- POST /api/jobs

### Candidate
- GET /api/candidates/profile
- PUT /api/candidates/profile

---

## 🔑 Sample Credentials

Candidate:
email: test@gmail.com
password: 123456

Recruiter:
email: recruiter@gmail.com
password: 123456

---

## 📮 API Testing
Import Postman collection file provided in project.
