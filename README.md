# EduManager — Full-Stack Academic Operations Portal

A production-ready Student Management & Academic Analytics web application built with **Java 17**, **Spring Boot**, **Spring Data JPA**, **MySQL (TiDB Cloud)**, **Thymeleaf**, and **Bootstrap 5**.

## Live Demo
**[Launch EduManager Live](https://edumanager-h7cw.onrender.com)** *(Hosted on Render + TiDB Cloud — free-tier instances may take ~50 seconds to wake up on the first request)*

## Screenshots

### 1. Analytics Dashboard
<!-- PASTE DASHBOARD SCREENSHOT HERE -->

### 2. Student Directory & CRUD Records
<!-- PASTE STUDENT RECORDS TABLE SCREENSHOT HERE -->

### 3. Multi-Criteria Department Filter
<!-- PASTE DEPARTMENT DROPDOWN SCREENSHOT HERE -->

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
