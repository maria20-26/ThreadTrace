# ThreadTrace
### Garment Supply-Chain Traceability and Digital Product Passport System

ThreadTrace is a web-based supply-chain traceability system designed for the garment industry. It helps track suppliers, materials, production activities, certificates, and sustainability information through a centralized platform.

## Key Features

- **Supplier Management:** Manage and monitor garment suppliers.
- **Certificate Management:** Upload, view, and verify certificates.
- **Material Lot Tracking:** Track raw materials and their suppliers.
- **Production Management:** Monitor production activities and stages.
- **Digital Product Passport:** View product and supply-chain information.
- **QR Code Generation:** Generate QR codes for digital product passports.
- **Sustainability Dashboard:** Display sustainability information and measurements.
- **Role-Based Security:** Public visitors can view information, while administrators manage records.

## Technologies Used

- Java 21
- Spring Boot 4.0.10
- Spring MVC
- Spring Data JPA
- Spring Security
- Thymeleaf
- PostgreSQL
- Flyway
- HTML and CSS
- Maven

## Database

The project uses PostgreSQL as its database and Flyway for database migration management.

Database name: `threadtrace_db`

## Run Locally

1. Install Java 21 and PostgreSQL.
2. Create a PostgreSQL database named `threadtrace_db`.
3. Configure the required environment variables:

   - `DB_PASSWORD`
   - `ADMIN_USERNAME`
   - `ADMIN_PASSWORD`

4. Open the project folder in a terminal.
5. Run:

```bash
./mvnw spring-boot:run
```

On Windows:

```powershell
.\mvnw.cmd spring-boot:run
```

6. Open `http://localhost:8080` in your browser.

## Security

ThreadTrace provides public read-only access to supported pages. Only authenticated administrators can create, update, delete, or upload records.

## Project Purpose

The main goal of ThreadTrace is to improve transparency and traceability in garment supply chains and support digital product passport information management.

---

**Developed as an academic project for Software Architecture and Design Patterns.**
