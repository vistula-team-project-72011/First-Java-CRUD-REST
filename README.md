# First-Java-CRUD-REST

Spring Boot application providing a REST API for managing `Customer` records backed by an H2 database, along with application metadata and a Vaadin web UI.

## Author / Student Information
* **Student ID:** `72011`
* **GitHub Account:** `vistula-team-project-72011`

## Tech Stack
* **Java:** 17+
* **Framework:** Spring Boot (Spring Web, Spring Data JPA)
* **UI:** Vaadin Flow
* **Database:** H2 (embedded)
* **Build Tool:** Maven (`./mvnw` / `mvnw.cmd`)

## Running the Application Locally

### Using Maven Wrapper (from project root)
* **Windows (PowerShell / CMD):**
  ```powershell
  .\mvnw.cmd spring-boot:run
  ```
* **macOS / Linux:**
  ```bash
  ./mvnw spring-boot:run
  ```

### Using IntelliJ IDEA
1. Open the project in IntelliJ IDEA.
2. Run `FirstJavaCrudRestApplication` (`src/main/java/pl/edu/vistula/firstjavacrudrest/FirstJavaCrudRestApplication.java`).
3. The application starts on `http://localhost:8080`.

## Available Endpoints

| Method | Endpoint | Description | Expected Status Codes |
| :--- | :--- | :--- | :--- |
| `GET` | `/api/customers` | Return all customers | `200 OK` |
| `GET` | `/api/customers?name={name}` | Filter customers by name (`firstName` or `lastName`) | `200 OK` |
| `GET` | `/api/customers/{id}` | Return a single customer by ID | `200 OK`, `404 Not Found` |
| `POST` | `/api/customers` | Create a new customer from JSON body | `201 Created`, `400 Bad Request` |
| `PUT` | `/api/customers/{id}` | Update an existing customer by ID | `200 OK`, `400 Bad Request`, `404 Not Found` |
| `DELETE` | `/api/customers/{id}` | Delete a customer by ID | `204 No Content`, `404 Not Found` |
| `GET` | `/api/info` | Return application metadata (`studentId`, `applicationName`, `version`) without authentication | `200 OK` |
| `GET` | `/api/customers/statistics` | Return dynamic `totalCustomers` count and `contributorStudentId` (`73799`) *(added via partner PR)* | `200 OK` |

## Example API Requests

### Get All Customers
```powershell
$r = Invoke-WebRequest -UseBasicParsing -Uri "http://localhost:8080/api/customers" -Method GET
$r | Select-Object StatusCode, Content
```

### Filter Customers by Name
```powershell
$r = Invoke-WebRequest -UseBasicParsing -Uri "http://localhost:8080/api/customers?name=Anna" -Method GET
$r | Select-Object StatusCode, Content
```

### Get Customer by ID
```powershell
$r = Invoke-WebRequest -UseBasicParsing -Uri "http://localhost:8080/api/customers/1" -Method GET
$r | Select-Object StatusCode, Content
```

### Create a Customer (`201 Created`)
```powershell
$body = '{"firstName":"John","lastName":"Doe","email":"john.doe@example.com"}'
$r = Invoke-WebRequest -UseBasicParsing -Uri "http://localhost:8080/api/customers" -Method POST -Body $body -ContentType "application/json"
$r | Select-Object StatusCode, Content
```

### Update a Customer (`200 OK`)
```powershell
$body = '{"firstName":"Johnny","lastName":"Doe","email":"johnny.doe@example.com"}'
$r = Invoke-WebRequest -UseBasicParsing -Uri "http://localhost:8080/api/customers/1" -Method PUT -Body $body -ContentType "application/json"
$r | Select-Object StatusCode, Content
```

### Delete a Customer (`204 No Content`)
```powershell
$r = Invoke-WebRequest -UseBasicParsing -Uri "http://localhost:8080/api/customers/1" -Method DELETE
$r | Select-Object StatusCode, Content
```

### Error Response Example (`400 Bad Request` / `404 Not Found`)
```powershell
$badBody = '{"firstName":"","lastName":"Doe","email":""}'
try {
    Invoke-WebRequest -UseBasicParsing -Uri "http://localhost:8080/api/customers" -Method POST -Body $badBody -ContentType "application/json"
} catch [System.Net.WebException] {
    $resp = $_.Exception.Response
    $reader = New-Object System.IO.StreamReader($resp.GetResponseStream())
    [PSCustomObject]@{
        StatusCode = [int]$resp.StatusCode
        Body       = $reader.ReadToEnd()
    }
}
```

### Application Info (`GET /api/info`)
```powershell
$r = Invoke-WebRequest -UseBasicParsing -Uri "http://localhost:8080/api/info" -Method GET
$r | Select-Object StatusCode, Content
```

### Customer Statistics (`GET /api/customers/statistics`)
```powershell
$r = Invoke-WebRequest -UseBasicParsing -Uri "http://localhost:8080/api/customers/statistics" -Method GET
$r | Select-Object StatusCode, Content
```

## Documentation Screenshots
Screenshots are stored in the `doc/` directory:
* `doc/01-app-running-locally.png` — Application running locally
* `doc/02-get-customers.png` — Successful `GET` request
* `doc/03-filter-customers.png` — Filtering customers
* `doc/04-post-create-customer.png` — Successful `POST` request
* `doc/05-put-update-customer.png` — Successful `PUT` request
* `doc/06-delete-customer.png` — Successful `DELETE` request
* `doc/07-error-response.png` — Error response (`400` / `404`)
* `doc/08-statistics-endpoint.png` — Statistics endpoint response (`GET /api/customers/statistics`)

## Pull Requests
* **Partner PR into this repository (`GET /api/customers/statistics`):** https://github.com/vistula-team-project-72011/First-Java-CRUD-REST/pull/1
* **My PR into partner's repository (`GET /api/tasks/statistics`):** https://github.com/vistula-team-project-73799/First-Java-CRUD-REST/pull/1