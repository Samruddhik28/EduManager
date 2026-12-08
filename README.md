# EduManager — Full-Stack Academic Operations Portal

A production-ready Student Management & Academic Analytics web application built with **Java 17**, **Spring Boot**, **Spring Data JPA**, **MySQL (TiDB Cloud)**, **Thymeleaf**, and **Bootstrap 5**.

## Live Demo
**[Launch EduManager Live](https://edumanager-h7cw.onrender.com)** *(Hosted on Render + TiDB Cloud — free-tier instances may take ~50 seconds to wake up on the first request)*

## Screenshots

### 1. Analytics Dashboard
<!-- PASTE DASHBOARD SCREENSHOT HERE -->
<img width="1643" height="785" alt="Screenshot 2026-12-08 124108" src="https://github.com/user-attachments/assets/383e7548-937f-4ba6-beb3-40a339d466fe" />

### 2. Student Directory & CRUD Records
<!-- PASTE STUDENT RECORDS TABLE SCREENSHOT HERE -->
<img width="1722" height="828" alt="Screenshot 2026-12-08 124123" src="https://github.com/user-attachments/assets/09c46abf-a214-46a2-ae8d-7cbe84de7dac" />

### 3. Multi-Criteria Department Filter
<!-- PASTE DEPARTMENT DROPDOWN SCREENSHOT HERE -->
<img width="1698" height="885" alt="Screenshot 2026-12-08 124151" src="https://github.com/user-attachments/assets/30426f94-d709-4933-9658-f16286c5093e" />


## Key Features
- **Live KPI Dashboard:** Real-time metrics for Total Enrolled Students, Active Departments, Average CGPA, and Dean's List Honors (`CGPA >= 8.5`).
- **Full CRUD with Server-Side Validation:** Create, view, pre-filled update, and delete operations backed by Jakarta Bean Validation (`@Valid`).
- **Multi-Criteria Search & Filtering:** Search records by Roll Number or Name and filter dynamically by Department (`CSE`, `IT`, `AI & DS`, `ENTC`, `MECH`).
- **One-Click CSV Reporting:** Export live student records directly to `edumanager_students.csv`.
- **Cloud-Native Deployment:** Layered MVC architecture (`Entity` → `Repository` → `Service` → `Controller`), environment-driven database credentials, and multi-stage Docker containerization.

## Tech Stack
- **Backend:** Java 17, Spring Boot, Spring MVC, Spring Data JPA / Hibernate, Jakarta Validation
- **Database:** MySQL (Local) / TiDB Cloud Serverless (Production)
- **Frontend:** Thymeleaf, Bootstrap 5, Bootstrap Icons
- **DevOps & Hosting:** Maven, Docker (Multi-stage build), Render
