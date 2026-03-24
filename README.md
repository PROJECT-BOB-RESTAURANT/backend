# BOB Backend

Spring Boot backend for restaurant, floor, menu, reservation, and table order management.

## Features

- Restaurant CRUD with scoped subresources
- Floor and floor-object management, including bulk upsert
- Opening hour management with single-day and weekly bulk update
- Worker CRUD by restaurant
- Menu folder CRUD, child listing, and tree endpoint
- Menu item CRUD and restaurant-wide listing
- Reservation CRUD, day/floor/table filtering, table status endpoint
- Table order and order-line lifecycle endpoints
- Flyway-based schema creation and seed data
- API success/error envelope format for consistent frontend handling

## Architecture

Backend package structure:

- `src/main/java/com/bob/backend/controller` - REST API endpoints
- `src/main/java/com/bob/backend/service` - business logic and orchestration
- `src/main/java/com/bob/backend/repository` - Spring Data JPA repositories
- `src/main/java/com/bob/backend/entity` - JPA entities
- `src/main/java/com/bob/backend/dto` - request/response DTOs
- `src/main/java/com/bob/backend/mapper` - entity to DTO mapping
- `src/main/java/com/bob/backend/exception` - custom exceptions and global handler
- `src/main/java/com/bob/backend/config` - application/security configuration
- `src/main/java/com/bob/backend/validation` - custom bean validation annotations and validators
- `src/main/resources/db/migration` - Flyway SQL migrations

## Tech Stack

- Java 21
- Spring Boot 4.0.3
- Spring Web MVC, Validation, Data JPA, Security
- Hibernate ORM
- MariaDB + Flyway
- Lombok

## Prerequisites

- JDK 21
- Maven wrapper (`mvnw.cmd`)
- MariaDB running locally

## Environment Configuration

Current defaults from `src/main/resources/application.properties`:

- DB URL: `jdbc:mariadb://localhost:3306/bob`
- DB user: `bob`
- DB password: `bobpass`
- `spring.jpa.hibernate.ddl-auto=validate`
- Flyway enabled at `classpath:db/migration`

You need to create the database and user before first run.

```sql
CREATE DATABASE bob CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci;
CREATE USER 'bob'@'localhost' IDENTIFIED BY 'bobpass';
GRANT ALL PRIVILEGES ON bob.* TO 'bob'@'localhost';
FLUSH PRIVILEGES;
```

## Run Backend

```powershell
.\mvnw.cmd clean spring-boot:run
```

App base URL: `http://localhost:8080`

## Database and Migrations

Flyway migrations:

- `V1__create_initial_schema.sql` - tables, PK/FK, checks, indexes
- `V2__seed_initial_data.sql` - initial records
- `V3__normalize_seed_floor_object_types.sql` - floor object type normalization
- `V4__seed_additional_floor_layout_objects.sql` - additional floor-object data

If migration state gets stuck after a failed run, clean the target DB objects and rerun, or repair schema history with valid DB credentials.

## API Contract

Base path: `/api/v1`

Success payload:

```json
{
  "data": {},
  "meta": {
    "requestId": null,
    "timestamp": "2026-03-24T12:00:00Z"
  }
}
```

Error payload:

```json
{
  "error": {
    "code": "RESOURCE_NOT_FOUND",
    "message": "...",
    "details": []
  },
  "meta": {
    "requestId": null,
    "timestamp": "2026-03-24T12:00:00Z"
  }
}
```

## Endpoint Overview

### Restaurant

- `GET /api/v1/restaurants`
- `GET /api/v1/restaurants/{restaurantId}`
- `POST /api/v1/restaurants`
- `PATCH /api/v1/restaurants/{restaurantId}`
- `DELETE /api/v1/restaurants/{restaurantId}`

### Floor

- `GET /api/v1/restaurants/{restaurantId}/floors`
- `GET /api/v1/restaurants/{restaurantId}/floors/{floorId}`
- `POST /api/v1/restaurants/{restaurantId}/floors`
- `PATCH /api/v1/restaurants/{restaurantId}/floors/{floorId}`
- `DELETE /api/v1/restaurants/{restaurantId}/floors/{floorId}`

### Floor Object

- `GET /api/v1/restaurants/{restaurantId}/floors/{floorId}/objects`
- `GET /api/v1/restaurants/{restaurantId}/floors/{floorId}/objects/{objectId}`
- `POST /api/v1/restaurants/{restaurantId}/floors/{floorId}/objects`
- `PATCH /api/v1/restaurants/{restaurantId}/floors/{floorId}/objects/{objectId}`
- `DELETE /api/v1/restaurants/{restaurantId}/floors/{floorId}/objects/{objectId}`
- `PUT /api/v1/restaurants/{restaurantId}/floors/{floorId}/objects:bulk-upsert`

