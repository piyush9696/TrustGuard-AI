# TrustGuard AI

TrustGuard AI helps identify suspicious messages and URLs. It combines rule-based checks, Google Web Risk threat intelligence, and Groq-powered analysis to produce a risk assessment and recommendations.

- **Live application:** [trust-guard-ai-five.vercel.app](https://trust-guard-ai-five.vercel.app)
- **Backend health:** [trustguard-ai-u6wa.onrender.com/api/health](https://trustguard-ai-u6wa.onrender.com/api/health)
- **Source code:** [github.com/piyush9696/TrustGuard-AI](https://github.com/piyush9696/TrustGuard-AI)

> The backend runs on Render’s free instance and may take around 50 seconds to respond after a period of inactivity.

## Features

- Account registration and login with JWT authentication
- BCrypt password hashing
- Message and URL risk analysis
- Rule-based detection and Google Web Risk checks
- Groq-powered analysis with risk scores, red flags, explanations, and recommendations
- Redis-backed rate limiting
- PostgreSQL persistence
- React web client and Spring Boot REST API

## Technology

| Component | Stack |
| --- | --- |
| Backend | Java 17, Spring Boot, Spring Security, Spring Data JPA, Hibernate, Maven |
| Database | PostgreSQL |
| Rate limiting | Redis |
| Frontend | React, Vite, JavaScript, CSS |
| Integrations | Groq API, Google Web Risk API |
| Deployment | Render (backend), Vercel (frontend) |

## Repository layout

```text
TrustGuard-AI/
├── README.md
└── trustguard/
    ├── Dockerfile
    ├── DEPLOYMENT.md
    ├── pom.xml
    ├── src/                     # Spring Boot application and tests
    └── trustguard-frontend/
        ├── package.json
        └── src/                 # React and Vite application
```

## Run locally

### Prerequisites

- Java 17 and Maven
- Node.js and npm
- PostgreSQL
- Redis (Docker can run a local Redis instance)

### 1. Clone the repository

```bash
git clone https://github.com/piyush9696/TrustGuard-AI.git
cd TrustGuard-AI
```

### 2. Prepare PostgreSQL and Redis

Create a PostgreSQL database named `trustguard`:

```sql
CREATE DATABASE trustguard;
```

To start local Redis with Docker:

```bash
docker run --name trustguard-redis -p 6379:6379 -d redis
```

If the container already exists, start it with `docker start trustguard-redis`.

### 3. Configure backend environment variables

Set these variables in your terminal or IDE run configuration. Do not commit credentials or API keys.

| Variable | Purpose |
| --- | --- |
| `SPRING_DATASOURCE_URL` | PostgreSQL JDBC URL, for example `jdbc:postgresql://localhost:5432/trustguard` |
| `DB_USERNAME` | PostgreSQL role/user |
| `DB_PASSWORD` | PostgreSQL password |
| `JWT_SECRET` | Private signing secret, at least 32 bytes for HS256 |
| `GROQ_API_KEY` | Groq API key used for AI analysis |
| `REDIS_URL` | Redis URL; local default is `redis://localhost:6379` |
| `WEBRISK_API_KEY` | Optional Google Web Risk API key |
| `FRONTEND_ORIGIN` | Allowed frontend origin; local default is `http://localhost:5173` |

Optional backend settings include `PORT` (defaults to `8080` locally), `JWT_EXPIRATION_MS` (defaults to `86400000`), and `JPA_DDL_AUTO` (defaults to `update`). Keep the same `JWT_SECRET` across backend restarts if existing login tokens should remain valid.

For Upstash Redis, use its TLS connection URL (`rediss://...`) as `REDIS_URL`. For production, use the JDBC URL and credentials from the same PostgreSQL database.

### 4. Start the backend

From the repository root:

```bash
cd trustguard
mvn spring-boot:run
```

The backend listens on `http://localhost:8080` by default. The health endpoint is `http://localhost:8080/api/health`.

### 5. Start the frontend

In a second terminal:

```bash
cd trustguard/trustguard-frontend
npm install
npm run dev
```

Open [http://localhost:5173](http://localhost:5173). Vite proxies local `/api` requests to the backend on port `8080`.

For a deployed frontend build, set `VITE_API_BASE_URL` to the backend’s public origin, without a trailing slash. This value is included in browser code, so it must not contain credentials or API keys. The backend’s `FRONTEND_ORIGIN` must be set to the exact deployed frontend origin, for example `https://trust-guard-ai-five.vercel.app`.

## API overview

Base URL for the deployed backend: `https://trustguard-ai-u6wa.onrender.com`

| Method | Endpoint | Authentication | Description |
| --- | --- | --- | --- |
| `GET` | `/api/health` | No | Service health check |
| `POST` | `/api/auth/register` | No | Create an account |
| `POST` | `/api/auth/login` | No | Log in and receive a JWT |
| `POST` | `/api/analyze` | JWT | Analyze suspicious text or a URL |

Registration request:

```json
{
  "username": "example-user",
  "email": "user@example.com",
  "password": "at-least-8-characters"
}
```

Login request:

```json
{
  "email": "user@example.com",
  "password": "your-password"
}
```

Analysis request:

```http
POST /api/analyze
Authorization: Bearer <JWT>
Content-Type: application/json
```

```json
{
  "text": "Paste suspicious message text or a URL here"
}
```

The analysis response includes `threatDetected`, `confidence`, `category`, `redFlags`, `explanation`, `recommendation`, and `riskScore`. Analysis input is limited to 5,000 characters.

## Deployment

The backend’s multi-stage Docker build and Render setup are documented in [`trustguard/DEPLOYMENT.md`](trustguard/DEPLOYMENT.md). The backend uses Render’s assigned `PORT` and exposes `/api/health` for health checks. The frontend is deployed separately on Vercel.

## Security and disclaimer

- Keep database credentials, `JWT_SECRET`, `GROQ_API_KEY`, and `WEBRISK_API_KEY` in the deployment platform’s secret environment settings.
- Do not put secrets in frontend `VITE_*` variables; Vite exposes those values to the browser.
- TrustGuard AI is an educational and defensive cybersecurity project. Its results are indicators, not a guarantee that content is malicious or safe. Verify suspicious activity through trusted channels.

## Author

[Piyush Shukla](https://github.com/piyush9696)
