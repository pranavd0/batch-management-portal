# API Documentation — `batch-management-portal`

## Base URL

```text
http://localhost:8080
```

## Headers

For endpoints accepting a JSON request body (`POST`, `PUT`):

```http
Content-Type: application/json
```

---

## Endpoints Summary

| Operation | HTTP Method | Endpoint | Success Status | Error Statuses |
| :--- | :--- | :--- | :--- | :--- |
| Health Check | `GET` | `/check` (also `/Check`) | `200 OK` | — |
| Add Batch | `POST` | `/batches` | `201 Created` | `400 Bad Request` |
| Display All Batches | `GET` | `/batches` | `200 OK` | `404 Not Found` |
| Search Batch by ID | `GET` | `/batches/id/{id}` | `200 OK` | `400 Bad Request`, `404 Not Found` |
| Update Batch by ID | `PUT` | `/batches/id/{id}` | `200 OK` | `400 Bad Request`, `404 Not Found` |
| Delete Batch by ID | `DELETE` | `/batches/id/{id}` | `204 No Content` | `400 Bad Request`, `404 Not Found` |

---

## Endpoint Details

### 1. Health Check

- **Method:** `GET`
- **URL:** `/check` (alias: `/Check`)
- **Description:** Verifies that the Spring Boot application is live and accepting HTTP requests.

**Sample Response (`200 OK`):**

```text
batch-management-portal is Live
```

---

### 2. Add Batch

- **Method:** `POST`
- **URL:** `/batches`
- **Description:** Validates and persists a new batch entry in MongoDB.

**Sample JSON Request:**

```json
{
  "name": "Java Full Stack",
  "fees": 25000
}
```

**Sample JSON Response (`201 Created`):**

```json
{
  "id": "65f1a2b3c4d5e6f708192a3b",
  "name": "Java Full Stack",
  "fees": 25000
}
```

**Validation Rules (`400 Bad Request`):**
- `name` must not be `null` or blank.
- `fees` must be `>= 0`.

---

### 3. Display All Batches

- **Method:** `GET`
- **URL:** `/batches`
- **Description:** Retrieves all batch records from the `BatchDetails` collection.

**Sample JSON Response (`200 OK`):**

```json
[
  {
    "id": "65f1a2b3c4d5e6f708192a3b",
    "name": "Java Full Stack",
    "fees": 25000
  },
  {
    "id": "65f1a2b3c4d5e6f708192a3c",
    "name": "Python Automation",
    "fees": 22000
  }
]
```

**Empty Collection Response (`404 Not Found`):** Returns HTTP `404` with no body when no batch records exist.

---

### 4. Search Batch by ID

- **Method:** `GET`
- **URL:** `/batches/id/{id}`
- **Path Parameter:** `id` — 24-character hexadecimal MongoDB `ObjectId`

**Sample JSON Response (`200 OK`):**

```json
{
  "id": "65f1a2b3c4d5e6f708192a3b",
  "name": "Java Full Stack",
  "fees": 25000
}
```

**Invalid ObjectId Response (`400 Bad Request`):**

```json
{
  "error": "Invalid batch ID format. Expected a 24-character hexadecimal ObjectId."
}
```

**Missing Record (`404 Not Found`):** Returns HTTP `404` if no matching record exists.

---

### 5. Update Batch by ID

- **Method:** `PUT`
- **URL:** `/batches/id/{id}`
- **Path Parameter:** `id` — 24-character hexadecimal MongoDB `ObjectId`

**Sample JSON Request:**

```json
{
  "name": "Java Full Stack Pro",
  "fees": 28000
}
```

**Sample JSON Response (`200 OK`):**

```json
{
  "id": "65f1a2b3c4d5e6f708192a3b",
  "name": "Java Full Stack Pro",
  "fees": 28000
}
```

---

### 6. Delete Batch by ID

- **Method:** `DELETE`
- **URL:** `/batches/id/{id}`
- **Path Parameter:** `id` — 24-character hexadecimal MongoDB `ObjectId`

**Sample Response:**
- `204 No Content` when the record existed and was deleted.
- `404 Not Found` when no record exists for the supplied `id`.
- `400 Bad Request` when `id` is not a valid 24-character hexadecimal `ObjectId`.

---

## Sample `curl` Commands

```bash
# Health check
curl -i http://localhost:8080/check

# Create a batch
curl -i -X POST http://localhost:8080/batches \
  -H "Content-Type: application/json" \
  -d '{"name": "Java Full Stack", "fees": 25000}'

# Display all batches
curl -i http://localhost:8080/batches

# Search batch by ID
curl -i http://localhost:8080/batches/id/65f1a2b3c4d5e6f708192a3b

# Update batch by ID
curl -i -X PUT http://localhost:8080/batches/id/65f1a2b3c4d5e6f708192a3b \
  -H "Content-Type: application/json" \
  -d '{"name": "Java Full Stack Pro", "fees": 28000}'

# Delete batch by ID
curl -i -X DELETE http://localhost:8080/batches/id/65f1a2b3c4d5e6f708192a3b
```
