# URL Shortener Backend

A backend application developed using Java, Spring Boot, and MySQL that converts long URLs into short, easy-to-share links.

Users can generate random short URLs or create their own custom short codes. The application redirects users to the original URL and tracks the number of clicks.

## Project Overview

The URL Shortener is a REST API-based backend application designed to simplify long URLs.

For example:

**Original URL:**
`https://www.wikipedia.org`

**Short URL:**
`http://localhost:8081/VGQS5IA`

When a user opens the short URL, the application redirects them to the original website.

## Technologies Used

- Java 21
- Spring Boot 3.4.5
- Spring Data JPA
- Hibernate
- MySQL 8
- Maven
- REST APIs
- Swagger / OpenAPI
- Postman
- Git and GitHub

## Architecture

The project follows a layered architecture.

```text
          Client (Postman / Browser)
                    |
                    v
              Controller
                    |
                    v
                Service
             (Business Logic)
                    |
                    v
               Repository
                    |
                    v
                MySQL DB
```

### Layers Explained

1. **Controller Layer:** Handles HTTP requests and sends responses to clients.
2. **Service Layer:** Contains business logic such as short code generation, URL validation, redirection, expiration, and click tracking.
3. **Repository Layer:** Communicates with the MySQL database using Spring Data JPA.
4. **Entity Layer:** Represents the database table and its fields.
5. **Exception Layer:** Handles errors such as invalid URLs, duplicate custom codes, and expired or missing URLs.

## Features

- Generate random 7-character short URLs.
- Create custom short URLs.
- Validate custom codes (3–20 alphanumeric characters).
- Prevent duplicate custom short codes.
- Redirect short URLs to original URLs.
- Track URL click counts.
- View details of a short URL.
- Retrieve all saved URLs.
- Delete short URLs.
- Automatically expire URLs after 7 days.
- Validate original URLs.
- Global exception handling.
- URL analytics API.
- Swagger API documentation.

## REST API Endpoints

| Method | Endpoint | Description |
|---|---|---|
| POST | `/api/shorten` | Create a short URL |
| GET | `/{shortCode}` | Redirect to original URL |
| GET | `/api/urls/{shortCode}` | Get URL details |
| GET | `/api/urls` | Get all URLs |
| DELETE | `/api/urls/{shortCode}` | Delete a URL |
| GET | `/api/analytics` | Get URL analytics |

## Sample API Request

**POST** `/api/shorten`

```json
{
  "originalUrl": "https://www.google.com",
  "customCode": "google123"
}
```

The `customCode` field is optional. If omitted, the application generates a random short code.

## Sample API Response

```json
{
  "shortCode": "google123",
  "originalUrl": "https://www.google.com",
  "shortUrl": "http://localhost:8081/google123"
}
```

## Database Design

**Database:** `url_shortener`

**Table:** `short_urls`

| Column | Description |
|---|---|
| id | Primary key |
| original_url | Original long URL |
| short_code | Unique short code |
| click_count | Number of clicks |
| created_at | URL creation date |
| expires_at | URL expiration date |

## URL Analytics

The analytics API provides:

- Total URLs created
- Total clicks
- Active URLs
- Expired URLs

## Exception Handling

The application handles errors such as:

- Invalid original URL (400 Bad Request)
- Duplicate custom short code (400 Bad Request)
- Short URL not found (404 Not Found)
- Expired short URL (404 Not Found)

## How to Run the Project Locally

1. Clone the repository.

```bash
git clone https://github.com/Sejal-235/url-shortener-backend.git
```

2. Open the project in Eclipse or IntelliJ IDEA.

3. Create a MySQL database.

```sql
CREATE DATABASE url_shortener;
```

4. Configure database connection properties in `application.properties`.

5. Set the `DB_PASSWORD` environment variable with your MySQL password.

6. Run the main Spring Boot application:

`UrlShortenerApplication.java`

7. The application runs on:

`http://localhost:8081`

## Swagger Documentation

After starting the application, open:

`http://localhost:8081/swagger-ui/index.html`

## Testing

All REST API endpoints were tested using Postman.

## Author

**Sejal Chaudhari**

Computer Engineering Student

GitHub: https://github.com/Sejal-235
