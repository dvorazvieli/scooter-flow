# ScooterFlow – Fleet Operations for Shared E-Scooters

A full-stack system for running a shared e-scooter fleet: a live map of the fleet, automatic creation of charging, repair and logistics tasks, and automatic assignment of each task to the least-loaded qualified field worker.

Final project, Software Engineering studies (2026). The interface is in Hebrew (RTL).

![Dashboard](screenshots/dashboard.png)

## What it does

**Manager**
- Live dashboard: fleet map (Leaflet + OpenStreetMap), fleet size, open tasks, critical batteries, status and battery charts, workload per worker
- Fleet management: add, edit and delete scooters, with the address resolved from the coordinates
- Team management: workers and roles

**Field worker** (charger, technician, logistics)
- "My tasks": the tasks assigned to them on a list and a map, with sorting by urgency
- Mark a task as done, report damage on a scooter

**Server automation** (Spring `@Scheduled` jobs)
- Simulation: battery drain and movement of scooters in use, random breakdowns
- Task generation: CHARGE for low batteries (urgency by battery level), REPAIR for broken scooters, LOGISTICS for scooters that have not moved for 3 days, with no duplicate tasks
- Auto-assignment: each open task goes to an available worker with the matching role and the fewest active tasks

| Fleet management | Field worker – my tasks |
|---|---|
| ![Fleet](screenshots/fleet.png) | ![Worker tasks](screenshots/worker-tasks.png) |

## Tech stack

| Layer | Technologies |
|---|---|
| Server | Java 21, Spring Boot 3.3, Spring Web, Spring Data JPA (Hibernate), Spring Security with JWT (jjwt), Lombok |
| Database | H2 (file-based), seeded from `data.sql` |
| Client | React 18, Vite, Redux Toolkit + RTK Query, React Router, Material UI, React Hook Form, Leaflet, Recharts |

```
server/  controller → service → repository → entities, security (JWT filter), config (CORS, security)
client/  API (RTK Query endpoints), components (Dashboard, Map, Management, WorkerTasks, Login), store
```

## Running locally

**Server** (needs Java 21+):
```bash
cd server
./mvnw spring-boot:run          # http://localhost:8080
```
The database is created and filled with demo data on startup. For anything beyond local use, set the `JWT_SECRET` environment variable.

**Client**:
```bash
cd client
npm install
npm run dev                     # http://localhost:5173
```

Demo users (password `12345678`): `admin` (manager), `roni` (technician), `yossi` (charger), `avi` (logistics).

## Possible next steps

- Hash passwords (BCrypt) and stop returning them from the workers endpoint
- Role-based authorization on the server endpoints
- Move the API address and allowed origins to configuration
- Replace H2 with PostgreSQL for deployment
