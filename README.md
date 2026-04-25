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
- Reservation create/update validation for overlap, closed dates, and effective opening windows (weekly + date override)
- Table order and order-line lifecycle endpoints
- Flyway-based schema creation and seed data
- API success/error envelope format for consistent frontend handling
- Immutable DTOs implemented as Java records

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
- `V5__add_user_table_and_worker_foreign_key.sql` - user table and worker-user relation
- `V6__seed_users_and_link_to_workers.sql` - seeded users, roles, and worker links
- `V7__reset_seed_user_passwords.sql` - reset seeded user passwords to a known BCrypt value
- `V8__normalize_worker_roles_to_admin_manager_staff.sql` - normalize worker roles to `ADMIN`/`MANAGER`/`STAFF`
- `V9__normalize_users_and_backfill_restaurant_basics.sql` - normalize users and backfill baseline data
- `V10__add_kitchen_order_line_lifecycle.sql` - kitchen workflow status lifecycle and timing columns
- `V11__add_opening_hour_overrides.sql` - date-based opening-hour overrides
- `V12__add_name_to_user.sql` - add persisted user display name and backfill it
- `V13__allow_overnight_opening_windows.sql` - allow weekly and override opening windows to span midnight
- `V14__seed_three_restaurants_dense_schedule.sql` - reseed three restaurants, users, floors, openings, and layout objects
- `V15__align_seed_layout_and_table_names.sql` - align seeded display names, floor labels, and table labels with the provided JSON

If migration state gets stuck after a failed run, clean the target DB objects and rerun, or repair schema history with valid DB credentials.

## API Contract

Base path: `/api/v1`

Authentication:

- JWT Bearer authentication is enabled.
- Role-based authorization is active.
- Authentication users are loaded from the database `user` table.
- User role values used for auth: `ADMIN`, `MANAGER`, `STAFF`.
- Worker assignment role values: `ADMIN`, `MANAGER`, `STAFF`.
- Login endpoint is available at `POST /api/v1/auth/login` and returns a JWT token.
- Admin/Manager user search/list endpoint is available at `GET /api/v1/auth/users?query=`.
- Admin-only user mutation endpoints are available at `PATCH /api/v1/auth/users/{userId}` and `DELETE /api/v1/auth/users/{userId}`.
- User payloads now include `name` (actual name) in addition to `username` and `role`.
- Last-admin safeguards are enforced: the final `ADMIN` cannot be demoted or deleted.
- Seeded demo users (all password: `Secret123`):
  - Tabletop Cafe: `platform.admin` -> `ADMIN`; `nat20chris`, `zoecrit` -> `MANAGER`; `bensboardroom`, `danrolls`, `dicewithalex`, `emmadraws`, `lilyluck`, `luca_lvlup`, `markthemeeple`, `miasmeeples`, `noahplays`, `sophiestrategy` -> `STAFF`
  - Neon Basil: `nat20chris` -> `MANAGER`; `kaibasil`, `zoeneon`, `leofusion`, `aishaeats`, `jadenflavor`, `mayamixx`, `theospice`, `ariabites`, `nicofresh`, `lunastreetfood` -> `STAFF`
  - Velour and Vine: `renatavino` -> `MANAGER`; `vinomoretti`, `clairevelour`, `jlreserve`, `sofiawinecraft`, `etiennefine`, `bellavine`, `marc_cellar`, `camillepairing`, `lucasommelier`, `amelievelvet`, `vdwinehouse` -> `STAFF`

Kitchen order-line status lifecycle:

- `PENDING` - newly incoming ticket
- `IN_PROGRESS` - accepted and being worked
- `IN_PREP` - actively cooking/prepping
- `READY_FOR_SERVER` - ready for waiter pickup
- `SERVED` - served, hidden from active kitchen queue
- `VOID` - canceled/voided line

Role behavior:

- `GET /api/v1/**` -> `ADMIN`, `MANAGER`, `STAFF`
- Reservation and table order writes (`POST`, `PATCH`, `DELETE` under `/api/v1/restaurants/*/reservations/**` and `/api/v1/restaurants/*/tables/**`) -> `ADMIN`, `MANAGER`, `STAFF`
- Auth user writes (`PATCH`, `DELETE` under `/api/v1/auth/users/**`) -> `ADMIN`
- Other writes (`POST`, `PUT`, `PATCH`, `DELETE` under `/api/v1/**`) -> `ADMIN`, `MANAGER`

DTO conventions:

- Request/response DTOs are Java `record` types.
- Path-scoped IDs are provided by URL path variables, not duplicated in create request bodies.

Create request body examples (current contract):

- `POST /api/v1/restaurants`

```json
{
  "name": "Downtown Bistro"
}
```

- `POST /api/v1/restaurants/{restaurantId}/workers`

```json
{
  "userId": "00000000-0000-0000-0000-000000000000",
  "name": "Alice Anderson",
  "role": "STAFF"
}
```

