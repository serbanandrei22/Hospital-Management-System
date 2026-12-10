# Hospital Management System

Spring Boot web application with Thymeleaf for managing a hospital (hospitals, departments, rooms, doctors, nurses, patients, appointments, and medical staff assignments), featuring live switching between three storage modes (`memory`, `file`, `mysql`), backend sorting and filtering, and business validations.

## Technologies
- Java 27
- Spring Boot (Spring Web, Spring Data JPA, Thymeleaf, Bean Validation)
- MySQL
- Maven

## Project Structure
The application follows a layered architecture split into the following packages:
- `model`: domain entities (`Hospital`, `Department`, `Room`, `Patient`, `Appointment`, `Doctor`, `Nurse`, `MedicalStaffAppointment`) implementing `HasId`
- `repository`: data persistence abstractions (`BaseRepository` and entity-specific interfaces) with three implementations and a dynamic router:
  - `repository.memory`: in-memory storage using `InMemoryRepository`
  - `repository.file`: JSON file storage using Jackson (`InFileRepository`)
  - `repository.jpa`: relational database storage using Spring Data JPA (`JpaBaseRepository`)
  - `repository.router`: `@Primary` routing repositories that delegate operations at runtime based on the selected storage profile
- `service`: business logic, field/business validations, and backend sorting & filtering
- `controller`: Spring MVC endpoints rendering Thymeleaf views (including `/select-storage` for runtime profile switching)
- `config`: initial data seeding (`DataInitializer` with 10 valid records per entity), session storage context (`StorageContext`), and web interceptor

## OOP and Design Principles Applied
- **Single Responsibility Principle (SRP):** Each layer and class has one clear task. Repositories handle persistence, services handle business logic, sorting, filtering, and validation, and controllers handle HTTP requests and Thymeleaf views.
- **Don't Repeat Yourself (DRY):** Common CRUD logic is implemented once in generic base classes (`InMemoryRepository<T>`, `InFileRepository<T>`, `JpaBaseRepository<T>`).
- **Dependency Inversion Principle (DIP):** Services depend on repository interfaces (`BaseRepository` and entity repositories) rather than concrete implementations, enabling runtime switching between `memory`, `file`, and `mysql`.

## Architecture and Features
- **Three Storage Modes (Live Switching in UI):**
  - `memory`: stores data in RAM and resets to the 10 initial records per entity on restart (works without a running MySQL server).
  - `file`: persists data in JSON files under `src/main/resources/data/` across restarts (works without a running MySQL server).
  - `mysql`: persists data and foreign-key relationships in a MySQL database via Spring Data JPA.
- **Sorting & Filtering:** Every entity overview page supports ascending/descending sorting on multiple attributes and combinable filters (text search, enum/category dropdowns, numeric/date ranges) while preserving active filter and sort parameters, plus a Reset option.
- **Validations:** Field-level annotations and service-level business rules prevent invalid operations (e.g., duplicate emails/license numbers, deleting occupied rooms or patients with non-completed appointments) and display clear messages in Thymeleaf.
- **Added Model Fields:**
  - `Patient`: `email` and `phoneNumber`
  - `Room`: `floorNumber`
  - `Hospital`: `emergencyHotline`
  - `Appointment`: `LocalDate` for `admissionDate` and `AppointmentStatus` enum

## How to Configure and Run

1. **Application Configuration (`src/main/resources/application.properties`):**
   All three storage modes are included automatically so they can be switched without restarting the server:
   ```properties
   spring.application.name=hospital
   spring.profiles.include=memory,file,mysql