### Opening Hour

- `GET /api/v1/restaurants/{restaurantId}/opening-hours`
- `GET /api/v1/restaurants/{restaurantId}/opening-hours/{dayOfWeek}`
- `PUT /api/v1/restaurants/{restaurantId}/opening-hours/{dayOfWeek}`
- `PUT /api/v1/restaurants/{restaurantId}/opening-hours`
- `PATCH /api/v1/restaurants/{restaurantId}/opening-hours/{id}`

### Worker

- `GET /api/v1/restaurants/{restaurantId}/workers`
- `GET /api/v1/restaurants/{restaurantId}/workers/{workerId}`
- `POST /api/v1/restaurants/{restaurantId}/workers`
- `PATCH /api/v1/restaurants/{restaurantId}/workers/{workerId}`
- `DELETE /api/v1/restaurants/{restaurantId}/workers/{workerId}`

### Menu Folder

- `GET /api/v1/restaurants/{restaurantId}/menu-folders`
- `GET /api/v1/restaurants/{restaurantId}/menu-folders/{folderId}`
- `GET /api/v1/restaurants/{restaurantId}/menu-folders/tree`
- `POST /api/v1/restaurants/{restaurantId}/menu-folders`
- `PATCH /api/v1/restaurants/{restaurantId}/menu-folders/{folderId}`
- `DELETE /api/v1/restaurants/{restaurantId}/menu-folders/{folderId}`

### Menu Item

- `GET /api/v1/restaurants/{restaurantId}/menu-items?folderId={folderId}`
- `GET /api/v1/restaurants/{restaurantId}/menu-items/all`
- `GET /api/v1/restaurants/{restaurantId}/menu-folders/{folderId}/menu-items/{itemId}`
- `POST /api/v1/restaurants/{restaurantId}/menu-items`
- `PATCH /api/v1/restaurants/{restaurantId}/menu-folders/{folderId}/menu-items/{itemId}`
- `DELETE /api/v1/restaurants/{restaurantId}/menu-folders/{folderId}/menu-items/{itemId}`

### Reservation

- `GET /api/v1/restaurants/{restaurantId}/reservations?day=&floorId=&tableObjectId=`
- `GET /api/v1/restaurants/{restaurantId}/reservations/{reservationId}`
- `POST /api/v1/restaurants/{restaurantId}/reservations`
- `PATCH /api/v1/restaurants/{restaurantId}/reservations/{reservationId}`
- `DELETE /api/v1/restaurants/{restaurantId}/reservations/{reservationId}`
- `GET /api/v1/restaurants/{restaurantId}/tables/{tableObjectId}/reservations`
- `GET /api/v1/restaurants/{restaurantId}/tables/{tableObjectId}/reservations/window?from=&to=`
- `GET /api/v1/restaurants/{restaurantId}/tables/{tableObjectId}/reservation-status`

### Table Order

- `GET /api/v1/restaurants/{restaurantId}/tables/{tableObjectId}/orders`
- `GET /api/v1/restaurants/{restaurantId}/tables/{tableObjectId}/orders/open`
- `GET /api/v1/restaurants/{restaurantId}/tables/{tableObjectId}/orders/{orderId}`
- `POST /api/v1/restaurants/{restaurantId}/tables/{tableObjectId}/orders`
- `PATCH /api/v1/restaurants/{restaurantId}/tables/{tableObjectId}/orders/{orderId}`
- `DELETE /api/v1/restaurants/{restaurantId}/tables/{tableObjectId}/orders/{orderId}`
- `GET /api/v1/restaurants/{restaurantId}/tables/{tableObjectId}/orders/{orderId}/lines`
- `GET /api/v1/restaurants/{restaurantId}/tables/{tableObjectId}/orders/{orderId}/lines/{lineId}`
- `POST /api/v1/restaurants/{restaurantId}/tables/{tableObjectId}/orders/{orderId}/lines`
- `PATCH /api/v1/restaurants/{restaurantId}/tables/{tableObjectId}/orders/{orderId}/lines/{lineId}`
- `DELETE /api/v1/restaurants/{restaurantId}/tables/{tableObjectId}/orders/{orderId}/lines/{lineId}`
- `GET /api/v1/restaurants/{restaurantId}/tables/{tableObjectId}/orders/{orderId}/total`

## Quick Postman Check

Example request:

```http
GET http://localhost:8080/api/v1/restaurants
```

Expected: HTTP 200 with `ApiEnvelope<List<RestaurantResponse>>`.

## Frontend Integration Notes

Frontend source is not included in this workspace. Current backend contract assumptions:

- All API responses use envelope objects
- IDs are UUID strings
- Date-time fields use ISO-8601 timestamps
- API base URL should target `http://localhost:8080/api/v1`

