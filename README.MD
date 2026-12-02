#  Water Flood Monitoring System
![main page image](https://github.com/isaende/Water-Level-Flood-Alert/blob/main/images/main_page.png)
A web application built for FIAP's **Global Solution 2026.2** (*Object-Oriented Programming and Java Web Development*), aligned with the **CitizenTech** concept. The platform supports Civil Defense teams in monitoring sidewalk flooding during heavy rain, helping protect elderly citizens, people with disabilities, and residents of low-lying urban areas.

---

## About the Project

The system provides full management of neighborhoods, sidewalk segments, and water-level sensor readings, consolidating data into a **Neighborhood Dashboard** that displays the latest risk status for each segment (**Normal**, **Attention**, or **Alert**) based on automated business rules.

### Key Features
- **Neighborhood CRUD:** create, list (sorted alphabetically), edit, and delete neighborhoods with referential integrity protection (blocks deletion if sidewalk segments are linked).
- **Sidewalk Segment CRUD:** manage street names, sidewalk types, elevation (altitude), and neighborhood associations, featuring custom sorting and configured deletion rules.
- **Sensor Reading CRUD:** log timestamps and water depth (cm) with automated status calculation (`NORMAL`, `ATENCAO`, or `ALERTA`) handled in the service layer.
- **Neighborhood Dashboard (`/bairros/{id}/painel`):** consolidated view of the most recent reading per segment alongside status summary counters.

---

## Architecture & Tech Stack

The project follows a strict **layered architecture** (`controller`, `service`, `repository`, `mapper`, `dto`, and `domain`) to ensure separation of concerns:

- **Back-end:** Java 21, Spring Boot 3.x, Maven
- **Web & Templates:** Spring Web (`@Controller`) and Thymeleaf
- **Persistence:** Spring Data JPA (*derived query methods* only) and **Oracle Database**
- **Validation:** Bean Validation (`@Valid`)
- **Mapping:** Custom manual Mappers (`@Component`) for Entity–DTO conversion

---