- `POST /api/v1/auth/login`

```json
{
  "username": "platform.admin",
  "password": "Secret123"
}
```

Response:

```json
{
  "data": {
    "token": "<jwt-token>",
    "tokenType": "Bearer",
    "expiresAt": "2026-03-25T12:00:00Z",
    "userId": "00000000-0000-0000-0000-000000000000",
    "username": "platform.admin",
    "role": "ADMIN"
  },
  "meta": {
    "requestId": null,
    "timestamp": "2026-03-24T12:00:00Z"
  }
}
```

Authenticated API calls must send:

```text
Authorization: Bearer <jwt-token>
```

- `POST /api/v1/restaurants/{restaurantId}/floors`

```json
{
  "name": "Main Hall",
  "width": 2200,
  "height": 1400,
  "canvasZoom": 1.0,
  "canvasPosX": 160,
  "canvasPosY": 90
}
```

- `POST /api/v1/restaurants/{restaurantId}/floors/{floorId}/objects`

```json
{
  "type": "square_table",
  "x": 120,
  "y": 180,
  "width": 80,
  "height": 80,
  "rotation": 0,
  "scaleX": 1,
  "scaleY": 1,
  "metadata": "{\"label\":\"T-01\",\"seats\":4}"
}
```

- `POST /api/v1/restaurants/{restaurantId}/menu-folders`

```json
{
  "parentFolderId": null,
  "name": "Drinks",
  "sortOrder": 0
}
```

- `POST /api/v1/restaurants/{restaurantId}/menu-items`

```json
{
  "folderId": "00000000-0000-0000-0000-000000000000",
  "name": "Espresso",
  "price": 2.5,
  "sortOrder": 0
}
```

- `PUT /api/v1/restaurants/{restaurantId}/opening-hours/{dayOfWeek}`

```json
{
  "openTime": "10:00:00",
  "closeTime": "22:00:00",
  "closed": false
}
```

- `POST /api/v1/restaurants/{restaurantId}/tables/{tableObjectId}/orders`

```json
{
  "workerId": "00000000-0000-0000-0000-000000000000",
  "status": "OPEN"
}
```

- `POST /api/v1/restaurants/{restaurantId}/tables/{tableObjectId}/orders/{orderId}/lines`

```json
{
  "itemName": "Espresso",
  "quantity": 2,
  "unitPrice": 2.5,
  "note": "No sugar",
  "placedByWorkerId": "00000000-0000-0000-0000-000000000000",
  "placedByWorkerNameSnapshot": "Alice",
  "status": "PENDING"
}
```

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

### Auth

- `POST /api/v1/auth/login`
- `POST /api/v1/auth/register`
- `GET /api/v1/auth/users?query=`
- `PATCH /api/v1/auth/users/{userId}`
- `DELETE /api/v1/auth/users/{userId}`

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
- `GET /api/v1/restaurants/{restaurantId}/opening-hours/overrides`
- `PUT /api/v1/restaurants/{restaurantId}/opening-hours/overrides/{serviceDate}`
- `DELETE /api/v1/restaurants/{restaurantId}/opening-hours/overrides/{serviceDate}`

### Worker

- `GET /api/v1/restaurants/{restaurantId}/workers`
- `GET /api/v1/restaurants/{restaurantId}/workers/{workerId}`
- `POST /api/v1/restaurants/{restaurantId}/workers`
- `PATCH /api/v1/restaurants/{restaurantId}/workers/{workerId}`
- `DELETE /api/v1/restaurants/{restaurantId}/workers/{workerId}`

### Menu Folder

- `GET /api/v1/restaurants/{restaurantId}/menu-folders?parentId=`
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
- `GET /api/v1/restaurants/{restaurantId}/tables/{tableObjectId}/reservation-status?at=`

Reservation write rules:

- `POST` and `PATCH` reject overlapping windows for the same table.
- `POST` and `PATCH` reject reservations outside effective opening hours.
- Effective opening hours are resolved by date override first, then weekly day settings.
- Closed override dates and closed weekly days reject reservation writes.
- Overnight opening windows are supported (example: `22:00` to `04:00`), and cross-midnight reservations are allowed only when fully inside a valid opening window.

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

### Kitchen

- `GET /api/v1/restaurants/{restaurantId}/kitchen/order-lines`
- `GET /api/v1/restaurants/{restaurantId}/kitchen/order-lines?includeServed=true`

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

## Migration Notes

If you are integrating an older frontend/client, check these contract changes:

- DTOs are immutable Java records (no mutable request setters).
- Create endpoints that are path-scoped no longer duplicate parent IDs in request bodies.
  - Example: `CreateWorkerRequest` contains `userId`, `name`, and `role`; `restaurantId` comes from `/restaurants/{restaurantId}`.
  - Example: floor/object/order create endpoints follow the same rule for `restaurantId`, `floorId`, and `tableObjectId`.
- Service/controller internals now pass path IDs explicitly and treat request DTOs as immutable values.

