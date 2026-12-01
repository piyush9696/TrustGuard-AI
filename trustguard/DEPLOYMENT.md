# Backend deployment

The backend is a Java 17 Spring Boot service. In Render, set the service root directory to `trustguard/` and use its `Dockerfile`. Spring Boot listens on the platform-provided `PORT`; Render currently supplies `10000` by default, while the application falls back to `8080` for local runs. Configure the Render health check path as `/api/health`.

## Required environment variables

| Variable | Value |
| --- | --- |
| `SPRING_DATASOURCE_URL` | JDBC URL for a persistent PostgreSQL database, for example `jdbc:postgresql://host:5432/trustguard?sslmode=require` |
| `DB_USERNAME` | PostgreSQL username |
| `DB_PASSWORD` | PostgreSQL password |
| `REDIS_URL` | Redis connection URL, e.g. `rediss://:password@host:port` when the provider requires TLS |
| `JWT_SECRET` | Long, random secret (at least 32 bytes for HS256); keep it private and stable across deploys |
| `GROQ_API_KEY` | API key used for AI scam analysis |
| `FRONTEND_ORIGIN` | Exact deployed frontend origin, e.g. `https://your-app.example`; multiple origins can be comma-separated |

Optional settings include `PORT`, `JWT_EXPIRATION_MS` (default `86400000`), `WEBRISK_API_KEY`, and `JPA_DDL_AUTO` (default `update`). Set `JPA_DDL_AUTO=validate` after introducing managed database migrations. Do not use an ephemeral database volume for user data.

For Render Postgres, use the database's **internal** connection details when the web service and database share a region. Build `SPRING_DATASOURCE_URL` in JDBC form (`jdbc:postgresql://<internal-host>:5432/<database-name>`), and set `DB_USERNAME` and `DB_PASSWORD` from the same database. Render's connection strings use a `postgres://` URL format; the application currently expects a JDBC URL and separate credentials. Internal Render Postgres connections do not require TLS by default; add `?sslmode=require` if you choose to require TLS.

## Frontend connection

The frontend must be built with `VITE_API_BASE_URL` set to the backend's public origin, without a trailing slash, such as `https://api.example.com`. The frontend's API client supports this setting; without it, requests remain same-origin and require the frontend host to proxy `/api` to this service. Set the same frontend origin in the backend's `FRONTEND_ORIGIN` variable, then rebuild/redeploy the frontend if its deployed build predates this setting.

## Local container build

From this directory, run `docker build -t trustguard-backend .`. Start the container with the required variables above and make PostgreSQL and Redis reachable from its network. Do not commit production secrets to this repository.
