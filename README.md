# batch-management-portal

## 1. Project Overview

**batch-management-portal** is a full-stack web application built with **Spring Boot**, **MongoDB**, **HTML**, **CSS**, and **JavaScript**. It solves the real-world problem of managing training batch records and fee structures from a unified web interface backed by a persistent REST API and NoSQL database.

The application demonstrates end-to-end communication across the frontend user interface, RESTful backend layers, and MongoDB document storage.

---

## 2. Features

- **Create Batch Records:** Add a new batch with name and fee details via `POST /batches`.
- **Display All Batches:** Fetch and inspect all stored batch entries via `GET /batches`.
- **Search Batch by ID:** Retrieve a specific batch using its MongoDB `ObjectId` via `GET /batches/id/{id}`.
- **Update Batch Details:** Modify an existing batch's name and fees via `PUT /batches/id/{id}`.
- **Delete Batch Records:** Remove an existing batch entry via `DELETE /batches/id/{id}`.
- **Health Check Endpoint:** Verify service availability via `GET /check`.
- **Validation & Exception Handling:** Validates batch inputs and handles malformed `ObjectId` parameters with structured HTTP `400 Bad Request` / `404 Not Found` responses.

---

## 3. Technologies Used

- **Backend:** Java 21, Spring Boot 4.2.0, Spring WebMVC, Spring Data MongoDB, Lombok
- **Frontend:** HTML5, CSS3, Vanilla JavaScript (Fetch API)
- **Database:** MongoDB (`batch-management-portal` database, `BatchDetails` collection)
- **Build & Dependency Management:** Apache Maven & Maven Wrapper (`mvnw` / `mvnw.cmd`)
- **Testing & API Tooling:** JUnit 5, Mockito, Spring MockMvc, Postman

---

## 4. System Architecture

![Application Architecture](Documentation/Architecture.png)

```text
User Interface (Browser)
        ↓
HTML, CSS and JavaScript (Frontend/)
        ↓
HTTP Request / REST API (JSON)
        ↓
Spring Boot Controller (BatchEntryController, HealthCheck)
        ↓
Service Layer (BatchEntryService)
        ↓
Repository Layer (BatchEntryRepository)
        ↓
MongoDB Database (batch-management-portal / BatchDetails)
```

For detailed API contracts and schema specifications, see:
- [Documentation/API-Documentation.md](Documentation/API-Documentation.md)
- [Documentation/Database-Design.md](Documentation/Database-Design.md)

---

## 5. Project Structure

```text
batch-management-portal/
├── Backend/
│   ├── src/
│   │   ├── main/
│   │   │   ├── java/com/batchmanagementportal/
│   │   │   │   ├── BatchManagementPortalApplication.java
│   │   │   │   ├── controller/
│   │   │   │   │   ├── BatchEntryController.java
│   │   │   │   │   └── HealthCheck.java
│   │   │   │   ├── model/
│   │   │   │   │   └── BatchEntry.java
│   │   │   │   ├── repository/
│   │   │   │   │   └── BatchEntryRepository.java
│   │   │   │   └── service/
│   │   │   │       └── BatchEntryService.java
│   │   │   └── resources/
│   │   │       └── application.properties
│   │   └── test/java/com/batchmanagementportal/
│   │       ├── BatchManagementPortalApplicationTests.java
│   │       ├── controller/BatchEntryControllerTest.java
│   │       └── service/BatchEntryServiceTest.java
│   ├── .mvn/wrapper/
│   ├── mvnw
│   ├── mvnw.cmd
│   └── pom.xml
├── Frontend/
│   ├── index.html
│   ├── style.css
│   └── script.js
├── Documentation/
│   ├── Architecture.png
│   ├── API-Documentation.md
│   └── Database-Design.md
├── Postman/
│   └── Portal.postman_collection.json
├── Screenshots/
│   ├── Add-Record.png
│   ├── Delete-Record.png
│   ├── Display-Records.png
│   ├── Home-Page.png
│   ├── README.md
│   └── Update-Record.png
├── .gitignore
└── README.md
```

---

## 6. Prerequisites

- **Java Development Kit (JDK):** Version 21 or later
- **Apache Maven:** 3.9+ (or use the included `Backend/mvnw` / `Backend/mvnw.cmd` wrapper)
- **MongoDB:** Local MongoDB Server running on `localhost:27017`
- **Web Browser:** Any modern browser (Chrome, Firefox, Edge)
- **Postman (optional):** For importing and executing `Postman/Portal.postman_collection.json`

---

## 7. Installation

1. **Navigate to the project directory:**
   ```bash
   cd batch-management-portal
   ```
2. **Start MongoDB locally** on default port `27017` (verify `Backend/src/main/resources/application.properties`):
   ```properties
   spring.application.name=batch-management-portal
   spring.mongodb.uri=mongodb://localhost:27017/batch-management-portal
   ```
3. **Compile and install Maven dependencies:**
   ```bash
   cd Backend
   ./mvnw clean compile
   ```

---

## 8. Execution

1. **Run the Spring Boot backend:**
   ```bash
   cd Backend
   ./mvnw spring-boot:run
   ```
   (On Windows: `mvnw.cmd spring-boot:run`)
2. **Access the application:**
   - Open `http://localhost:8080` in your browser (Spring Boot serves the decoupled `Frontend/` assets automatically via `spring.web.resources.static-locations`).
   - Alternatively, open `Frontend/index.html` using a local static server (such as VS Code Live Server); CORS is enabled on the backend controllers.
