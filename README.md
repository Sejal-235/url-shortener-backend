# URL Shortener Backend API

A backend-only URL shortener built with Java 17, Spring Boot, Spring Data JPA and MySQL. Test it with Postman; no frontend is included.

## Features
- Convert long HTTP/HTTPS URLs into short links.
- Generate random 7-character codes and check for existing codes.
- Redirect short links to original URLs (HTTP 302).
- Track click counts.
- Optional expiry date.
- View URL statistics and delete a short link.
- Request validation and centralized exception handling.

## Requirements
- JDK 17+
- Maven 3.6+
- MySQL 8+
- Postman (for API testing)

## Run locally
1. Create a MySQL database (optional because `createDatabaseIfNotExist=true` is configured):
   ```sql
   CREATE DATABASE url_shortener;
   ```
2. Open `src/main/resources/application.properties` and set your MySQL username/password, or set environment variables:
   - `DB_URL`
   - `DB_USERNAME`
   - `DB_PASSWORD`
   - `APP_BASE_URL`
3. Import the project as **Existing Maven Project** in Eclipse.
4. Run `UrlShortenerApplication.java` as **Java Application** or run:
   ```bash
   mvn spring-boot:run
   ```
5. Server runs at `http://localhost:8080`.

> For local testing, the generated short URL uses `http://localhost:8080`. Other devices cannot open localhost links; deploy the app and set `APP_BASE_URL` to its public domain for real sharing.

## API examples

### 1. Create a short URL
`POST http://localhost:8080/api/shorten`

Header: `Content-Type: application/json`

Body:
```json
{
  "originalUrl": "https://www.example.com/articles/java-spring-boot",
  "expiresAt": null
}
```

Example response:
```json
{
  "originalUrl": "https://www.example.com/articles/java-spring-boot",
  "shortUrl": "http://localhost:8080/aB12xYz",
  "shortCode": "aB12xYz",
  "createdAt": "2026-12-18T20:00:00",
  "expiresAt": null
}
```
The short code in the response is generated dynamically; your result will differ.

### 2. Redirect
Open the returned short URL in a browser, or send:
`GET http://localhost:8080/{shortCode}`

The API responds with HTTP **302 Found** and a `Location` header containing the original URL.

### 3. View click statistics
`GET http://localhost:8080/api/urls/{shortCode}/stats`

### 4. Delete a short URL
`DELETE http://localhost:8080/api/urls/{shortCode}`

## Database
Spring Data JPA creates/updates the `short_urls` table automatically in development. Main columns:
- `id`
- `original_url`
- `short_code`
- `created_at`
- `expires_at`
- `click_count`

## Suggested GitHub repository description
"Backend-only URL Shortener REST API built with Java, Spring Boot, Spring Data JPA and MySQL. Supports unique short-code generation, URL redirection, expiry dates and click analytics."

## Important learning points for interviews
Be ready to explain:
- Controller-Service-Repository layered architecture.
- How short codes are generated and checked for uniqueness.
- Why redirects use HTTP 302.
- How JPA maps the entity to a MySQL table.
- How expiry validation and click counting work.
- Why a database unique constraint is important.

## Current project scope
This is a learning/portfolio starter project. Before production use, add stronger concurrency-safe code allocation/retry handling, rate limiting, abuse and malware checks, URL allow/block policies, authentication for management endpoints, and automated integration tests. Do not expose private database credentials in GitHub.
