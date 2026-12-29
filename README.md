# AI-Based Smart Governance and Compliance Monitoring System for Coal Mines

A web application that records mine safety readings, scores their risk and tracks compliance tasks.

![Dashboard](screenshot.png)

## Problem
Manual registers make it hard to spot unsafe conditions and missed compliance deadlines in time.

## Features
- Safety readings: methane, CO, dust and temperature per mine
- AI risk score (0-100%) using logistic regression; 50% and above is shown in red
- Compliance tasks with Pending, Overdue and Completed status
- Data saved in an H2 file database

## Tech stack
Java 17, Spring Boot 3.3, Spring Data JPA, H2, HTML, CSS, JavaScript, Maven

## Architecture
Browser → REST controller → risk model / JPA repositories → H2 database

## API
| Method | Endpoint | Purpose |
|---|---|---|
| GET, POST | /api/readings | List or add readings |
| GET, POST | /api/tasks | List or add tasks |
| PUT | /api/tasks/{id}/done | Mark a task completed |

## Project structure
    src/main/java/com/coal/       entities, repositories, controller, risk model
    src/main/resources/           properties and web page

## Run
Needs Java 17+ and Maven.

    mvn spring-boot:run

Open http://localhost:8080

## Limitations
- The model is trained on synthetic data; not for real safety decisions
- Readings are entered manually; no sensor integration
- No login or user roles

## Future work
Role-based login, IoT sensor input, alerts and real training data.

## Live demo
https://coal-mines-governance.onrender.com
