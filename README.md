# Curioziti

Social app for cultural discovery.

`main` is the stable branch. The Spring Boot backend, session authentication, and later CI work land through pull requests.

## Local setup

1. Copy `.env.example` to `.env` and fill in the database values.
2. Start Postgres with `docker compose up -d`.
3. Run the backend from `backend/` with `./mvnw spring-boot:run`.

`.env` stays on your machine and is not committed.
