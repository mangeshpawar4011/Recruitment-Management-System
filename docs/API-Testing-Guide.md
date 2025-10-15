# Recruitment Management System - API Testing Guide

Base URL: http://localhost:8080

Auth header for protected endpoints:
- Authorization: Bearer <JWT>

## Auth

### POST /signup
Body (JSON):
{
  "name": "Admin One",
  "email": "admin1@example.com",
  "password": "Pass@123",
  "userType": "ADMIN",
  "profileHeadline": "HR Lead",
  "address": "NY"
}
Response: { "id": 1, "email": "admin1@example.com" }

cURL:
```
curl -X POST http://localhost:8080/signup \
  -H "Content-Type: application/json" \
  -d '{"name":"Admin One","email":"admin1@example.com","password":"Pass@123","userType":"ADMIN","profileHeadline":"HR Lead","address":"NY"}'
```

### POST /login
Body (JSON): { "email": "admin1@example.com", "password": "Pass@123" }
Response: { "token": "<JWT>" }

cURL:
```
curl -X POST http://localhost:8080/login \
  -H "Content-Type: application/json" \
  -d '{"email":"admin1@example.com","password":"Pass@123"}'
```

### GET /me
Headers: Authorization
Response: { id, name, email, userType }

cURL:
```
curl http://localhost:8080/me -H "Authorization: Bearer <JWT>"
```

## Applicant endpoints

### GET /jobs
Returns: list of jobs

cURL:
```
curl http://localhost:8080/jobs -H "Authorization: Bearer <JWT>"
```

### GET /jobs/apply?job_id={jobId}
Apply to a job (APPLICANT only)

cURL:
```
curl "http://localhost:8080/jobs/apply?job_id=1" -H "Authorization: Bearer <JWT>"
```

### POST /uploadResume
Multipart upload of resume (PDF/DOCX). Parses via API and updates applicant profile. (APPLICANT only)

cURL (Windows path example):
```
curl -X POST http://localhost:8080/uploadResume \
  -H "Authorization: Bearer <JWT>" \
  -F "file=@C:/Users/you/Desktop/sample_resume.docx"
```

## Admin endpoints

### POST /admin/job
Create job opening (ADMIN only)
Body (JSON): { "title":"Java Developer", "description":"Spring + JPA", "companyName":"Acme" }

cURL:
```
curl -X POST http://localhost:8080/admin/job \
  -H "Authorization: Bearer <JWT>" -H "Content-Type: application/json" \
  -d '{"title":"Java Developer","description":"Spring + JPA","companyName":"Acme"}'
```

### GET /admin/job/{job_id}
Get job details and applicants (ADMIN only)

cURL:
```
curl http://localhost:8080/admin/job/1 -H "Authorization: Bearer <JWT>"
```

### GET /admin/applicants
List all users (ADMIN only)

cURL:
```
curl http://localhost:8080/admin/applicants -H "Authorization: Bearer <JWT>"
```

### GET /admin/applicant/{applicant_id}
Get parsed profile data (ADMIN only)

cURL:
```
curl http://localhost:8080/admin/applicant/2 -H "Authorization: Bearer <JWT>"
```

## Database (H2) - optional
- Console: http://localhost:8080/h2-console
- JDBC URL: jdbc:h2:mem:recruitdb
- Username: sa
- Password: (empty)

## How to export to PDF
1) Open this file and use a Markdown to PDF extension, or
2) Print in browser from GitHub view (Save as PDF), or
3) Use pandoc:
```
pandoc -s docs/API-Testing-Guide.md -o API-Testing-Guide.pdf
```