3. **Verify health endpoint:**
   - Visit `http://localhost:8080/check` -> returns `batch-management-portal is Live`.

---

## 9. Sample Input and Output

### Add Batch (`POST /batches`)

**Request JSON:**
```json
{
  "name": "Java Full Stack",
  "fees": 25000
}
```

**Response (`201 Created`):**
```json
{
  "id": "65f1a2b3c4d5e6f708192a3b",
  "name": "Java Full Stack",
  "fees": 25000
}
```

### Display All Batches (`GET /batches`)

**Response (`200 OK`):**
```json
[
  {
    "id": "65f1a2b3c4d5e6f708192a3b",
    "name": "Java Full Stack",
    "fees": 25000
  }
]
```

### Update Batch (`PUT /batches/id/{id}`)

**Request JSON:**
```json
{
  "name": "Java Full Stack Pro",
  "fees": 28000
}
```

**Response (`200 OK`):**
```json
{
  "id": "65f1a2b3c4d5e6f708192a3b",
  "name": "Java Full Stack Pro",
  "fees": 28000
}
```

---

## 10. Screenshots

Actual runtime screenshots of the running `batch-management-portal` application (see [Screenshots/](Screenshots/README.md)):

### Home Page
![Home Page](Screenshots/Home-Page.png)

### Add Record (`POST /batches`)
![Add Record](Screenshots/Add-Record.png)

### Display Records (`GET /batches`)
![Display Records](Screenshots/Display-Records.png)

### Update Record (`PUT /batches/id/{id}`)
![Update Record](Screenshots/Update-Record.png)

### Delete Record (`DELETE /batches/id/{id}`)
![Delete Record](Screenshots/Delete-Record.png)

---

## 11. Technical Concepts Implemented

- **Spring Boot** auto-configuration and embedded web server
- **REST API** design using `@RestController` and `@RequestMapping`
- **HTTP Methods** (`GET`, `POST`, `PUT`, `DELETE`)
- **CRUD Operations** persisted in MongoDB
- **Dependency Injection** & **Inversion of Control** via constructor injection
- **Spring Annotations** (`@SpringBootApplication`, `@RestController`, `@Service`, `@Repository`, `@Document`, `@Id`, `@ExceptionHandler`)
- **Spring Data MongoDB** (`MongoRepository`)
- **ResponseEntity** for explicit HTTP status codes and payloads
- **JSON** serialization (`ToStringSerializer` for MongoDB `ObjectId`)
- **JavaScript Fetch API** (`async`/`await`)
- **Exception Handling** for invalid inputs and malformed `ObjectId` values
- **Layered Architecture** (`Controller -> Service -> Repository -> Model`)
- **Maven** build lifecycle and Maven Wrapper
- **Postman** collection for endpoint verification

---

## 12. Testing

- **Automated Backend Tests:**
  Run unit and WebMVC tests inside `Backend/`:
  ```bash
  cd Backend
  ./mvnw test
  ```
  - `BatchEntryControllerTest`: Verifies `/check` and all `/batches` CRUD endpoints, validation (`400`), missing IDs (`404`), and invalid `ObjectId` error handling via `MockMvc` and `@MockitoBean`.
  - `BatchEntryServiceTest`: Verifies service-to-repository delegation via Mockito.
  - `BatchManagementPortalApplicationTests`: Verifies Spring application context startup.
- **API Testing with Postman:** Import `Postman/Portal.postman_collection.json` and run requests against `http://localhost:8080`.
- **End-to-End Browser Testing:** Start MongoDB and Spring Boot, then exercise Add, Display, Search, Update, and Delete in `Frontend/index.html`.

---

## 13. Challenges and Learnings

- **Decoupling Frontend and Backend Folders:** Separating `Frontend/` from `Backend/src/main/resources/static/` while preserving zero-config serving on `http://localhost:8080` was solved using `spring.web.resources.static-locations` alongside `@CrossOrigin` and adaptive API base URLs in `Frontend/script.js`.
- **ObjectId JSON Serialization:** Default Jackson serialization expands MongoDB `ObjectId` into internal timestamp fields; applying `ToStringSerializer` outputs clean 24-character hex strings that users can copy directly into search/update/delete inputs.

---

## 14. Limitations

- No user authentication or role-based access control is currently implemented.
- `GET /batches` returns all documents at once without pagination or server-side filtering.
- Requires a running local MongoDB server for full integration persistence.

---

## 15. Future Enhancements

- Add Spring Security with JWT authentication.
- Add pagination, sorting, and search-by-name endpoints.
- Add Bean Validation (`jakarta.validation`) annotations and richer error schemas.
- Containerize the application and MongoDB with Docker / Docker Compose.

---

## 16. Author

- **Name:** Pranav Dhawale
- **GitHub:** [https://github.com/pranavd0](https://github.com/pranavd0)
- **LinkedIn:** [https://www.linkedin.com/in/pranav-dhawale-74309132a/](https://www.linkedin.com/in/pranav-dhawale-74309132a/)
- **Email:** [pranavdhawale2609@gmail.com](mailto:pranavdhawale2609@gmail.com)

---

## 17. Acknowledgements

- Spring Boot & Spring Data MongoDB Reference Documentation
- Postman API Platform Documentation
- Classroom guidance and full-stack architecture guidelines
