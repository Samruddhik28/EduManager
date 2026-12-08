# EduManager — Full-Stack Academic Operations Portal

A full-stack Student Management & Academic Analytics web application built with **Java 17**, **Spring Boot**, **Spring Data JPA**, **MySQL**, **Thymeleaf**, and **Bootstrap 5**.

## Key Features
- **Live KPI Dashboard:** Real-time metrics for Total Enrolled Students, Active Departments, Average CGPA, and Dean's List Honors (`CGPA >= 8.5`).
- **Full CRUD with Server-Side Validation:** Create, view, pre-filled inline update, and safe delete operations backed by Jakarta Bean Validation (`@Valid`).
- **Multi-Criteria Search & Filtering:** Search by Roll No or Name and filter dynamically by Department.
- **One-Click CSV Reporting:** Export live student records directly to `edumanager_students.csv`.
- **Cloud-Ready Architecture:** Layered MVC pattern (`Entity` → `Repository` → `Service` → `Controller`), environment-driven database configuration, and multi-stage Docker support.

## Tech Stack
- **Backend:** Java 17, Spring Boot, Spring MVC, Spring Data JPA / Hibernate
- **Database:** MySQL (Local) / TiDB Cloud (Production)
- **Frontend:** Thymeleaf, Bootstrap 5, Bootstrap Icons
- **DevOps:** Maven, Docker, Render