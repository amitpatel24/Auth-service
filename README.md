# Auth Service (Spring Boot)

Minimal Auth microservice that supports signup and login and issues JWT tokens.

## Run locally

1. Ensure Postgres is running and reachable at jdbc:postgresql://localhost:5432/authdb
2. Build: `mvn clean package -DskipTests`
3. Run: `java -jar target/auth-service-0.0.1-SNAPSHOT.jar`

## Endpoints

- POST /auth/signup  { username, email, password }
- POST /auth/login   { username, password }

The service returns `{ accessToken, tokenType }`.

## Configuration
- JWT secret: Set `JWT_SECRET` environment variable (default: "change-me-please")
- JWT expiration: 3 hours (10800 seconds)
- Kafka topic: Configure `app.kafka.user-topic` for user events

## Notes
- Use HTTPS in production and rotate secrets
- Updated to use JJWT 0.12.6 for JWT token handling

## Instructions

1. Place this `docker-compose.yml` in the **root of auth-service**.
2. Build and start:
   ```bash
   docker compose up --build
   ```
3. Access Auth service at `http://localhost:8081`.

You now have:
- Postgres running for auth service
- Auth service container connected to DB
- Kafka/Zookeeper running (future services can publish/consume events)