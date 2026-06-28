# HUA Covid-19 Tracker

This project is now a playable Spring Boot + React rewrite of the original Spring MVC/JSP thesis app. It implements the original core tracker flows (lectures, seat positions, users, and COVID case reporting) as a demo application; the username/password login flow is implemented with Spring Security HTTP Basic for the React client.

## What changed

- Spring Boot 4.1.0 serves the REST API and the React UI from one application.
- A real Vite React app lives in `frontend/` and pins React 19.2.7; Spring Boot also serves the checked-in static fallback from `src/main/resources/static/index.html`.
- H2 in-memory storage is enabled by default, which makes the project easy to run locally.
- Demo users, lectures, seat positions, and COVID cases are seeded at startup.
- Seeded login credentials are `admin` / `admin` and `it2024001` / `student`.

## Run the Spring Boot app

```bash
mvn spring-boot:run
```

Open <http://localhost:8080>.

## Run the React app in development

In one terminal, run the Spring Boot API:

```bash
mvn spring-boot:run
```

In another terminal, start Vite:

```bash
cd frontend
npm install
npm run dev
```

Open the Vite URL, usually <http://localhost:5173>. Vite proxies `/api` requests to Spring Boot on port 8080.

## Build the React app into Spring Boot static assets

```bash
cd frontend
npm install
npm run build
```

The Vite build writes to `src/main/resources/static`, so Spring Boot can serve the built React app.

The H2 console is available at <http://localhost:8080/h2-console> with JDBC URL `jdbc:h2:mem:hua_tracker`, username `sa`, and an empty password.

## API

All `/api/**` endpoints require HTTP Basic authentication.

- `GET /api/me`
- `GET /api/dashboard`
- `POST /api/users`
- `POST /api/lectures`
- `POST /api/covid-cases`
- `POST /api/lectures/{lectureId}/positions`
