# Academic ERP – Use Case 2.5: Course Timetable

A web-based Academic ERP module developed for the ESD Mini Project at IIIT Bangalore.

The application allows authenticated users to select an academic domain, view its course timetable with faculty and room details, search courses, and view students enrolled in a selected course.

## Features

- **Google OAuth 2.0 Login** – Sign in using a Google account.
- **Role-based access** – Administrator and Normal User roles.
- **Demo Login** – Separate demo access for Admin and Normal User.
- **Domain Selection** – Browse academic domains and batches.
- **Course Timetable** – View course codes, names, days, timings, faculty and locations.
- **Search and Filtering** – Search courses by course code, course name or faculty.
- **Student Enrolment** – Select a course to view its enrolled students.
- **REST API** – Spring Boot backend connected to PostgreSQL.

## Technology Stack

| Component | Technology |
|---|---|
| Frontend | React, Vite, Axios |
| Backend | Java 17, Spring Boot 3.4 |
| Security | Spring Security, Google OAuth 2.0 |
| Database | PostgreSQL 16 |
| Data Access | Spring JDBC (JdbcTemplate) |
| Containerization | Docker Compose |

## Application Screenshots

### 1. Login Page

![Academic ERP Login](docs/screenshots/01-login.png)

### 2. Normal User Dashboard

![Normal User Dashboard](docs/screenshots/02-user-dashboard.png)

### 3. Normal User Timetable

![Normal User Timetable](docs/screenshots/03-user-timetable.png)

### 4. Admin Dashboard – Search

![Admin Search](docs/screenshots/04-admin-search.png)

### 5. Admin Dashboard – Complete Timetable

![Admin Timetable](docs/screenshots/05-admin-timetable.png)

### 6. Course Enrolment – Student Details

![Enrolled Students](docs/screenshots/06-enrolled-students.png)

## Project Structure

```text
AcademicERP_UseCase_2_5/
│
├── backend/                 # Spring Boot application
├── frontend/                # React + Vite application
├── database/                # PostgreSQL SQL scripts
│   ├── 01_create_tables.sql
│   ├── 02_alter_constraints.sql
│   └── 03_insert_sample_data.sql
│
├── docs/
│   ├── screenshots/         # Application screenshots
│   ├── Database_Design_Report.docx
│   └── UseCase_2_5_Implementation_Guide.docx
│
├── docker-compose.yml
├── .env.example
├── .gitignore
└── README.md
```

## Prerequisites

Install the following before running the application:

- Docker Desktop
- Java 17
- Maven 3.9+
- Node.js 20+
- npm

## Quick Start – Local Demo

### 1. Clone the repository

```bash
git clone https://github.com/YOUR_USERNAME/Academic-ERP-UseCase-2.5.git
cd Academic-ERP-UseCase-2.5
```

### 2. Start PostgreSQL

From the project root:

```bash
docker compose up -d
```

The database runs on host port `5433` and uses database name `academic_erp`.

The SQL initialization scripts are executed when the PostgreSQL data directory is initialized for the first time.

### 3. Start the backend

Open a new terminal:

```bash
cd backend
mvn spring-boot:run
```

If the local environment requires the India timezone override, use:

```bash
mvn spring-boot:run "-Dspring-boot.run.jvmArguments=-Duser.timezone=Asia/Kolkata"
```

The backend runs at:

`http://localhost:8080`

### 4. Start the frontend

Open another terminal:

```bash
cd frontend
npm install
npm run dev
```

The frontend runs at:

`http://localhost:5173`

### 5. Access the application

Open `http://localhost:5173` in your browser.

Choose either:

- **Demo Normal User**
- **Demo Admin**

Select an academic domain, browse the timetable, search for courses and select a course to view enrolled students.

## Google OAuth Configuration

To enable real Google sign-in:

1. Create a Google OAuth 2.0 Client ID of type **Web application** in Google Cloud Console.
2. Add the following authorized JavaScript origin:

   `http://localhost:5173`

3. Add the following authorized redirect URI:

   `http://localhost:8080/login/oauth2/code/google`

4. Configure these environment variables before starting the backend:

| Variable | Purpose |
|---|---|
| `GOOGLE_CLIENT_ID` | Google OAuth client ID |
| `GOOGLE_CLIENT_SECRET` | Google OAuth client secret |
| `ADMIN_EMAILS` | Comma-separated administrator email addresses |
| `DEMO_MODE` | Enable or disable demo login |
| `FRONTEND_URL` | Frontend application URL |

Set `DEMO_MODE=false` to disable demo login when testing actual Google authentication.

Never commit real OAuth credentials, passwords or private environment files to GitHub.

## REST API Endpoints

| Method | Endpoint | Description |
|---|---|---|
| GET | `/api/auth/me` | Retrieve current user details and role |
| POST | `/api/auth/demo?role=USER` | Demo login as USER or ADMIN |
| POST | `/api/auth/logout` | End the current session |
| GET | `/api/domains` | Retrieve available academic domains |
| GET | `/api/timetable/{domainId}` | Retrieve timetable for a selected domain |
| GET | `/api/courses/{courseId}/students` | Retrieve enrolled students |
| GET | `/api/admin/ping` | Verify administrator access |

The timetable is available to both roles. The admin verification endpoint demonstrates the administrator access boundary.

## Database Design

The implementation uses eight relational tables:

1. `domains`
2. `courses`
3. `course_domain`
4. `course_schedule`
5. `employees`
6. `faculty_courses`
7. `students`
8. `student_courses`

The database includes primary keys, foreign keys, unique constraints, indexes and sample records.

The three SQL scripts are located in the `database/` directory:

- `01_create_tables.sql` – Creates the database tables.
- `02_alter_constraints.sql` – Creates secondary indexes.
- `03_insert_sample_data.sql` – Inserts sample records.

Refer to the database design report in `docs/` for the conceptual design, logical OR mapping and implementation details.

## Scope and Limitations

This project implements the read-oriented Course TimeTable functionality of Academic ERP Use Case 2.5.

It supports domain-wise timetable viewing, faculty details, course search and student enrolment lookup.

It does not implement course creation, timetable editing, student registration, grading, fee management or other Academic ERP use cases.

The sample dataset is illustrative and can be replaced with institution-approved records.

## Security Considerations

- OAuth credentials must be supplied through environment variables.
- Do not commit `.env` files containing real secrets.
- Demo login is intended for local development and demonstration.
- Production deployment requires HTTPS, secure session cookies, appropriate CSRF protection, restricted CORS and proper secret management.

## Common Issues

**PostgreSQL port conflict**

If port `5433` is unavailable, check the Docker Compose port mapping and ensure the backend database URL matches it.

**Frontend cannot connect to backend**

Verify that Spring Boot is running on port `8080` and that the frontend API URL is configured correctly.

**Google login fails**

Check the OAuth client ID, client secret, authorized JavaScript origin and redirect URI.

**Timetable displays no records**

Check the domain-course mappings in `course_domain` and the related records in `courses` and `course_schedule`.

---

## Project Information

**Course:** CSE 513-B – Enterprise Software Development  
**Project:** Academic ERP – Use Case 2.5  
**Institution:** IIIT Bangalore  
**Database:** PostgreSQL  
**Backend:** Spring Boot  
**Frontend:** React
