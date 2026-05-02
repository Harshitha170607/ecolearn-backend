# EcoLearn Backend — Spring Boot REST API

A production-ready Spring Boot backend for the EcoLearn React frontend.  
Provides JWT authentication, role-based access control, and full CRUD REST APIs.

---

## Tech Stack

| Layer | Technology |
|---|---|
| Framework | Spring Boot 3.2 |
| Security | Spring Security + JWT (jjwt) |
| Persistence | Spring Data JPA + Hibernate |
| Database | H2 (dev) / PostgreSQL (prod) |
| Build | Maven |
| Java | 17 |

---

## Quick Start (Development)

```bash
# 1. Clone
git clone https://github.com/YOUR_USERNAME/ecolearn-backend.git
cd ecolearn-backend

# 2. Run (uses H2 in-memory DB automatically)
./mvnw spring-boot:run

# Backend starts at http://localhost:8080
# H2 console at  http://localhost:8080/h2-console
```

---

## API Endpoints

### Auth (public)
| Method | Path | Description |
|---|---|---|
| POST | `/api/auth/register` | Create account |
| POST | `/api/auth/login` | Login, returns JWT |

### Lessons (GET is public; POST/PUT/DELETE require Teacher or Admin)
| Method | Path |
|---|---|
| GET | `/api/lessons` |
| GET | `/api/lessons/{id}` |
| GET | `/api/lessons/all` *(Admin)* |
| POST | `/api/lessons` |
| PUT | `/api/lessons/{id}` |
| DELETE | `/api/lessons/{id}` *(Admin)* |

### Projects & Resources — same pattern as Lessons

### Admin (Admin role only)
| Method | Path |
|---|---|
| GET | `/api/admin/stats` |
| GET | `/api/admin/users` |
| PUT | `/api/admin/users/{id}/role?role=ADMIN` |
| DELETE | `/api/admin/users/{id}` |

### Profile
| Method | Path |
|---|---|
| GET | `/api/users/me` |
| PUT | `/api/users/me/name` |

---

## Seeded Demo Accounts

| Email | Password | Role |
|---|---|---|
| admin@ecolearn.com | admin123 | ADMIN |
| teacher@ecolearn.com | teacher123 | TEACHER |
| student@ecolearn.com | student123 | STUDENT |

---

## Configuration

### Development (default)
Uses H2 in-memory — no setup needed. Edit `src/main/resources/application.properties`.

### Production (PostgreSQL)
Activate the `prod` profile and set environment variables:

```bash
export SPRING_PROFILES_ACTIVE=prod
export DATABASE_URL=jdbc:postgresql://localhost:5432/ecolearndb
export DB_USERNAME=youruser
export DB_PASSWORD=yourpassword
export JWT_SECRET=your-256-bit-secret-key
export CORS_ORIGINS=https://your-frontend-domain.com
```

---

## Running with Docker

```bash
# Build image
docker build -t ecolearn-backend .

# Run (with env vars for production)
docker run -p 8080:8080 \
  -e SPRING_PROFILES_ACTIVE=prod \
  -e DATABASE_URL=jdbc:postgresql://host:5432/ecolearndb \
  -e DB_USERNAME=user \
  -e DB_PASSWORD=pass \
  -e JWT_SECRET=your-secret \
  -e CORS_ORIGINS=https://your-frontend.com \
  ecolearn-backend
```

Or spin up the full stack with docker-compose (from repo root):
```bash
docker-compose up
```

---

## Deploying to Railway (recommended free tier)

1. Push this repo to GitHub
2. Go to [railway.app](https://railway.app) → New Project → Deploy from GitHub
3. Select `ecolearn-backend`
4. Add a PostgreSQL plugin in Railway
5. Set environment variables in Railway dashboard:
   - `SPRING_PROFILES_ACTIVE=prod`
   - `DATABASE_URL` ← copy from Railway PostgreSQL plugin
   - `DB_USERNAME`, `DB_PASSWORD`
   - `JWT_SECRET` ← generate a random 256-bit string
   - `CORS_ORIGINS` ← your frontend URL
6. Railway auto-detects the Dockerfile and deploys ✅

---

## Deploying to Render

1. Push to GitHub
2. New Web Service → Connect repo
3. Runtime: Docker
4. Add env vars same as above
5. Add a PostgreSQL database in Render, copy the connection string

---

## GitHub Actions CI

On every push to `main`, the workflow in `.github/workflows/ci.yml`:
- Builds with Maven
- Runs tests
- Uploads the JAR as an artifact

Uncomment the deploy step in the workflow to auto-deploy on Railway or Render.

---

## Project Structure

```
src/main/java/com/ecolearn/
├── EcoLearnApplication.java
├── config/
│   ├── DataSeeder.java         # Seeds demo data on startup
│   ├── GlobalExceptionHandler.java
│   └── SecurityConfig.java
├── controller/
│   ├── AdminController.java
│   ├── AuthController.java
│   ├── LessonController.java
│   ├── ProjectController.java
│   ├── ResourceController.java
│   └── UserController.java
├── dto/
│   ├── AdminStatsDto.java
│   └── AuthDtos.java
├── entity/
│   ├── Lesson.java
│   ├── Project.java
│   ├── Resource.java
│   └── User.java
├── repository/          # Spring Data JPA interfaces
├── security/
│   ├── JwtAuthFilter.java
│   └── JwtUtils.java
└── service/
    ├── AuthService.java
    ├── LessonService.java
    ├── ProjectService.java
    ├── ResourceService.java
    └── UserDetailsServiceImpl.java
```
